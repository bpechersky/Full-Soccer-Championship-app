package com.example.soccer.model;

import jakarta.persistence.*;

@Entity
public class Goal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "`minute`")
    private int minute;


    @ManyToOne
    private Match match;

    @ManyToOne
    private Player player;

    private String type; // e.g., "header", "penalty", etc.

    public Goal() {}
    public Goal(int minute, Match match, Player player, String type) {
        this.minute = minute;
        this.match = match;
        this.player = player;
        this.type = type;
    }

    // Getters and setters omitted for brevity

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        this.minute = minute;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
