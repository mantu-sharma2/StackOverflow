package self.sd.stackoverflow;

import java.util.ArrayList;
import java.util.List;

/**
 * Answer - Represents an answer to a question in the StackOverflow system
 * 
 * This class manages answer content and interactions. Answers are posted in
 * response to questions and can receive votes and comments from users.
 * 
 * Key Features:
 * - Content management
 * - Voting system (upvotes and downvotes)
 * - Comment collection
 * - Association with questions and users
 */
public class Answer {
  // Answer identification and content
  public int answerID;                  // Unique identifier for the answer
  public int questionID;                // ID of the question this answer belongs to
  public int userID;                    // ID of the user who posted the answer
  public String content;                // The text content of the answer
  
  // Voting statistics
  public int upVotes;                   // Count of upvotes received
  public int downVotes;                 // Count of downvotes received
  
  // Related content
  List<Comment> comments;               // List of comments on this answer

  /**
   * Constructor to create a new Answer
   * Initializes the answer with content and sets default vote counts to zero
   * 
   * @param answerID - Unique identifier for the answer
   * @param questionID - ID of the question this answer belongs to
   * @param userID - ID of the user posting the answer
   * @param content - The text content of the answer
   */
  Answer(int answerID, int questionID, int userID, String content) {
    this.answerID = answerID;
    this.questionID = questionID;
    this.userID = userID;
    this.content = content;
    this.upVotes = 0;                   // Answers start with 0 upvotes
    this.downVotes = 0;                  // Answers start with 0 downvotes
    comments = new ArrayList<>();        // Initialize empty comments list
  }

  /**
   * Increment the answer's upvote count
   * Called when a user upvotes this answer
   */
  public void upVote() {
    this.upVotes++;
  }

  /**
   * Increment the answer's downvote count
   * Called when a user downvotes this answer
   */
  public void downVote() {
    this.downVotes++;
  }

  /**
   * Add a comment to this answer
   * Adds the comment to the answer's comments collection
   * 
   * @param comment - The Comment object to add
   */
  public void addComment(Comment comment) {
    this.comments.add(comment);
  }

  /**
   * Get the current number of upvotes for this answer
   * 
   * @return the current upvote count
   */
  public int getUpvotes() {
    return this.upVotes;
  }
}
