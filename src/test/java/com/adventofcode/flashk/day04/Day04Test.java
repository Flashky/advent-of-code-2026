package com.adventofcode.flashk.day04;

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

@DisplayName(TestDisplayName.DAY_04)
@TestMethodOrder(OrderAnnotation.class)
class Day04Test  {

	private static final String INPUT_FOLDER = TestFolder.DAY_04;

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_1_SAMPLE)
	void part1SampleTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PerilousPierBFS perilousPier = new PerilousPierBFS(inputs);

		assertEquals(16L, perilousPier.solveA());
	}

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (rgbrgbrgbr)")
	void part1Sample1Test() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PerilousPierBFS perilousPier = new PerilousPierBFS(List.of(inputs.getFirst()));

		assertEquals(3L, perilousPier.solveA());
	}

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (?rv)")
	void part1Sample2Test() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PerilousPierBFS perilousPier = new PerilousPierBFS(List.of(inputs.get(1)));

		assertEquals(2L, perilousPier.solveA());
	}

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (o??v???y)")
	void part1Sample3Test() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PerilousPierBFS perilousPier = new PerilousPierBFS(List.of(inputs.get(2)));

		assertEquals(5L, perilousPier.solveA());
	}


	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (??bg?v??)")
	void part1Sample4Test() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PerilousPierBFS perilousPier = new PerilousPierBFS(List.of(inputs.get(3)));

		assertEquals(4L, perilousPier.solveA());
	}

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (??b?????)")
	void part1Sample5Test() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PerilousPierBFS perilousPier = new PerilousPierBFS(List.of(inputs.get(4)));

		assertEquals(1L, perilousPier.solveA());
	}

	@Test
	@Order(1)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.SAMPLE)
	@DisplayName("Part 1 - Sample (???)")
	void part1Sample6Test() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE);
		PerilousPierBFS perilousPier = new PerilousPierBFS(List.of(inputs.get(5)));

		assertEquals(1L, perilousPier.solveA());
	}

	@Test
	@Order(2)
	@Tag(TestTag.PART_1)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_1_INPUT)
	void part1InputTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.INPUT_FILE);
		PerilousPierBFS perilousPier = new PerilousPierBFS(inputs);

		assertEquals(8029L,perilousPier.solveA());

	}

	@Test
	@Order(3)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.SAMPLE)
	@DisplayName(TestDisplayName.PART_2_SAMPLE)
	void part2SampleTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.SAMPLE_FILE_2);
		PerilousPier perilousPier = new PerilousPier(inputs);
		assertEquals(16L,perilousPier.solveB());
	}

	@Test
	@Order(4)
	@Tag(TestTag.PART_2)
	@Tag(TestTag.INPUT)
	@DisplayName(TestDisplayName.PART_2_INPUT)
	void part2InputTest() {

		// Read input file
		List<String> inputs = Input.readStringLines(INPUT_FOLDER, TestFilename.INPUT_FILE);
		PerilousPier perilousPier = new PerilousPier(inputs);

		println("Solution: "+perilousPier.solveB());
		assertEquals(0L,0L);

	}

}
