package com.carmel.myapplication.models;


import java.util.ArrayList;

public class Player {

    // פרטים אישיים
    private int playerId;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String password;
    private String phone;

    // ניקוד והתקדמות
    private int xp;
    private int coins;
    private int dailyStreak;
    private int score;

    // הישגים
    private ArrayList<String> achievements;

    // בנאי
    public Player(int playerId, String firstName,
                  String lastName, String username,
                  String email, String password,
                  String phone) {

        this.playerId = playerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.email = email;
        this.password = password;
        this.phone = phone;

        this.xp = 0;
        this.coins = 0;
        this.dailyStreak = 0;
        this.score = 0;

        achievements = new ArrayList<>();
    }

    public Player() {
    }

    // הוספת נקודות ניסיון
    public void addXP(int amount) {
        if (amount > 0) {
            xp += amount;
        }
    }

    // הוספת מטבעות
    public void addCoins(int amount) {
        if (amount > 0) {
            coins += amount;
        }
    }

    // קניית עזר
    public boolean spendCoins(int amount) {
        if (amount > 0 && coins >= amount) {
            coins -= amount;
            return true;
        }
        return false;
    }

    // חישוב דרגת השחקן
    public String getRank() {

        if (xp >= 10000) return "מערכת אקולוגית";
        if (xp >= 5000) return "אורגניזם";
        if (xp >= 2500) return "מערכת";
        if (xp >= 1000) return "איבר";
        if (xp >= 400) return "רקמה";

        return "תא";
    }

    // עדכון רצף כניסות
    public void increaseDailyStreak() {
        dailyStreak++;
    }

    // הוספת הישג
    public void addAchievement(String achievement) {
        if (!achievements.contains(achievement)) {
            achievements.add(achievement);
        }
    }

    // בדיקה האם הישג נפתח
    public boolean hasAchievement(String achievement) {
        return achievements.contains(achievement);
    }

    // ניקוד בתחרות
    public void addPoints(int points) {
        if (points > 0) {
            score += points;
        }
    }

    // איפוס ניקוד בתחרות
    public void resetScore() {
        score = 0;
    }

    // Getters

    public int getPlayerId() {
        return playerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public int getXP() {
        return xp;
    }

    public int getCoins() {
        return coins;
    }

    public int getDailyStreak() {
        return dailyStreak;
    }

    public int getScore() {
        return score;
    }

    public ArrayList<String> getAchievements() {
        return new ArrayList<>(achievements);
    }

    // Setters

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public int getXp() {
        return xp;
    }

    public void setXp(int xp) {
        this.xp = xp;
    }

    public void setCoins(int coins) {
        this.coins = coins;
    }

    public void setDailyStreak(int dailyStreak) {
        this.dailyStreak = dailyStreak;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setAchievements(ArrayList<String> achievements) {
        this.achievements = achievements;
    }

    @Override
    public String toString() {
        return "Player{" +
                "playerId=" + playerId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", phone='" + phone + '\'' +
                ", xp=" + xp +
                ", coins=" + coins +
                ", dailyStreak=" + dailyStreak +
                ", score=" + score +
                ", achievements=" + achievements +
                '}';
    }
}
