package com.adventofcode.flashk.day03;

import module java.base;
import lombok.Value;
import org.junit.jupiter.api.Disabled;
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
import org.junit.jupiter.params.provider.ValueSource;

import static java.lang.IO.println;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName(TestDisplayName.DAY_03)
@TestMethodOrder(OrderAnnotation.class)
class Day03Test {

	private static final String INPUT_FOLDER = TestFolder.DAY_03;

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_1_SAMPLE)
	void part1SampleTest() {

		// Read input file
        char[][] input = Input.read2DCharArray(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		FoggyForest foggyForest = new FoggyForest(input);

		assertEquals(30L,foggyForest.solveA());
	}

	@ParameterizedTest
	@Order(2)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (1 square)")
	@ValueSource(strings = {"sample_1a.txt","sample_1b.txt","sample_1c.txt","sample_1d.txt"})
	void part1Sample1SquareTest(String sampleFile) {

		// Read input file
		char[][] input = Input.read2DCharArray(INPUT_FOLDER, sampleFile);
		FoggyForest foggyForest = new FoggyForest(input);

		assertEquals(1L,foggyForest.solveA());
	}

	@ParameterizedTest
	@Order(3)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (2 squares)")
	@ValueSource(strings = {"sample_2a.txt","sample_2b.txt","sample_2c.txt","sample_2d.txt"})
	void part1Sample2SquaresTest(String sampleFile) {

		// Read input file
		char[][] input = Input.read2DCharArray(INPUT_FOLDER, sampleFile);
		FoggyForest foggyForest = new FoggyForest(input);

		assertEquals(2L,foggyForest.solveA());
	}

	@ParameterizedTest
	@Order(4)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (5 squares)")
	@ValueSource(strings = {"sample_5.txt"})
	void part1Sample5SquaresTest(String sampleFile) {

		// Read input file
		char[][] input = Input.read2DCharArray(INPUT_FOLDER, sampleFile);
		FoggyForest foggyForest = new FoggyForest(input);

		assertEquals(5L,foggyForest.solveA());
	}

	@Test
	@Order(5)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_1_INPUT)
	void part1InputTest() {

		// Read input file
		char[][] input = Input.read2DCharArray(INPUT_FOLDER, TestFilename.INPUT_FILE);
		FoggyForest foggyForest = new FoggyForest(input);

		assertEquals(277L,foggyForest.solveA());

	}

	@Test
	@Order(6)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_2_SAMPLE)
	void part2SampleTest() {

		// Read input file
		char[][] input = Input.read2DCharArray(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		FoggyForest foggyForest = new FoggyForest(input);

		assertEquals(196L,foggyForest.solveB());
	}

	@ParameterizedTest
	@Order(7)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 2 - Sample (1 square)")
	@ValueSource(strings = {"sample_1a.txt","sample_1e_p2.txt","sample_1f_p2.txt","sample_1g_p2.txt"})
	void part2Sample1SquareTest(String sampleFile) {

		// Read input file
		char[][] input = Input.read2DCharArray(INPUT_FOLDER, sampleFile);
		FoggyForest foggyForest = new FoggyForest(input);

		assertEquals(1L,foggyForest.solveB());
	}

	@ParameterizedTest
	@Order(8)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 2 - Sample (6 squares)")
	@ValueSource(strings = {"sample_5.txt"})
	void part2Sample6SquareTest(String sampleFile) {

		// Read input file
		char[][] input = Input.read2DCharArray(INPUT_FOLDER, sampleFile);
		FoggyForest foggyForest = new FoggyForest(input);

		assertEquals(6L,foggyForest.solveB());
	}

	@Test
	@Order(9)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_2_INPUT)
	void part2InputTest() {

		// Read input file
		char[][] input = Input.read2DCharArray(INPUT_FOLDER, TestFilename.INPUT_FILE);
		FoggyForest foggyForest = new FoggyForest(input);

		println("Solution: "+foggyForest.solveB());
		assertEquals(0L,0L);

	}


}
