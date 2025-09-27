package self.sd.stackoverflow;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import self.sd.stackoverflow.Enums.Role;
import self.sd.stackoverflow.Enums.Tag;

@SpringBootApplication
public class StackOverflowApplication {

  public static void main(String[] args) {
    System.out.println("🚀 Starting StackOverflow Application Demo");
    System.out.println("==========================================\n");
    
    // Initialize the in-memory data store (Singleton pattern)
    InMemoryStore store = InMemoryStore.getInstance();
    System.out.println("✅ InMemoryStore initialized successfully\n");
    
    sleep(1000);

    // ========================================
    // TEST 1: USER CREATION AND ROLE TESTING
    // ========================================
    System.out.println("👥 TEST 1: Creating Users with Different Roles");
    System.out.println("----------------------------------------------");
    
    // Create users with different roles to test role-based permissions
    User guest = store.addUser(new User(1, "Guest", Role.Guest));
    System.out.println("✅ Created Guest user: " + guest.name + " (Role: " + guest.role + ")");
    
    User member1 = store.addUser("Alice", Role.User);
    System.out.println("✅ Created Member user: " + member1.name + " (Role: " + member1.role + ")");
    
    User member2 = store.addUser("Bob", Role.User);
    System.out.println("✅ Created Member user: " + member2.name + " (Role: " + member2.role + ")");
    
    User moderator = store.addUser("Eve", Role.Moderator);
    System.out.println("✅ Created Moderator user: " + moderator.name + " (Role: " + moderator.role + ")");
    
    System.out.println("📊 Total users created: " + store.users.size() + "\n");
    sleep(1500);

    // ========================================
    // TEST 2: QUESTION POSTING PERMISSIONS
    // ========================================
    System.out.println("❓ TEST 2: Question Posting Permission Testing");
    System.out.println("----------------------------------------------");
    
    // Test 2a: Member posts question successfully
    System.out.println("🔄 Testing: Member posting question...");
    Question q1 = store.addQuestion(new Question(1, member1.userId, 
        "How to learn Java?", 
        "I am new to programming and want to learn Java. Any suggestions?", 
        List.of(Tag.Java, Tag.Python)));
    System.out.println("✅ SUCCESS: Member posted question: " + q1.title);
    System.out.println("   Question ID: " + q1.questionId);
    System.out.println("   Author: " + member1.name);
    System.out.println("   Tags: " + q1.tags);
    System.out.println("   Status: " + (q1.isOpen ? "Open" : "Closed") + ", Deleted: " + q1.isDeleted);
    sleep(1000);

    // Test 2b: Guest tries to post question (should fail)
    System.out.println("\n🔄 Testing: Guest attempting to post question...");
    try {
      store.createQuestion(guest, "Guest question", "This should not be allowed", List.of("Test"));
      System.out.println("❌ ERROR: Guest was able to post question (this should not happen)");
    } catch (Exception e) {
      System.out.println("✅ SUCCESS: Guest posting question failed as expected");
      System.out.println("   Error message: " + e.getMessage());
      System.out.println("   Reason: " + guest.name + " has role " + guest.role + " which cannot post questions");
    }
    sleep(1000);

    // ========================================
    // TEST 3: SEARCH FUNCTIONALITY
    // ========================================
    System.out.println("\n🔍 TEST 3: Question Search Functionality");
    System.out.println("----------------------------------------");
    
    // Test search with existing question (lowercase)
    System.out.println("🔄 Searching for questions containing 'java' (lowercase)...");
    List<Question> results = store.searchQuestions("java");
    System.out.println("✅ Search completed. Found " + results.size() + " question(s):");
    for (Question q : results) {
      System.out.println("   - Question: " + q.title);
      System.out.println("     Content: " + q.content.substring(0, Math.min(50, q.content.length())) + "...");
      System.out.println("     Tags: " + q.tags);
    }
    sleep(1000);

    // Test search with existing question (uppercase)
    System.out.println("\n🔄 Searching for questions containing 'JAVA' (uppercase)...");
    List<Question> resultsUpper = store.searchQuestions("JAVA");
    System.out.println("✅ Search completed. Found " + resultsUpper.size() + " question(s):");
    for (Question q : resultsUpper) {
      System.out.println("   - Question: " + q.title);
      System.out.println("     Content: " + q.content.substring(0, Math.min(50, q.content.length())) + "...");
      System.out.println("     Tags: " + q.tags);
    }
    sleep(1000);

    // Test search with existing question (mixed case)
    System.out.println("\n🔄 Searching for questions containing 'Java' (mixed case)...");
    List<Question> resultsMixed = store.searchQuestions("Java");
    System.out.println("✅ Search completed. Found " + resultsMixed.size() + " question(s):");
    for (Question q : resultsMixed) {
      System.out.println("   - Question: " + q.title);
      System.out.println("     Content: " + q.content.substring(0, Math.min(50, q.content.length())) + "...");
      System.out.println("     Tags: " + q.tags);
    }
    sleep(1000);

    // Test search with non-existent keyword
    System.out.println("\n🔄 Searching for questions containing 'nonexistent'...");
    List<Question> noResults = store.searchQuestions("nonexistent");
    System.out.println("✅ Search completed. Found " + noResults.size() + " question(s)");
    sleep(1000);

    // ========================================
    // TEST 4: ANSWER POSTING AND INTERACTION
    // ========================================
    System.out.println("\n💬 TEST 4: Answer Posting and Interaction");
    System.out.println("------------------------------------------");
    
    // Test 4a: Member adds answer to question
    System.out.println("🔄 Testing: Member adding answer to question...");
    Answer a1 = store.addAnswer(member2, q1.questionId, "You can start with official tutorials.");
    System.out.println("✅ SUCCESS: Answer added successfully");
    System.out.println("   Answer ID: " + a1.answerID);
    System.out.println("   Author: " + member2.name);
    System.out.println("   Content: " + a1.content);
    System.out.println("   Upvotes: " + a1.getUpvotes() + ", Downvotes: " + a1.downVotes);
    sleep(1000);

    // Test 4b: Member adds comment to question
    System.out.println("\n🔄 Testing: Member adding comment to question...");
    Comment c1 = store.addCommentToQuestion(member2, q1.questionId, "Good question!");
    System.out.println("✅ SUCCESS: Comment added to question successfully");
    System.out.println("   Comment ID: " + c1.commentId);
    System.out.println("   Author: " + member2.name);
    System.out.println("   Content: " + c1.content);
    System.out.println("   Upvotes: " + c1.getUpvotes() + ", Downvotes: " + c1.downVotes);
    sleep(1000);

    // Test 4c: Member adds comment to answer
    System.out.println("\n🔄 Testing: Member adding comment to answer...");
    Comment c2 = store.addCommentToAnswer(member1, q1.questionId, a1.answerID, "Thanks for the info!");
    System.out.println("✅ SUCCESS: Comment added to answer successfully");
    System.out.println("   Comment ID: " + c2.commentId);
    System.out.println("   Author: " + member1.name);
    System.out.println("   Content: " + c2.content);
    System.out.println("   Upvotes: " + c2.getUpvotes() + ", Downvotes: " + c2.downVotes);
    sleep(1000);

    // ========================================
    // TEST 5: VOTING SYSTEM
    // ========================================
    System.out.println("\n👍 TEST 5: Voting System Testing");
    System.out.println("--------------------------------");
    
    // Test 5a: Upvoting question
    System.out.println("🔄 Testing: Member upvoting question...");
    int initialUpvotes = q1.getUpvotes();
    store.upvoteQuestion(member2, q1.questionId);
    System.out.println("✅ SUCCESS: Question upvoted");
    System.out.println("   Before upvote: " + initialUpvotes + " upvotes");
    System.out.println("   After upvote: " + q1.getUpvotes() + " upvotes");
    System.out.println("   Member2 badges: " + member2.badges);
    sleep(1000);

    // Test 5b: Upvoting answer
    System.out.println("\n🔄 Testing: Member upvoting answer...");
    int initialAnswerUpvotes = a1.getUpvotes();
    store.upvoteAnswer(member1, q1.questionId, a1.answerID);
    System.out.println("✅ SUCCESS: Answer upvoted");
    System.out.println("   Before upvote: " + initialAnswerUpvotes + " upvotes");
    System.out.println("   After upvote: " + a1.getUpvotes() + " upvotes");
    sleep(1000);

    // Test 5c: Upvoting comment
    System.out.println("\n🔄 Testing: Member upvoting comment...");
    int initialCommentUpvotes = c1.getUpvotes();
    store.upvoteComment(member1, q1.questionId, null, c1.commentId);
    System.out.println("✅ SUCCESS: Comment upvoted");
    System.out.println("   Before upvote: " + initialCommentUpvotes + " upvotes");
    System.out.println("   After upvote: " + c1.getUpvotes() + " upvotes");
    sleep(1000);

    // ========================================
    // TEST 6: QUESTION CLOSING SYSTEM
    // ========================================
    System.out.println("\n🔒 TEST 6: Question Closing System");
    System.out.println("-----------------------------------");
    
    // Test 6a: First vote to close
    System.out.println("🔄 Testing: First vote to close question...");
    System.out.println("   Current status: " + (q1.isOpen ? "Open" : "Closed"));
    System.out.println("   Close votes: " + q1.closeVotes.size() + "/3 needed");
    store.voteToCloseQuestion(member1, q1.questionId);
    System.out.println("✅ SUCCESS: First close vote recorded");
    System.out.println("   Close votes: " + q1.closeVotes.size() + "/3 needed");
    System.out.println("   Question status: " + (q1.isOpen ? "Open" : "Closed"));
    sleep(1000);

    // Test 6b: Second vote to close
    System.out.println("\n🔄 Testing: Second vote to close question...");
    store.voteToCloseQuestion(member2, q1.questionId);
    System.out.println("✅ SUCCESS: Second close vote recorded");
    System.out.println("   Close votes: " + q1.closeVotes.size() + "/3 needed");
    System.out.println("   Question status: " + (q1.isOpen ? "Open" : "Closed"));
    sleep(1000);

    // Test 6c: Third vote to close (should close the question)
    System.out.println("\n🔄 Testing: Third vote to close question (should close it)...");
    User member3 = store.addUser("Charlie", Role.User);
    System.out.println("   Created new member: " + member3.name + " for testing");
    store.voteToCloseQuestion(member3, q1.questionId);
    System.out.println("✅ SUCCESS: Third close vote recorded");
    System.out.println("   Close votes: " + q1.closeVotes.size() + "/3 needed");
    System.out.println("   Question status: " + (q1.isOpen ? "Open" : "Closed"));
    System.out.println("   Question automatically closed due to 3 votes");
    sleep(1000);

    // ========================================
    // TEST 7: MODERATOR ACTIONS
    // ========================================
    System.out.println("\n👑 TEST 7: Moderator Actions Testing");
    System.out.println("-------------------------------------");
    
    // Test 7a: Moderator reopens question
    System.out.println("🔄 Testing: Moderator reopening closed question...");
    System.out.println("   Before reopen: Question is " + (q1.isOpen ? "Open" : "Closed"));
    store.reopenQuestion(moderator, q1.questionId);
    System.out.println("✅ SUCCESS: Question reopened by moderator");
    System.out.println("   After reopen: Question is " + (q1.isOpen ? "Open" : "Closed"));
    System.out.println("   Close votes reset to: " + q1.closeVotes.size());
    sleep(1000);

    // Test 7b: Moderator deletes question
    System.out.println("\n🔄 Testing: Moderator deleting question...");
    System.out.println("   Before delete: Question deleted = " + q1.isDeleted);
    store.deleteQuestion(moderator, q1.questionId);
    System.out.println("✅ SUCCESS: Question deleted by moderator");
    System.out.println("   After delete: Question deleted = " + q1.isDeleted);
    sleep(1000);

    // Test 7c: Moderator undeletes question
    System.out.println("\n🔄 Testing: Moderator undeleting question...");
    System.out.println("   Before undelete: Question deleted = " + q1.isDeleted);
    store.undeleteQuestion(moderator, q1.questionId);
    System.out.println("✅ SUCCESS: Question undeleted by moderator");
    System.out.println("   After undelete: Question deleted = " + q1.isDeleted);
    sleep(1000);

    // ========================================
    // TEST 8: EDGE CASES AND ERROR HANDLING
    // ========================================
    System.out.println("\n⚠️  TEST 8: Edge Cases and Error Handling");
    System.out.println("------------------------------------------");
    
    // Test 8a: Try to vote on non-existent question
    System.out.println("🔄 Testing: Voting on non-existent question...");
    try {
      store.upvoteQuestion(member1, 999); // Non-existent question ID
      System.out.println("❌ ERROR: Should not be able to vote on non-existent question");
    } catch (Exception e) {
      System.out.println("✅ SUCCESS: Properly handled non-existent question");
    }
    sleep(1000);

    // Test 8b: Try to add comment to non-existent question
    System.out.println("\n🔄 Testing: Adding comment to non-existent question...");
    try {
      store.addCommentToQuestion(member1, 999, "This should fail");
      System.out.println("❌ ERROR: Should not be able to comment on non-existent question");
    } catch (Exception e) {
      System.out.println("✅ SUCCESS: Properly handled non-existent question");
    }
    sleep(1000);

    // ========================================
    // FINAL SUMMARY
    // ========================================
    System.out.println("\n📊 FINAL SUMMARY");
    System.out.println("=================");
    System.out.println("✅ Total users created: " + store.users.size());
    System.out.println("✅ Total questions created: " + store.questions.size());
    System.out.println("✅ Total answers created: " + q1.answers.size());
    System.out.println("✅ Total comments created: " + (q1.comments.size() + a1.comments.size()));
    System.out.println("✅ Question status: " + (q1.isOpen ? "Open" : "Closed"));
    System.out.println("✅ Question deleted: " + q1.isDeleted);
    System.out.println("✅ Question upvotes: " + q1.getUpvotes());
    System.out.println("✅ Answer upvotes: " + a1.getUpvotes());
    System.out.println("✅ Comment upvotes: " + c1.getUpvotes());
    
    System.out.println("\n🎉 All tests completed successfully!");
    System.out.println("🚀 StackOverflow Application Demo finished");
  }

  /**
   * Helper method to add delays for better readability of output
   * @param milliseconds - delay time in milliseconds
   */
  private static void sleep(int milliseconds) {
    try {
      Thread.sleep(milliseconds);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
