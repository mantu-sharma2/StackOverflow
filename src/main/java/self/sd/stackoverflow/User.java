package self.sd.stackoverflow;

import java.util.ArrayList;
import java.util.List;

import self.sd.stackoverflow.Enums.Badge;
import self.sd.stackoverflow.Enums.Role;

/**
 * User - Represents a user in the StackOverflow system
 * 
 * This class manages user information, roles, and permissions. Users can have
 * different roles (Guest, User, Moderator) which determine what actions they
 * can perform in the system.
 * 
 * Key Features:
 * - Role-based permission system
 * - Badge collection system
 * - Permission checking methods
 * 
 * Role Hierarchy:
 * - Guest: Can only view content, cannot post or vote
 * - User: Can post questions, answers, comments, and vote
 * - Moderator: Can do everything Users can, plus moderate content
 */
public class User {
  // Public fields for easy access (in a real application, these would be private with getters)
  public int userId;                    // Unique identifier for the user
  public String name;                   // Display name of the user
  public Role role;                     // User's role in the system
  public List<Badge> badges;            // Collection of badges earned by the user

  /**
   * Constructor to create a new User
   */
  User(int userId, String name, Role role) {
    this.userId = userId;
    this.name = name;
    this.role = role;
    this.badges = new ArrayList<>();
  }


  public void addBadge(Badge badge) {
    this.badges.add(badge);
  }

  /**
   * Check if the user can post questions
   */
  public boolean canPostQuestion() {
    return this.role == Role.User || this.role == Role.Moderator;
  }

  /**
   * Check if the user can post answers
   */
  public boolean canPostAnswer() {
    return this.role == Role.User || this.role == Role.Moderator;
  }

  /**
   * Check if the user can post comments
   */
  public boolean canComment() {
    return this.role == Role.User || this.role == Role.Moderator;
  }

  /**
   * Check if the user can vote on content
   */
  public boolean canVote() {
    return this.role == Role.User || this.role == Role.Moderator;
  }

  /**
   * Check if the user can reopen or close questions
   */
  public boolean canReopenOrClose() {
    return this.role == Role.Moderator;
  }
}
