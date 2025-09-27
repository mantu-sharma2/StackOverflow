package self.sd.stackoverflow;

/**
 * Comment - Represents a comment on a question or answer in the StackOverflow system
 * 
 * This class manages comment content and interactions. Comments are short text
 * additions that can be posted on questions or answers to provide clarification,
 * corrections, or additional context.
 */
public class Comment {
  // Comment identification and content
  public int commentId;                 // Unique identifier for the comment
  public int userId;                    // ID of the user who posted the comment
  public String content;                // The text content of the comment
  
  // Voting statistics
  public int upVotes;                   // Count of upvotes received
  public int downVotes;                 // Count of downvotes received

  /**
   * Constructor to create a new Comment
   * Initializes the comment with content and sets default vote counts to zero
   */
  Comment(int commentId, int userId, String content) {
    this.commentId = commentId;
    this.userId = userId;
    this.content = content;
    this.upVotes = 0;                   // Comments start with 0 upvotes
    this.downVotes = 0;                  // Comments start with 0 downvotes
  }

  public void upVote() {
    this.upVotes++;
  }

  public void downVote() {
    this.downVotes++;
  }

  public int getUpvotes() {
    return this.upVotes;
  }
}
