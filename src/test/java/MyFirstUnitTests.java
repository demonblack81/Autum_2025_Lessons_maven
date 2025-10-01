import org.example.ExtendedCheckList;
import org.example.Levels;
import org.example.TestStatus;
import org.testng.Assert;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyFirstUnitTests {
    ExtendedCheckList checkList;

    @BeforeTest  (alwaysRun= true)
    public void setUp() {
        int id = 1;
        String name = "Add Class";
        String description = "Example how to create Class";
        Levels levels = Levels.smoke;
        TestStatus status = TestStatus.passed;
        checkList = new ExtendedCheckList(id, name, description, levels, status);
        checkList.addRunStep("Add new file in project");
        checkList.addExteptedStep("File add in project");
    }


    @Test (groups = "positive")
    public void checkAddRunStepTest() {
        checkList.addRunStep("Add new step in class");
        Assert.assertEquals(checkList.curentRunStep, 2);
    }

    @Test (groups = "positive")
    public void checkAddExteptedStep() {
        checkList.addExteptedStep("Add new extepted step in class");
        Assert.assertEquals(checkList.curentExteptedStep, 2);
    }

    @Test (groups = "positive")
    public void checkRemoveRunStepFromClass() {
        checkList.addRunStep("Add new step in class");
        checkList.removeRunStep();
        Assert.assertEquals(checkList.curentRunStep, 1);
    }

    @Test(groups = "negative", expectedExceptions = IndexOutOfBoundsException.class)
    public void checkRemoveAllExteptedStep() throws IndexOutOfBoundsException {
        checkList.removeExteptedStep();
        checkList.removeExteptedStep();
        Assert.assertEquals(checkList.curentExteptedStep, 0);
    }
}
