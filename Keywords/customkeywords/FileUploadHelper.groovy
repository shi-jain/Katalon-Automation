package customkeywords

import com.kms.katalon.core.annotation.Keyword

import java.awt.Toolkit
import java.awt.Robot
import java.awt.datatransfer.StringSelection
import java.awt.event.KeyEvent

class FileUploadHelper {

    @Keyword
    def selectFileFromWindow(String filename) throws Exception {

        String filePath = "C:\\Users\\Lenovo\\Desktop\\" + filename

        // Copy file path to clipboard
        StringSelection selection = new StringSelection(filePath)
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null)

        Robot robot = new Robot()
        robot.delay(1000)

        // CTRL + V
        robot.keyPress(KeyEvent.VK_CONTROL)
        robot.keyPress(KeyEvent.VK_V)
        robot.delay(500)
        robot.keyRelease(KeyEvent.VK_V)
        robot.keyRelease(KeyEvent.VK_CONTROL)

        // ENTER
        robot.keyPress(KeyEvent.VK_ENTER)
        robot.keyRelease(KeyEvent.VK_ENTER)
    }
}
