package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }
    //Case 1
    @Test
    public void test_equals_same_object() {
        Team t = new Team("f25-07");
        t.addMember("Jakinda Z.");
        assertEquals(true,t.equals(t)); 
    }
    //Case 2
    @Test
    public void test_equals_no_instance(){
        Team t = new Team("f25-07");
        String notATeam = "not a team";
        assertEquals(false,t.equals(notATeam));
    }
    //Case 3
    @Test
    public void test_equals_same_name_same_member(){
        Team t1 = new Team("TeamA");
        t1.addMember("A");

        Team t2 = new Team("TeamA");
        t2.addMember("A");

        assertEquals(true,t1.equals(t2));
    }
    @Test
    public void test_equals_same_name_different_member(){
        Team t1 = new Team("TeamA");
        t1.addMember("A");

        Team t2 = new Team("TeamA");
        t2.addMember("B");

        assertEquals(false,t1.equals(t2));
    }
    @Test
    public void test_equals_different_name_same_member(){
        Team t1 = new Team("TeamA");
        t1.addMember("A");

        Team t2 = new Team("TeamB");
        t2.addMember("A");

        assertEquals(false,t1.equals(t2));
    }
    @Test
    public void test_equals_different_name_different_member(){
        Team t1 = new Team("TeamA");
        t1.addMember("A");

        Team t2 = new Team("TeamB");
        t2.addMember("B");

        assertEquals(false,t1.equals(t2));
    }
    @Test
    public void test_equals_hash_code(){
        Team t = new Team("test-team");
        t.addMember("A");
        int result = t.hashCode();
        int expectedResult = -1226298632;
        assertEquals(expectedResult, result);
    }
}
