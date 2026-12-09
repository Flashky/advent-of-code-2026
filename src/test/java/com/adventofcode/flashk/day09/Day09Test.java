package com.adventofcode.flashk.day09;

import module java.base;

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

import static java.lang.IO.println;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName(TestDisplayName.DAY_09)
@TestMethodOrder(OrderAnnotation.class)
class Day09Test {

	private static final String INPUT_FOLDER = TestFolder.DAY_09;


	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_1_SINGLE_SAMPLE)
	void part1SampleSingleTest() {

		// Read input file
		char[][] inputs = Input.read2DCharArray(INPUT_FOLDER, TestFilename.SAMPLE_SINGLE_FILE);
		PeacefulParlor peacefulParlor = new PeacefulParlor(inputs);

		assertEquals(50104L,peacefulParlor.solveA());
	}


	@Test
	@Order(2)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_1_SAMPLE)
	void part1SampleTest() {

		// Read input file
		char[][] inputs = Input.read2DCharArray(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PeacefulParlor peacefulParlor = new PeacefulParlor(inputs);

		assertEquals(290521L, peacefulParlor.solveA());
	}

	@Test
	@Order(3)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (larger)")
	void part1SampleLargerTest() {

		// Read input file
		char[][] inputs = Input.read2DCharArray(INPUT_FOLDER, "sample_larger.txt");
		PeacefulParlor peacefulParlor = new PeacefulParlor(inputs);

		assertEquals(1853455L, peacefulParlor.solveA());
	}


	@Test
	@Order(4)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_1_INPUT)
	void part1InputTest() {

		// Read input file
		char[][] inputs = Input.read2DCharArray(INPUT_FOLDER, TestFilename.INPUT_FILE);
		PeacefulParlor peacefulParlor = new PeacefulParlor(inputs);

		assertEquals(7906983895L,peacefulParlor.solveA());

	}


	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_2_SINGLE_SAMPLE)
	void part2SampleSingleTest() {

		// Read input file
		char[][] inputs = Input.read2DCharArray(INPUT_FOLDER, TestFilename.SAMPLE_SINGLE_FILE);
		PeacefulParlor peacefulParlor = new PeacefulParlor(inputs);

		assertEquals(50104L,peacefulParlor.solveB());
	}


	@Test
	@Order(5)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_2_SAMPLE)
	void part2SampleTest() {

		// Read input file
		char[][] inputs = Input.read2DCharArray(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PeacefulParlor peacefulParlor = new PeacefulParlor(inputs);

		assertEquals(662985L,peacefulParlor.solveB());
	}

	@Test
	@Order(6)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 2 - Sample (larger)")
	void part2SampleLargerTest() {

		// Read input file
		char[][] inputs = Input.read2DCharArray(INPUT_FOLDER, "sample_larger.txt");
		PeacefulParlor peacefulParlor = new PeacefulParlor(inputs);

		assertEquals(2663193L,peacefulParlor.solveB());
	}

	@Test
	@Order(7)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_2_INPUT)
	void part2InputTest() {

		// Read input file
		char[][] inputs = Input.read2DCharArray(INPUT_FOLDER, TestFilename.INPUT_FILE);
		PeacefulParlor peacefulParlor = new PeacefulParlor(inputs);

		println("Solution: "+peacefulParlor.solveB());
		assertEquals(0L, 0L);

	}

}
