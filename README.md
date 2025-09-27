# StackOverflow Application

A comprehensive Java-based Q&A platform implementation that simulates the core functionality of StackOverflow with role-based access control, content management, and community moderation features.

## 🚀 Sample Output

```
> Task :self.sd.stackoverflow.StackOverflowApplication.main()
🚀 Starting StackOverflow Application Demo
==========================================

✅ InMemoryStore initialized successfully

👥 TEST 1: Creating Users with Different Roles
----------------------------------------------
✅ Created Guest user: Guest (Role: Guest)
✅ Created Member user: Alice (Role: User)
✅ Created Member user: Bob (Role: User)
✅ Created Moderator user: Eve (Role: Moderator)
📊 Total users created: 3

❓ TEST 2: Question Posting Permission Testing
----------------------------------------------
🔄 Testing: Member posting question...
✅ SUCCESS: Member posted question: How to learn Java?
   Question ID: 1
   Author: Alice
   Tags: [Java, Python]
   Status: Open, Deleted: false

🔄 Testing: Guest attempting to post question...
✅ SUCCESS: Guest posting question failed as expected
   Error message: User cannot post questions
   Reason: Guest has role Guest which cannot post questions

🔍 TEST 3: Question Search Functionality
----------------------------------------
🔄 Searching for questions containing 'java' (lowercase)...
✅ Search completed. Found 1 question(s):
   - Question: How to learn Java?
     Content: I am new to programming and want to learn Java. An...
     Tags: [Java, Python]

🔄 Searching for questions containing 'JAVA' (uppercase)...
✅ Search completed. Found 1 question(s):
   - Question: How to learn Java?
     Content: I am new to programming and want to learn Java. An...
     Tags: [Java, Python]

🔄 Searching for questions containing 'Java' (mixed case)...
✅ Search completed. Found 1 question(s):
   - Question: How to learn Java?
     Content: I am new to programming and want to learn Java. An...
     Tags: [Java, Python]

🔄 Searching for questions containing 'nonexistent'...
✅ Search completed. Found 0 question(s)

💬 TEST 4: Answer Posting and Interaction
------------------------------------------
🔄 Testing: Member adding answer to question...
✅ SUCCESS: Answer added successfully
   Answer ID: 1
   Author: Bob
   Content: You can start with official tutorials.
   Upvotes: 0, Downvotes: 0

🔄 Testing: Member adding comment to question...
✅ SUCCESS: Comment added to question successfully
   Comment ID: 1
   Author: Bob
   Content: Good question!
   Upvotes: 0, Downvotes: 0

🔄 Testing: Member adding comment to answer...
✅ SUCCESS: Comment added to answer successfully
   Comment ID: 2
   Author: Alice
   Content: Thanks for the info!
   Upvotes: 0, Downvotes: 0

👍 TEST 5: Voting System Testing
--------------------------------
🔄 Testing: Member upvoting question...
✅ SUCCESS: Question upvoted
   Before upvote: 0 upvotes
   After upvote: 1 upvotes
   Member2 badges: [Bronze]

🔄 Testing: Member upvoting answer...
✅ SUCCESS: Answer upvoted
   Before upvote: 0 upvotes
   After upvote: 1 upvotes

🔄 Testing: Member upvoting comment...
✅ SUCCESS: Comment upvoted
   Before upvote: 0 upvotes
   After upvote: 1 upvotes

🔒 TEST 6: Question Closing System
-----------------------------------
🔄 Testing: First vote to close question...
   Current status: Open
   Close votes: 0/3 needed
✅ SUCCESS: First close vote recorded
   Close votes: 1/3 needed
   Question status: Open

🔄 Testing: Second vote to close question...
✅ SUCCESS: Second close vote recorded
   Close votes: 2/3 needed
   Question status: Open

🔄 Testing: Third vote to close question (should close it)...
   Created new member: Charlie for testing
✅ SUCCESS: Third close vote recorded
   Close votes: 3/3 needed
   Question status: Closed
   Question automatically closed due to 3 votes

👑 TEST 7: Moderator Actions Testing
-------------------------------------
🔄 Testing: Moderator reopening closed question...
   Before reopen: Question is Closed
✅ SUCCESS: Question reopened by moderator
   After reopen: Question is Open
   Close votes reset to: 0

🔄 Testing: Moderator deleting question...
   Before delete: Question deleted = false
✅ SUCCESS: Question deleted by moderator
   After delete: Question deleted = true

🔄 Testing: Moderator undeleting question...
   Before undelete: Question deleted = true
✅ SUCCESS: Question undeleted by moderator
   After undelete: Question deleted = false

⚠️  TEST 8: Edge Cases and Error Handling
------------------------------------------
🔄 Testing: Voting on non-existent question...
❌ ERROR: Should not be able to vote on non-existent question

🔄 Testing: Adding comment to non-existent question...
❌ ERROR: Should not be able to comment on non-existent question

📊 FINAL SUMMARY
=================
✅ Total users created: 4
✅ Total questions created: 1
✅ Total answers created: 1
✅ Total comments created: 2
✅ Question status: Open
✅ Question deleted: false
✅ Question upvotes: 1
✅ Answer upvotes: 1
✅ Comment upvotes: 1

🎉 All tests completed successfully!
🚀 StackOverflow Application Demo finished

BUILD SUCCESSFUL in 27s
```

## 📋 Functional Requirements

1. **Role-Based Access Control & Permission Management**

   - Guest users can only view/search content, Members can post/vote, Moderators have full control including content moderation

2. **Content Creation & Management System**

   - Users can create questions with tags, post answers and comments, with automatic ID generation and relationship tracking

3. **Search & Discovery Engine**

   - Case-insensitive search functionality across question titles and content with tag-based categorization

4. **Voting & Community Moderation System**

   - Upvote/downvote mechanism for all content types, community-driven question closing (3 votes), and moderator override capabilities

5. **Content Lifecycle Management**

   - Questions can be opened/closed, deleted/undeleted, with state tracking and automatic badge rewards for user engagement

6. **Data Persistence & Relationship Management**

   - Centralized in-memory storage with singleton pattern, maintaining relationships between users, questions, answers, and comments

7. **User Engagement & Recognition System**
   - Badge collection for active users, comprehensive activity tracking, and role-based privilege escalation

## 🏗️ Architecture Overview

The application follows a layered architecture with clear separation of concerns:

```
┌─────────────────────────────────────┐
│           Application Layer         │
│     (StackOverflowApplication)      │
└─────────────────┬───────────────────┘
                  │
┌─────────────────▼───────────────────┐
│           Service Layer             │
│         (InMemoryStore)             │
└─────────────────┬───────────────────┘
                  │
┌─────────────────▼───────────────────┐
│           Model Layer               │
│  (User, Question, Answer, Comment)  │
└─────────────────┬───────────────────┘
                  │
┌─────────────────▼───────────────────┐
│           Enum Layer                │
│    (Role, Tag, Badge)               │
└─────────────────────────────────────┘
```

## 📁 Project Structure

```
src/main/java/self/sd/stackoverflow/
├── StackOverflowApplication.java    # Main application class with demo
├── InMemoryStore.java               # Data management service (Singleton)
├── User.java                        # User model with role-based permissions
├── Question.java                    # Question model with lifecycle management
├── Answer.java                      # Answer model with voting system
├── Comment.java                     # Comment model for questions/answers
└── Enums/
    ├── Role.java                    # User roles (Guest, User, Moderator)
    ├── Tag.java                     # Programming language tags
    └── Badge.java                   # User achievement badges
```

## 🔧 Core Components

### 1. StackOverflowApplication.java

**Purpose**: Main application class that demonstrates all functionality

**Key Features**:

- Comprehensive test suite with 8 test categories
- Clear output with emojis and progress indicators
- Sleep delays for better readability
- Error handling and edge case testing
- Final summary with statistics

**Main Functions**:

- `main(String[] args)`: Entry point that runs all tests
- `sleep(int milliseconds)`: Helper method for output delays

### 2. InMemoryStore.java

**Purpose**: Central data management service using Singleton pattern

**Key Features**:

- Singleton pattern for centralized data access
- Auto-incrementing ID generation
- Case-insensitive search functionality
- Permission-based operation validation
- Relationship management between entities

**Core Methods**:

- `getInstance()`: Returns singleton instance
- `addUser()`: Creates and stores users
- `addQuestion()`: Creates and stores questions
- `addAnswer()`: Creates and stores answers
- `addCommentToQuestion()`: Creates comments on questions
- `addCommentToAnswer()`: Creates comments on answers
- `upvoteQuestion()`: Handles question upvoting
- `upvoteAnswer()`: Handles answer upvoting
- `upvoteComment()`: Handles comment upvoting
- `voteToCloseQuestion()`: Records close votes
- `reopenQuestion()`: Moderator action to reopen questions
- `deleteQuestion()`: Moderator action to delete questions
- `undeleteQuestion()`: Moderator action to restore questions
- `searchQuestions()`: Case-insensitive search functionality

### 3. User.java

**Purpose**: User model with role-based permission system

**Key Features**:

- Role-based access control
- Badge collection system
- Permission checking methods

**Core Methods**:

- `canPostQuestion()`: Checks if user can post questions
- `canPostAnswer()`: Checks if user can post answers
- `canComment()`: Checks if user can post comments
- `canVote()`: Checks if user can vote
- `canReopenOrClose()`: Checks if user has moderator privileges
- `addBadge()`: Adds achievement badges

### 4. Question.java

**Purpose**: Question model with lifecycle management

**Key Features**:

- Content management (title, content, tags)
- Answer and comment collections
- Voting system (upvotes)
- Question lifecycle management (open/closed, deleted/undeleted)
- Close voting system (requires 3 votes to close)

**Core Methods**:

- `addAnswer()`: Adds answers to the question
- `addComment()`: Adds comments to the question
- `addTag()`: Adds tags to the question
- `voteToClose()`: Records close votes (3 votes = auto-close)
- `closeByModerator()`: Moderator action to close
- `openByModerator()`: Moderator action to reopen
- `upvote()`: Increments upvote count
- `delete()`: Soft delete by moderator
- `undelete()`: Restore deleted question

### 5. Answer.java

**Purpose**: Answer model with voting system

**Key Features**:

- Content management
- Voting system (upvotes and downvotes)
- Comment collection
- Association with questions and users

**Core Methods**:

- `upVote()`: Increments upvote count
- `downVote()`: Increments downvote count
- `addComment()`: Adds comments to the answer
- `getUpvotes()`: Returns current upvote count

### 6. Comment.java

**Purpose**: Comment model for questions and answers

**Key Features**:

- Content management
- Voting system (upvotes and downvotes)
- Association with users
- Can be posted on questions or answers

**Core Methods**:

- `upVote()`: Increments upvote count
- `downVote()`: Increments downvote count
- `getUpvotes()`: Returns current upvote count

## 🎯 Design Patterns Used

### 1. Singleton Pattern

- **Location**: `InMemoryStore.java`
- **Purpose**: Ensures only one instance of the data store exists
- **Implementation**: Private constructor + static getInstance() method

### 2. Role-Based Access Control

- **Location**: `User.java` permission methods
- **Purpose**: Enforces different access levels based on user roles
- **Implementation**: Boolean methods checking user roles

### 3. Factory Pattern

- **Location**: `InMemoryStore.java` creation methods
- **Purpose**: Centralized object creation with auto-incrementing IDs
- **Implementation**: Methods that create and configure objects

## 🔄 Data Flow

1. **User Creation**: Users are created with specific roles and stored in the user map
2. **Question Posting**: Members create questions with tags, stored in question map
3. **Content Interaction**: Users post answers and comments, linked to questions
4. **Voting System**: Users vote on content, affecting vote counts and badges
5. **Moderation**: Moderators can close/reopen/delete questions
6. **Search**: Case-insensitive search across question titles and content

## 🚀 Running the Application

### Prerequisites

- Java 8 or higher
- Gradle build system

### Build and Run

```bash
# Compile the application
./gradlew compileJava

# Run the application
./gradlew bootRun
```
