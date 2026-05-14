package productionline;

import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Step 18-20 - EmployeeInfo class
 * Creates employee audit trail information with name, employee code, and department ID.
 * Department ID is stored encrypted (reversed) for security.
 */
public class EmployeeInfo {

    private StringBuilder name;
    private String code;

    // Step 19 fields
    private String deptId;
    private Pattern p;
    private Scanner input;

    public EmployeeInfo() {
        // Step 19: Pattern for department code: first letter uppercase, 3 lowercase, 2 digits
        p = Pattern.compile("[A-Z][a-z]{3}[0-9]{2}");

        input = new Scanner(System.in);
        setName();
        setDeptId();
        input.close();
    }

    // --- Step 18 methods ---

    public StringBuilder getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    private void setName() {
        name = new StringBuilder(inputName());
        if (checkName(name)) {
            createEmployeeCode(name);
        } else {
            code = "guest";
        }
    }

    private void createEmployeeCode(StringBuilder name) {
        // Take first letter of first name + full last name
        int spaceIndex = name.indexOf(" ");
        char firstInitial = name.charAt(0);
        String lastName = name.substring(spaceIndex + 1);
        code = firstInitial + lastName;
    }

    private String inputName() {
        System.out.print("Enter employee full name: ");
        return input.nextLine();
    }

    private boolean checkName(StringBuilder name) {
        return name.toString().contains(" ");
    }

    // --- Step 19 methods ---

    public String getDeptId() {
        return deptId;
    }

    private void setDeptId() {
        String rawId = getId();
        if (validId(rawId)) {
            // Step 20: encrypt (reverse) valid deptId before storing
            deptId = reverseString(rawId);
        } else {
            deptId = "None01";
        }
    }

    private String getId() {
        System.out.print("Enter department code (format: Xyyy##): ");
        return input.nextLine();
    }

    private boolean validId(String id) {
        return p.matcher(id).matches();
    }

    // Step 20 - Recursive reversal of department ID string
    public String reverseString(String id) {
        if (id.isEmpty()) {
            return id;
        }
        return reverseString(id.substring(1)) + id.charAt(0);
    }

    // Step 19 - toString override to display both code and deptId
    @Override
    public String toString() {
        return "Employee Code : " + code + "\n"
             + "Department ID : " + deptId;
    }
}
