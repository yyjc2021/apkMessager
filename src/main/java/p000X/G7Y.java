package p000X;

/* loaded from: classes7.dex */
public final class G7Y {
    public String A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0007 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x002e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(String str) {
        String str2;
        switch (str.hashCode()) {
            case -1573191092:
                if (str.equals("people_an_tray_long_click")) {
                    return "people_tray";
                }
                return null;
            case -1329370001:
                str2 = "inbox_close_connections_long_click";
                if (!str.equals(str2)) {
                    return "universal_search";
                }
                break;
            case -578602922:
                if (str.equals("contact_manager_long_click")) {
                    return "contact_manager";
                }
                break;
            case 379114192:
                if (str.equals("see_all_active")) {
                    return "see_all_active";
                }
                break;
            case 384909102:
                str2 = "universal_search_noncontact_long_click";
                if (!str.equals(str2)) {
                }
                break;
            case 468594311:
                str2 = "universal_search_contact_long_click";
                if (!str.equals(str2)) {
                }
                break;
            case 1852541173:
                str2 = "inbox_an_tray_long_click";
                if (!str.equals(str2)) {
                }
                break;
        }
    }

    public final void A01(C2w4 c2w4, Integer num, String str, String str2) {
        if (this.A00 != null) {
            this.A00 = null;
        }
        String strA0i = C18P.A0i();
        this.A00 = strA0i;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msg_contact_long_press_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("long_press_session_id", strA0i);
            c62112rgA0A.A6X("target_id", C18O.A0c(str));
            String strA00 = A00(str2);
            if (strA00 == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC93734aB.A1M(c62112rgA0A, strA00);
            c62112rgA0A.A7f("action", "start");
            c62112rgA0A.A5q(c2w4, "presence_type");
            c62112rgA0A.A7f("item", null);
            c62112rgA0A.A6X("position", num != null ? C18O.A0b(num) : null);
            c62112rgA0A.Beo();
        }
    }
}
