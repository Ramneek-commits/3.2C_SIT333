package sit707_tasks;

import org.junit.Assert;
import org.junit.Test;

/**
 * DateUtilTest for SIT333 Credit Task
 * Equivalence Class Testing using JUnit
 */
public class DateUtilTest {

	@Test
	public void testStudentIdentity() {
		String studentId = "s223927982";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Ramneek Singh Bhangu";
		Assert.assertNotNull("Student name is null", studentName);
	}

	/*
	 * Valid Equivalence Class Tests
	 */

	// D1, M2, Y2 -> Day 1-28, 31-day month, non-leap year
	@Test
	public void testNormalDayIn31DayMonthShouldIncrement() {
		DateUtil date = new DateUtil(15, 1, 2023);
		System.out.println("testNormalDayIn31DayMonthShouldIncrement > " + date);
		date.increment();
		System.out.println(date);

		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void testNormalDayIn31DayMonthShouldDecrement() {
		DateUtil date = new DateUtil(15, 1, 2023);
		System.out.println("testNormalDayIn31DayMonthShouldDecrement > " + date);
		date.decrement();
		System.out.println(date);

		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	// D1, M1, Y2 -> Day 1-28, 30-day month, non-leap year
	@Test
	public void testNormalDayIn30DayMonthShouldIncrement() {
		DateUtil date = new DateUtil(15, 6, 2023);
		System.out.println("testNormalDayIn30DayMonthShouldIncrement > " + date);
		date.increment();
		System.out.println(date);

		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void testNormalDayIn30DayMonthShouldDecrement() {
		DateUtil date = new DateUtil(15, 6, 2023);
		System.out.println("testNormalDayIn30DayMonthShouldDecrement > " + date);
		date.decrement();
		System.out.println(date);

		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	// D1, M3, Y2 -> Day 1-28, February, non-leap year
	@Test
	public void testNormalDayInFebruaryNonLeapYearShouldIncrement() {
		DateUtil date = new DateUtil(15, 2, 2023);
		System.out.println("testNormalDayInFebruaryNonLeapYearShouldIncrement > " + date);
		date.increment();
		System.out.println(date);

		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void testNormalDayInFebruaryNonLeapYearShouldDecrement() {
		DateUtil date = new DateUtil(15, 2, 2023);
		System.out.println("testNormalDayInFebruaryNonLeapYearShouldDecrement > " + date);
		date.decrement();
		System.out.println(date);

		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	// D2, M3, Y1 -> Day 29, February, leap year
	@Test
	public void testLeapYearFebruary29ShouldIncrementToMarch1() {
		DateUtil date = new DateUtil(29, 2, 2024);
		System.out.println("testLeapYearFebruary29ShouldIncrementToMarch1 > " + date);
		date.increment();
		System.out.println(date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testLeapYearFebruary29ShouldDecrementToFebruary28() {
		DateUtil date = new DateUtil(29, 2, 2024);
		System.out.println("testLeapYearFebruary29ShouldDecrementToFebruary28 > " + date);
		date.decrement();
		System.out.println(date);

		Assert.assertEquals(28, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	// D3, M1, Y2 -> Day 30, 30-day month, non-leap year
	@Test
	public void testDay30In30DayMonthShouldIncrementToNextMonth() {
		DateUtil date = new DateUtil(30, 4, 2023);
		System.out.println("testDay30In30DayMonthShouldIncrementToNextMonth > " + date);
		date.increment();
		System.out.println(date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(5, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void testDay30In30DayMonthShouldDecrementToDay29() {
		DateUtil date = new DateUtil(30, 4, 2023);
		System.out.println("testDay30In30DayMonthShouldDecrementToDay29 > " + date);
		date.decrement();
		System.out.println(date);

		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(4, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	// D4, M2, Y2 -> Day 31, 31-day month, non-leap year
	@Test
	public void testDay31In31DayMonthShouldIncrementToNextMonth() {
		DateUtil date = new DateUtil(31, 1, 2023);
		System.out.println("testDay31In31DayMonthShouldIncrementToNextMonth > " + date);
		date.increment();
		System.out.println(date);

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void testDay31In31DayMonthShouldDecrementToDay30() {
		DateUtil date = new DateUtil(31, 1, 2023);
		System.out.println("testDay31In31DayMonthShouldDecrementToDay30 > " + date);
		date.decrement();
		System.out.println(date);

		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	/*
	 * Invalid Equivalence Class Tests
	 */

	// Invalid: 31 in a 30-day month
	@Test(expected = RuntimeException.class)
	public void testDay31In30DayMonthShouldBeInvalid() {
		DateUtil date = new DateUtil(31, 4, 2023);
		System.out.println(date);
	}

	// Invalid: 30 in February
	@Test(expected = RuntimeException.class)
	public void testDay30InFebruaryShouldBeInvalid() {
		DateUtil date = new DateUtil(30, 2, 2023);
		System.out.println(date);
	}

	// Invalid: 31 in February
	@Test(expected = RuntimeException.class)
	public void testDay31InFebruaryShouldBeInvalid() {
		DateUtil date = new DateUtil(31, 2, 2024);
		System.out.println(date);
	}

	// Invalid: 29 February in non-leap year
	@Test(expected = RuntimeException.class)
	public void testFebruary29InNonLeapYearShouldBeInvalid() {
		DateUtil date = new DateUtil(29, 2, 2023);
		System.out.println(date);
	}
}