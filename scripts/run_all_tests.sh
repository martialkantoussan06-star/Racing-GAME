#!/bin/bash

# Racing Game - Complete Test Suite Runner
# Runs all unit, integration, and sequence tests with coverage reports

echo "╔════════════════════════════════════════════════════════════════════╗"
echo "║           RACING GAME - COMPLETE TEST SUITE RUNNER                ║"
echo "╚════════════════════════════════════════════════════════════════════╝"
echo ""

# Get the root project directory
PROJECT_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$PROJECT_ROOT"

echo "📁 Project Root: $PROJECT_ROOT"
echo ""

# Clean test cache to ensure fresh execution
echo "🧹 Cleaning test cache..."
rm -rf core/build/test-results core/build/reports/tests 2>/dev/null
echo ""

# Run all tests with JaCoCo coverage
echo "🧪 Running all tests..."
echo ""

./gradlew :core:test :core:jacocoTestReport --no-daemon --rerun-tasks

TEST_EXIT_CODE=$?

echo ""
echo "╔════════════════════════════════════════════════════════════════════╗"

if [ $TEST_EXIT_CODE -eq 0 ]; then
    echo "║                    ✅ ALL TESTS PASSED! ✅                          ║"
    echo "╚════════════════════════════════════════════════════════════════════╝"
    echo ""
    echo "📊 Report Locations:"
    echo "   • Test Results: $PROJECT_ROOT/core/build/reports/tests/test/index.html"
    echo "   • Code Coverage: $PROJECT_ROOT/core/build/reports/jacoco/test/html/index.html"
    echo ""
    echo "✨ Summary:"
    echo "   • Unit Tests (VehiculeTest, VoitureTest, CircuitTest, CourseTest)"
    echo "   • Integration Tests (RaceIntegrationTest)"
    echo "   • Sequence Tests (GameplaySequenceTest)"
    echo ""
else
    echo "║                   ❌ TESTS FAILED ❌                              ║"
    echo "╚════════════════════════════════════════════════════════════════════╝"
    echo ""
    echo "Check the error messages above for details."
    echo ""
fi

exit $TEST_EXIT_CODE
