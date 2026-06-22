package com.example.lab6;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

@RunWith(AndroidJUnit4.class)
public class LoginEspressoTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> activityScenarioRule =
            new ActivityScenarioRule<>(LoginActivity.class);

    @Test
    public void loginWithInvalidName_shouldShowError() {
        onView(withId(R.id.edtUsername)).perform(typeText("user"), closeSoftKeyboard());
        onView(withId(R.id.edtPassword)).perform(typeText("password123"), closeSoftKeyboard());
        onView(withId(R.id.btnLogin)).perform(click());
        onView(withId(R.id.loginTxt)).check(matches(withText("Name is invalid")));
    }

    @Test
    public void loginWithInvalidPassword_shouldShowError() {
        onView(withId(R.id.edtUsername)).perform(typeText("John"), closeSoftKeyboard());
        onView(withId(R.id.edtPassword)).perform(typeText(""), closeSoftKeyboard());
        onView(withId(R.id.btnLogin)).perform(click());
        onView(withId(R.id.loginTxt)).check(matches(withText("Password is invalid")));
    }

    @Test
    public void loginWithValidCredentials_shouldShowSuccess() {
        onView(withId(R.id.edtUsername)).perform(typeText("John"), closeSoftKeyboard());
        onView(withId(R.id.edtPassword)).perform(typeText("password123"), closeSoftKeyboard());
        onView(withId(R.id.btnLogin)).perform(click());
        onView(withId(R.id.loginTxt)).check(matches(withText("Login successful")));
    }
}