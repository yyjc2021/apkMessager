package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: X.5J9 */
/* loaded from: classes4.dex */
public final class C5J9 {
    public C1ZI A00;
    public final C0M4 A01;
    public final C1ZH A02;

    @NeverInline
    public C5J9() {
        C1ZH c1zh = (C1ZH) C272118f.A01(16645);
        this.A02 = c1zh;
        this.A01 = new C271818c(65723);
        this.A00 = c1zh.A00("notification_instance");
    }

    public static void A00(C2R7 c2r7, C5J9 c5j9) {
        if (C18960nH.A01.BYv(2)) {
            c2r7.A08("pigeon_reserved_keyword_obj_id");
            C2L6 c2l6 = c2r7.A03;
            if (c2l6 != null) {
                c2l6.toString();
            }
        }
        C35291fi c35291fi = (C35291fi) c5j9.A01.get();
        if (C5PX.A00 == null) {
            synchronized (C5PX.class) {
                if (C5PX.A00 == null) {
                    C5PX.A00 = new C5PX(c35291fi);
                }
            }
        }
        C5PX.A00.A02(c2r7);
        c5j9.A00.Bet("push_registration", C2R7.A01(c2r7));
    }

    public void A01(String str, String str2, String str3) {
        if (C5JI.A00(C0RG.A00).equals(str2)) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Locale locale = Locale.US;
        mapA0w.put("push_source", str.toLowerCase(locale));
        C2R7 c2r7A00 = C5PW.A00("push_reg_initial_status", str2.toLowerCase(locale), "registration_id", str3, mapA0w);
        C1BN.A0B();
        A00(c2r7A00, this);
    }

    public void A02(String str, String str2, String str3) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("service_type", str3);
        C2R7 c2r7A00 = C5PW.A00("push_unreg_server", str.toLowerCase(Locale.US), "registration_id", str2, mapA0w);
        C1BN.A0B();
        A00(c2r7A00, this);
    }
}
