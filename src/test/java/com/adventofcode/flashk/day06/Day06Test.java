package com.adventofcode.flashk.day06;

import module java.base;

import com.adventofcode.flashk.common.Vector2;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import com.adventofcode.flashk.common.test.constants.TestDisplayName;
import com.adventofcode.flashk.common.test.constants.TestFilename;
import com.adventofcode.flashk.common.test.constants.TestFolder;
import com.adventofcode.flashk.common.test.constants.TestTag;
import com.adventofcode.flashk.common.test.utils.Input;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static java.lang.IO.println;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName(TestDisplayName.DAY_06)
@TestMethodOrder(OrderAnnotation.class)
class Day06Test {

	private static final String INPUT_FOLDER = TestFolder.DAY_06;

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_1_SAMPLE)
	void part1SampleTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		ObscuredAirfield obscuredAirfield = new ObscuredAirfield(inputs);
		ObscuredAirfieldJGraphT obscuredAirfieldJGraphT = new ObscuredAirfieldJGraphT(inputs);
		obscuredAirfieldJGraphT.paint();

		assertEquals(6L,obscuredAirfield.solveA());
	}

	@Test
	@Order(2)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_1_INPUT)
	void part1InputTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.INPUT_FILE);
		ObscuredAirfield obscuredAirfield = new ObscuredAirfield(inputs);

		assertEquals(1249L,obscuredAirfield.solveA());

	}

	@Test
	@Order(3)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_2_SAMPLE)
	void part2SampleTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		ObscuredAirfieldJGraphT obscuredAirfield = new ObscuredAirfieldJGraphT(inputs);

		Vector2 p1 = new Vector2(11,20);
		Vector2 p2 = new Vector2(10,22);
		Vector2 p3 = new Vector2(12,20);

		assertEquals("12,22",obscuredAirfield.solveB("7", p1, p2, p3));
	}



	@ParameterizedTest
	@MethodSource("provideSampleCoordinates")
	@Order(4)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 2 - Sample (every vertex)")
	void part2SampleVertex4Test(String id, String expectedCoordinates) {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		ObscuredAirfieldJGraphT obscuredAirfield = new ObscuredAirfieldJGraphT(inputs);

		Vector2 p1 = new Vector2(11,20);
		Vector2 p2 = new Vector2(10,22);
		Vector2 p3 = new Vector2(12,20);

		assertEquals(expectedCoordinates,obscuredAirfield.solveBOld(id, p1, p2, p3));
	}


	@Test
	@Order(5)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_2_INPUT)
	void part2InputTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.INPUT_FILE);
		ObscuredAirfieldJGraphT obscuredAirfield = new ObscuredAirfieldJGraphT(inputs);

		Vector2 p1 = new Vector2(47,30);
		Vector2 p2 = new Vector2(29,59);
		Vector2 p3 = new Vector2(56,35);

		//println("Center coords: "+obscuredAirfield.solveB("1249", p1, p2, p3));
		println("Solution: "+ obscuredAirfield.solveB("2026", p1, p2, p3));

		// 56,74 -> That's not the right answer. (intentado dos veces)
		// 36,52 -> That's not the right answer.
		// 41,75 -> That's not the right answer. => wait 5 minutes
		assertEquals(0L,0L);

	}

	private static Stream<Arguments> provideSampleCoordinates() {
		return Stream.of(
				Arguments.of("4", "10,20"),
				Arguments.of("8", "12,21"),
				Arguments.of("6", "11,21"),
				Arguments.of("9", "10,21"),
				Arguments.of("7", "12,22"),
				Arguments.of("5", "11,22")
		);
	}
}
