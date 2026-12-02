package happy_snack_supermarket;

import java.util.HashMap;
import java.util.Map;

class ContactInfo implements Contactable {
    private String phone;
    private String email;
    private Map<String, String> socialMedia = new HashMap<>();

    @Override
    public Map<String, String> getContactInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("phone", phone);
        info.put("email", email);
        info.putAll(socialMedia);
        return info;
    }

    public void updatePhone(String newNumber) {
        this.phone = newNumber;
    }
}

