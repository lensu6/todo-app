package TodoApp.src.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import TodoApp.src.exception.DataAccessException;
import TodoApp.src.model.AccountUser;

public class TaskService {

    private String ADD_TASK = "INSERT INTO todo("
            + "user_id, todo_title, todo_description, todo_due_date, todo_priority, todo_created_date)"
            + "VALUES(?, ?, ?, ?, ?, ?)";

    // DBに接続してタスク情報を登録する処理を行う
    public void addTask(AccountUser accountUser, String todoTitle, String todoDescription, LocalDate todoDueDate,
            String todoPriority,
            String todoCreatedDate) throws DataAccessException {
        try {
            try (Connection connection = DbConnection.open();
                    PreparedStatement preparedStatement = connection.prepareStatement(ADD_TASK);) {
                preparedStatement.setInt(1, accountUser.getId());
                preparedStatement.setString(2, todoTitle);
                preparedStatement.setString(3, todoDescription);
                preparedStatement.setObject(4, todoDueDate);
                preparedStatement.setString(5, todoPriority);
                preparedStatement.setString(6, todoCreatedDate);
                int resultCount = preparedStatement.executeUpdate();
                if (resultCount == 0) {
                    throw new DataAccessException("タスクの追加に失敗しました。", null);
                }
            }
        } catch (ClassNotFoundException e) {
            throw new DataAccessException("データベース接続に失敗しました。", e);
        } catch (SQLException e) {
            throw new DataAccessException("タスクの追加に失敗しました。", e);
        }
    }

    public LocalDate translateDeadline(String taskDeadline) throws DataAccessException {
        if (taskDeadline.isEmpty()) {
            return null;
        }
        try {
            LocalDate deadlineOfTask = LocalDate.parse(taskDeadline);
            return deadlineOfTask;
        } catch (DateTimeParseException e) {
            throw new DataAccessException("期限の形式が正しくありません。yyyy-MM-ddの形式で入力してください。", e);
        }
    }

    public String validateTaskPriority(String taskPriority) throws DataAccessException {
        if (taskPriority.isEmpty()) {
            taskPriority = "MEDIUM"; // デフォルト値を設定
            return taskPriority;
        }
        if (taskPriority.equals("HIGH") || taskPriority.equals("MEDIUM") || taskPriority.equals("LOW")) {
            return taskPriority;
        } else {
            throw new DataAccessException("優先度の形式が正しくありません。", null);
        }
    }

    public String validateTaskState(String taskState) throws DataAccessException {
        if (taskState.isEmpty()) {
            taskState = "IN_PROGRESS"; // デフォルト値を設定
            return taskState;
        }
        if (taskState.equals("IN_PROGRESS") || taskState.equals("COMPLETED") || taskState.equals("EXPIRED")) {
            return taskState;
        } else {
            throw new DataAccessException("タスクの状態の形式が正しくありません。", null);
        }
    }
}
