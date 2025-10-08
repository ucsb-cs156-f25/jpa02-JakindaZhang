package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        assertEquals("Jakinda Z.", Developer.getName());
    }

    @Test
    public void getGithubId_returns_correct_GithubId(){
        assertEquals("JakindaZhang", Developer.getGithubId());
    }
    @Test
    public void getTeam_returns_team_with_correct_name() {
        Team  t = Developer.getTeam();
        assertEquals("f25-07", t.getName());
        assertTrue(t.getMembers().contains("Arman S."),"Team should contain Arman S.");
        assertTrue(t.getMembers().contains("Evelyn X."),"Team should contain Evelyn X.");
        assertTrue(t.getMembers().contains("Ian S."),"Team should contain Ian S.");
        assertTrue(t.getMembers().contains("Jakinda Z."),"Team should contain Jakinda Z.");
        assertTrue(t.getMembers().contains("Matthew M."),"Team should contain Matthew M.");
        assertTrue(t.getMembers().contains("Yuchao Z."),"Team should contain Yuchao Z.");
    }
}
