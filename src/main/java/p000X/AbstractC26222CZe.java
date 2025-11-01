package p000X;

/* renamed from: X.CZe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26222CZe {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return C18M.A00(172);
            case 1:
                return "virtual_device_id";
            case 2:
                return "device_created_on";
            case 3:
                return "virtual_device_type";
            case 4:
                return "cloud_service_account";
            case 5:
                return "hsm_pin_normalization_status";
            case 6:
                return "migration_status";
            case 7:
                return "security_question_type";
            case 8:
                return "trusted_contact_id";
            default:
                return "recovery_code";
        }
    }
}
