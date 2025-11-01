package p000X;

/* renamed from: X.1NI */
/* loaded from: classes2.dex */
public final class C1NI {
    public static volatile InterfaceC12540aG A00;

    public static void A00(String str, Integer num, String str2) {
        String str3;
        if (A00 == null) {
            C18960nH.A0O(C1NI.class.getName(), "Logger is null, skip logging for: %s", str);
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(A00, "messenger_msys_securemessage");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("call_site", str);
            switch (num.intValue()) {
                case 0:
                    str3 = "ERROR";
                    break;
                case 1:
                    str3 = "WARN";
                    break;
                default:
                    str3 = "INFO";
                    break;
            }
            c62112rgA0A.A7f("event_type", str3);
            c62112rgA0A.A7f("extra_info", str2);
            c62112rgA0A.Beo();
        }
    }
}
