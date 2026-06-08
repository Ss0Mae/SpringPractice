import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("SubArray Sum 알고리즘 단위 테스트")
class SubArraySumTest {

    private SubArraySum subArraySum;

    @BeforeEach
    void setUp() {
        subArraySum = new SubArraySum();
    }

    @Nested
    @DisplayName("성공 케이스 (True 반환)")
    class SuccessCases {

        @Test
        @DisplayName("연속된 서브 어레이의 합이 target과 일치하는 경우")
        void shouldReturnTrueWhenSubArraySumMatchesTarget() {
            // given: [1, 2, 3, 4, 5], target = 9 (2 + 3 + 4 = 9)
            List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
            int target = 9;

            // when & then
            assertTrue(subArraySum.algo(nums, target));
        }

        @Test
        @DisplayName("배열의 단일 원소가 target과 일치하는 경우")
        void shouldReturnTrueWhenSingleElementMatchesTarget() {
            // given: [1, 2, 7, 4], target = 7
            List<Integer> nums = Arrays.asList(1, 2, 7, 4);
            int target = 7;

            // when & then
            assertTrue(subArraySum.algo(nums, target));
        }

        @Test
        @DisplayName("배열 전체의 합이 target과 일치하는 경우")
        void shouldReturnTrueWhenEntireArraySumMatchesTarget() {
            // given: [1, 2, 3], target = 6
            List<Integer> nums = Arrays.asList(1, 2, 3);
            int target = 6;

            // when & then
            assertTrue(subArraySum.algo(nums, target));
        }
    }

    @Nested
    @DisplayName("실패 케이스 (False 반환)")
    class FailureCases {

        @Test
        @DisplayName("어떤 서브 어레이를 더해도 target을 만들 수 없는 경우")
        void shouldReturnFalseWhenNoSubArrayMatchesTarget() {
            // given: [1, 2, 3], target = 7
            List<Integer> nums = Arrays.asList(1, 2, 3);
            int target = 7;

            // when & then
            assertFalse(subArraySum.algo(nums, target));
        }

        @Test
        @DisplayName("원소들을 띄엄띄엄 더하면 target이 되지만, '연속된(subArray)' 합으로는 만들 수 없는 경우")
        void shouldReturnFalseWhenSumIsNotContinuous() {
            // given: [1, 5, 2, 6], target = 7 (1+6=7이지만 연속되지 않음)
            List<Integer> nums = Arrays.asList(1, 5, 3, 6);
            int target = 7;

            // when & then
            assertFalse(subArraySum.algo(nums, target));
        }
    }

    @Nested
    @DisplayName("예외 및 경계 조건 케이스")
    class EdgeCases {

        @Test
        @DisplayName("빈 리스트가 주어졌을 경우 false를 반환해야 한다")
        void shouldReturnFalseWhenListIsEmpty() {
            // given
            List<Integer> nums = Collections.emptyList();
            int target = 5;

            // when & then
            assertFalse(subArraySum.algo(nums, target));
        }

        @Test
        @DisplayName("target이 0인 경우 (음수가 없는 한 빈 서브어레이를 허용하지 않는다면 false 혹은 원소 중 0이 있어야 함)")
        void shouldReturnTrueOnlyIfZeroExistsWhenTargetIsZero() {
            // given: 0이 없는 배열에서 target이 0일 때
            List<Integer> nums = Arrays.asList(1, 2, 3);
            assertFalse(subArraySum.algo(nums, 0));

            // given: 0을 포함한 배열에서 target이 0일 때
            List<Integer> numsWithZero = Arrays.asList(1, 0, 3);
            assertTrue(subArraySum.algo(numsWithZero, 0));
        }
    }
}