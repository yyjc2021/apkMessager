package p000X;

/* renamed from: X.CYj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26202CYj {
    public String A00() {
        int i;
        switch (((C25799CDl) this).f1131$t) {
            case 0:
                return "com.facebook.katana";
            case 1:
                i = 118;
                break;
            case 2:
                return "com.facebook.mlite";
            case 3:
                return "com.facebook.orca";
            case 4:
                i = 20;
                break;
            case 5:
                i = 66;
                break;
            case 6:
                i = 65;
                break;
            case 7:
                return "com.whatsapp";
            case 8:
                i = 44;
                break;
            default:
                return null;
        }
        return AnonymousClass000.A00(i);
    }

    public String A01() {
        switch (((C25799CDl) this).f1131$t) {
            case 0:
                return "Facebook";
            case 1:
                return "Facebook Lite";
            case 2:
                return "Messenger Lite";
            case 3:
                return "Messenger";
            case 4:
                return "Instagram";
            case 5:
                return "Instagram Lite";
            case 6:
                return "Threads";
            case 7:
                return "WhatsApp";
            case 8:
                return "Meta AI";
            default:
                return null;
        }
    }

    public String toString() {
        return A01();
    }
}
