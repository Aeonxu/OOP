/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gradecomputer;

/**
 *
 * @author LJ
 */
public class CollegeStudent extends Student {
    private double quizScore;
    private double examScore;

    
    CollegeStudent(String name, String id, double quizScore, double examScore) {
        super(name, id);
        this.quizScore = quizScore;
        this.examScore = examScore;
        
    }

      
    public double getQuizScore() {
        return quizScore;
    }

    public void setQuizScore(int quizScore) {
        this.quizScore = quizScore;
    }

    public double getExamScore() {
        return examScore;
    }

    public void setExamScore(int examScore) {
        this.examScore = examScore;
        
    }
    
    @Override
    public void setId(String id) {
        if (id != "A23-0000") {
            super.id = id;
        }
    }
    
    @Override
    public double computeGrade() {
        return (this.quizScore * 0.4) + (examScore * 0.6);
        
    }
    
}

