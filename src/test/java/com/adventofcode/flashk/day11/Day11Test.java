package com.adventofcode.flashk.day11;

import module java.base;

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

@DisplayName(TestDisplayName.DAY_11)
@TestMethodOrder(OrderAnnotation.class)
class Day11Test {

	private static final String INPUT_FOLDER = TestFolder.DAY_11;

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_1_SAMPLE)
	void part1SampleTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		SprawlingWarehouse sprawlingWarehouse = new SprawlingWarehouse(inputs);

		assertEquals(3545L,sprawlingWarehouse.solveA(2026));
	}

	@Test
	@Order(2)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_1_INPUT)
	void part1InputTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.INPUT_FILE);
		SprawlingWarehouse sprawlingWarehouse = new SprawlingWarehouse(inputs);

		assertEquals(12252155L,sprawlingWarehouse.solveA(2026));

	}

	@ParameterizedTest
	@Order(3)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_2_DEBUG)
	@ValueSource(longs = {412, 415, 416, 421, 422, 423, 424, 429, 430, 433, 438, 441, 442, 447,
			448, 449, 450, 455, 456, 459, 460, 463, 464, 469, 470, 471, 472, 477,
			478, 481, 486, 489, 490, 495, 496, 497, 498, 503, 504, 507})
	void part2SampleDebugTest(long locationId) {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		SprawlingWarehouse sprawlingWarehouse = new SprawlingWarehouse(inputs);

		assertEquals(2026L,sprawlingWarehouse.solveA(locationId));
	}

	@Test
	@Order(3)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_2_SAMPLE)
	@Disabled
	void part2SampleTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		SprawlingWarehouse sprawlingWarehouse = new SprawlingWarehouse(inputs);

		assertEquals(40L,sprawlingWarehouse.solveB());
	}

	@Test
	@Order(4)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_2_INPUT)
	@Disabled
	void part2InputTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.INPUT_FILE);
		SprawlingWarehouse sprawlingWarehouse = new SprawlingWarehouse(inputs);

		println("Solution: "+sprawlingWarehouse.solveB());
		assertEquals(0L,0L);

	}


}
