package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4N9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4N9 {
    public final C0M4 A01 = C271818c.A00(16518);
    public final C0M4 A00 = C271818c.A00(132399);

    @NeverInline
    public C4N9() {
    }

    public static void A00(C4N9 c4n9, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) c4n9.A01.get(), "msgr_notif_delivery");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event", "user_converted");
            c62112rgA0A.A7f(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, str);
            c62112rgA0A.A6X("recipient_id", str3 == null ? null : C18O.A0c(str3));
            c62112rgA0A.A7f("notif_type", str2);
            c62112rgA0A.A7f("notif_id", str4);
            c62112rgA0A.A5N("is_logged_in", bool);
            c62112rgA0A.A6X("sender_id", str6 == null ? null : C18O.A0c(str6));
            c62112rgA0A.A6X("thread_id", str7 != null ? C18O.A0c(str7) : null);
            c62112rgA0A.A7f("message_id", str5);
            c62112rgA0A.A7f("extra", str8);
            c62112rgA0A.Beo();
        }
    }

    public void A01(FbUserSession fbUserSession) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        String str = fbUserSessionImpl.A00;
        C0M4 c0m4 = this.A00;
        if (((C4UJ) c0m4.get()).A03 == null || fbUserSessionImpl.A04) {
            return;
        }
        String str2 = ((C4UJ) c0m4.get()).A03;
        if (str.equals(String.valueOf(str2 == null ? 0L : Long.parseLong(str2)))) {
            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A01.get(), "msgr_notif_delivery");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("event", "user_converted");
                String str3 = ((C4UJ) c0m4.get()).A00;
                if (str3 == null) {
                    str3 = "";
                }
                c62112rgA0A.A7f(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, str3);
                String str4 = ((C4UJ) c0m4.get()).A03;
                c62112rgA0A.A6X("recipient_id", Long.valueOf(str4 == null ? 0L : Long.parseLong(str4)));
                c62112rgA0A.A7f("notif_type", ((C4UJ) c0m4.get()).A02);
                c62112rgA0A.A7f("notif_id", ((C4UJ) c0m4.get()).A01);
                c62112rgA0A.A0D("is_logged_in");
                String str5 = ((C4UJ) c0m4.get()).A05;
                c62112rgA0A.A6X("thread_id", str5 == null ? null : C18O.A0c(str5));
                String str6 = ((C4UJ) c0m4.get()).A04;
                c62112rgA0A.A6X("sender_id", str6 == null ? null : C18O.A0c(str6));
                c62112rgA0A.Beo();
            }
            C4UJ c4uj = (C4UJ) c0m4.get();
            c4uj.A03 = null;
            c4uj.A05 = null;
            c4uj.A00 = null;
            c4uj.A02 = null;
            c4uj.A01 = null;
            c4uj.A04 = null;
        }
    }
}
