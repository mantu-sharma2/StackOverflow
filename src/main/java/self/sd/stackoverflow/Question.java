package self.sd.stackoverflow;

import java.util.ArrayList;
import java.util.List;

import self.sd.stackoverflow.Enums.Tag;

/**
 * Question - Represents a question posted in the StackOverflow system
 * 
 * This class manages question content, metadata, and interactions. Questions
 * can have multiple answers, comments, and tags. They can be voted on, closed,
 * deleted, and reopened by users with appropriate permissions.
 * 
 */
public class Question {
  // Question identification and content
  public int questionId;                // Unique identifier for the question
  public int userId;                    // ID of the user who posted the question
  public String title;                  // Question title/summary
  public String content;                // Detailed question content
  
  // Question state and metadata
  boolean isOpen;                       // Whether the question is open for answers
  public int voteToClose;               // Count of close votes received
  public int upvotes;                   // Count of upvotes received
  public boolean isDeleted;             // Whether the question is deleted
  
  // Collections of related content
  List<Answer> answers;                 // List of answers to this question
  List<Comment> comments;               // List of comments on this question
  List<Tag> tags;                       // List of tags associated with this question
  List<Integer> closeVotes;             // List of user IDs who voted to close

  /**
   * Constructor to create a new Question
   */
  Question(int questionId, int userId, String title, String content, List<Tag> tags) {
    this.questionId = questionId;
    this.userId = userId;
    this.title = title;
    this.content = content;
    this.isOpen = true;                 // Questions start as open
    this.isDeleted = false;             // Questions start as not deleted
    this.upvotes = 0;                   // Questions start with 0 upvotes
    this.voteToClose = 0;               // Questions start with 0 close votes
    this.answers = new ArrayList<>();   // Initialize empty answers list
    this.comments = new ArrayList<>();  // Initialize empty comments list
    this.tags = tags;                   // Set the provided tags
    this.closeVotes = new ArrayList<>(); // Initialize empty close votes list
  }

  public Question addAnswer(Answer answer) {
    this.answers.add(answer);
    return this;
  }

  public void addComment(Comment comment) {
    this.comments.add(comment);
  }

  public void addTag(Tag tag) {
    this.tags.add(tag);
  }

  /**
   * Record a vote to close this question
   * Tracks which users voted to close and automatically closes the question
   * when it receives 3 close votes. Prevents duplicate votes from the same user.
   * 
   * @param userId - ID of the user voting to close
   */
  public void voteToClose(int userId) {
    if (!this.closeVotes.contains(userId)) {
      this.closeVotes.add(userId);
      this.voteToClose = this.closeVotes.size();
      if (this.voteToClose >= 3) {
        this.isOpen = false;  // Automatically close when 3 votes reached
      }
    }
  }

  /**
   * Close the question by a moderator
   * Only users with moderator privileges can close questions this way
   * 
   * @param moderator - The User object of the moderator (must have moderator role)
   */
  public void closeByModerator(User moderator) {
    if (moderator.canReopenOrClose())  {
      this.isOpen = false;
    }
  }

  /**
   * Reopen the question by a moderator
   * Only users with moderator privileges can reopen questions
   * Resets all close votes when reopening
   * 
   * @param moderator - The User object of the moderator (must have moderator role)
   */
  public void openByModerator(User moderator) {
    if (moderator.canReopenOrClose())  {
      this.isOpen = true;
      this.voteToClose = 0;
      this.closeVotes.clear();  // Reset all close votes
    }
  }

  /**
   * Increment the question's upvote count
   * Called when a user upvotes this question
   */
  public void upvote() {
    this.upvotes++;
  }

  /**
   * Get the current number of upvotes for this question
   * 
   * @return the current upvote count
   */
  public int getUpvotes() {
    return this.upvotes;
  }

  /**
   * Mark the question as deleted
   * Deleted questions are hidden but not permanently removed
   * Only moderators can delete questions
   */
  public void delete() {
    this.isDeleted = true;
  }

  /**
   * Mark the question as not deleted (restore it)
   * Only moderators can undelete questions
   */
  public void undelete() {
    this.isDeleted = false;
  }
}

