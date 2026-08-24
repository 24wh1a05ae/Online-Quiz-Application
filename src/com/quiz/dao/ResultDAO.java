package com.quiz.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.quiz.database.DBConnection;
import com.quiz.model.Result;

public class ResultDAO {

    public boolean saveResult(Result result) {

        String sql = "INSERT INTO results " +
                "(user_id, score, total_questions, percentage) " +
                "VALUES (?, ?, ?, ?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, result.getUserId());
            statement.setInt(2, result.getScore());
            statement.setInt(3, result.getTotalQuestions());
            statement.setDouble(4, result.getPercentage());

            int rows = statement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }
}