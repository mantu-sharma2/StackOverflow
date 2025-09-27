package self.sd.stackoverflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import self.sd.stackoverflow.Enums.Role;

/**
 * InMemoryStore - A singleton class that manages all data for the StackOverflow application

 * Key Features:
 * - User management (create, retrieve)
 * - Question management (create, retrieve, search)
 * - Answer management (add to questions)
 * - Comment management (add to questions and answers)
 * - Voting system (upvote questions, answers, comments)
 * - Question moderation (close, reopen, delete, undelete)
 * - Permission-based access control
 */
public class InMemoryStore {
  // Data storage using HashMaps for O(1) access time
  public Map<Integer, User> users;           // Maps user ID to User object
  public Map<Integer, Question> questions;   // Maps question ID to Question object
  
  // Auto-incrementing ID generators for new entities
  private int nextUserId = 1;        // Next available user ID
  private int nextQuestionId = 1;    // Next available question ID
  private int nextAnswerId = 1;      // Next available answer ID
  private int nextCommentId = 1;     // Next available comment ID

  /**
   * Private constructor to prevent direct instantiation (Singleton pattern)
   * Initializes empty HashMaps for storing users and questions
   */
  private InMemoryStore() {
    this.users = new HashMap<>();
    this.questions = new HashMap<>();
  }

  // Singleton instance - lazy initialization
  private static InMemoryStore instance = null;

  /**
   * Get the singleton instance of InMemoryStore
   * Creates a new instance if one doesn't exist (lazy initialization)
   */
  public static InMemoryStore getInstance() {
    if (instance == null) {
      instance = new InMemoryStore();
    }
    return instance;
  }

  /**
   * Performs case-insensitive search in both question title and content
   */
  List<Question> search(String keyword) {
    List<Question> results = new ArrayList<>();
    String lowerKeyword = keyword.toLowerCase();
    for (Question question : this.questions.values()) {
      if (question.title.toLowerCase().contains(lowerKeyword) || 
          question.content.toLowerCase().contains(lowerKeyword)) {
        results.add(question);
      }
    }
    return results;
  }

  /**
   * Add a pre-created User object to the store
   */
  public User addUser(User user) {
    this.users.put(user.userId, user);
    return user;
  }

  /**
   * Create and add a new User with auto-generated ID
   */
  public User addUser(String name, Role role) {
    User user = new User(nextUserId++, name, role);
    this.users.put(user.userId, user);
    return user;
  }

  /**
   * Add a pre-created Question object to the store
   */
  public Question addQuestion(Question question) {
    this.questions.put(question.questionId, question);
    return question;
  }

  /**
   * Add an Answer to a specific Question
   */
  public void addAnswerToQuestion(int questionId, Answer answer) {
    Question question = this.questions.get(questionId);
    if (question != null) {
      question.addAnswer(answer);
    }
  }

  /**
   * Add a Comment to a specific Question with a specific questionId
   */
  public void addCommentToQuestion(int questionId, Comment comment) {
    Question question = this.questions.get(questionId);
    if (question != null) {
      question.addComment(comment);
    }
  }

  /**
   * Add a Comment to a specific Answer within a Question with a specific questionId and answerId
   */
  public void addCommentToAnswer(int questionId, int answerId, Comment comment) {
    Question question = this.questions.get(questionId);
    if (question != null) {
      for (Answer answer : question.answers) {
        if (answer.answerID == answerId) {
          answer.addComment(comment);
          break;
        }
      }
    }
  }

  /**
   * Remove a question from the store completely
   * WARNING: This permanently removes the question and all associated data
   */
  void deleteQuestion(int questionId) {
    this.questions.remove(questionId);
  }

  /**
   * Create and add a new Answer to a question
   * Automatically generates a new answer ID and adds it to the specified question
   */
  public Answer addAnswer(User user, int questionId, String content) {
    Answer answer = new Answer(nextAnswerId++, questionId, user.userId, content);
    addAnswerToQuestion(questionId, answer);
    return answer;
  }

  /**
   * Create and add a new Comment to a question
   * Automatically generates a new comment ID and adds it to the specified question
   */
  public Comment addCommentToQuestion(User user, int questionId, String content) {
    Comment comment = new Comment(nextCommentId++, user.userId, content);
    addCommentToQuestion(questionId, comment);
    return comment;
  }

  /**
   * Create and add a new Comment to an answer
   * Automatically generates a new comment ID and adds it to the specified answer
   */
  public Comment addCommentToAnswer(User user, int questionId, int answerId, String content) {
    Comment comment = new Comment(nextCommentId++, user.userId, content);
    addCommentToAnswer(questionId, answerId, comment);
    return comment;
  }

  /**
   * Upvote a question
   * Checks if the user has voting permissions, then increments the question's upvote count
   * Awards a Bronze badge to regular users who upvote
   */
  public void upvoteQuestion(User user, int questionId) {
    Question question = this.questions.get(questionId);
    if (question != null && user.canVote()) {
      question.upvote();
      // Award badge to regular users (not guests or moderators)
      if (user.role == self.sd.stackoverflow.Enums.Role.User) {
        user.addBadge(self.sd.stackoverflow.Enums.Badge.Bronze);
      }
    }
  }

  /**
   * Upvote an answer
   * Checks if the user has voting permissions, then increments the answer's upvote count
   */
  public void upvoteAnswer(User user, int questionId, int answerId) {
    Question question = this.questions.get(questionId);
    if (question != null && user.canVote()) {
      for (Answer answer : question.answers) {
        if (answer.answerID == answerId) {
          answer.upVote();
          break;
        }
      }
    }
  }

  /**
   * Upvote a comment (either on a question or on an answer)
   * Checks if the user has voting permissions, then increments the comment's upvote count
   */
  public void upvoteComment(User user, int questionId, Integer answerId, int commentId) {
    Question question = this.questions.get(questionId);
    if (question != null && user.canVote()) {
      if (answerId == null) {
        // Comment is on the question itself
        for (Comment comment : question.comments) {
          if (comment.commentId == commentId) {
            comment.upVote();
            break;
          }
        }
      } else {
        // Comment is on an answer
        for (Answer answer : question.answers) {
          if (answer.answerID == answerId) {
            for (Comment comment : answer.comments) {
              if (comment.commentId == commentId) {
                comment.upVote();
                break;
              }
            }
            break;
          }
        }
      }
    }
  }

  /**
   * Vote to close a question
   * Checks if the user has voting permissions, then records their close vote
   * Questions are automatically closed when they receive 3 close votes
   */
  public void voteToCloseQuestion(User user, int questionId) {
    Question question = this.questions.get(questionId);
    if (question != null && user.canVote()) {
      question.voteToClose(user.userId);
    }
  }

  /**
   * Reopen a closed question (Moderator only)
   * Checks if the user has moderator permissions, then reopens the question
   * Resets all close votes when reopening
   */
  public void reopenQuestion(User moderator, int questionId) {
    Question question = this.questions.get(questionId);
    if (question != null && moderator.canReopenOrClose()) {
      question.openByModerator(moderator);
    }
  }

  /**
   * Delete a question (Moderator only)
   * Checks if the user has moderator permissions, then marks the question as deleted
   * Deleted questions are hidden but not permanently removed
   */
  public void deleteQuestion(User moderator, int questionId) {
    Question question = this.questions.get(questionId);
    if (question != null && moderator.canReopenOrClose()) {
      question.delete();
    }
  }

  /**
   * Undelete a deleted question (Moderator only)
   * Checks if the user has moderator permissions, then restores the question
   */
  public void undeleteQuestion(User moderator, int questionId) {
    Question question = this.questions.get(questionId);
    if (question != null && moderator.canReopenOrClose()) {
      question.undelete();
    }
  }

  /**
   * Search questions by keyword (public wrapper for search method)
   * Delegates to the private search method for actual implementation
   */
  public List<Question> searchQuestions(String keyword) {
    return search(keyword);
  }

  /**
   * Create a new question with permission checking
   * Validates that the user has permission to post questions
   * Converts string tags to Tag enum values
   * Automatically generates a new question ID
   * @throws Exception if the user doesn't have permission to post questions
   */
  public void createQuestion(User user, String title, String content, List<String> tags) throws Exception {
    if (!user.canPostQuestion()) {
      throw new Exception("User cannot post questions");
    }
    
    // Convert string tags to Tag enum values
    List<self.sd.stackoverflow.Enums.Tag> tagList = new ArrayList<>();
    for (String tag : tags) {
      try {
        tagList.add(self.sd.stackoverflow.Enums.Tag.valueOf(tag));
      } catch (IllegalArgumentException e) {
        // Skip invalid tags silently
      }
    }
    
    // Create and add the question
    Question question = new Question(nextQuestionId++, user.userId, title, content, tagList);
    addQuestion(question);
  }
}
