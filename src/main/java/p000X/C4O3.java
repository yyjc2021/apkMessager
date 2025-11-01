package p000X;

/* renamed from: X.4O3 */
/* loaded from: classes3.dex */
public final class C4O3 {
    public InterfaceC76673fl A00;
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 98368);
    public final C0M4 A01 = new C271918d((InterfaceC76673fl) null, 16682);

    public C4O3(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public static String A00(String str) {
        String str2;
        if (str.startsWith("www.")) {
            String strSubstring = str.substring(4);
            switch (strSubstring.hashCode()) {
                case -364826023:
                    str2 = "facebook.com";
                    break;
                case 3294905:
                    str2 = "m.me";
                    break;
                case 97166346:
                    str2 = "fb.me";
                    break;
                case 1404265510:
                    str2 = "messenger.com";
                    break;
            }
            if (strSubstring.equals(str2)) {
                return strSubstring;
            }
        }
        return str;
    }
}
