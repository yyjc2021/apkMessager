package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3sT */
/* loaded from: classes3.dex */
public final class C82653sT {
    public static void A00(AnonymousClass088 anonymousClass088, C0Ma c0Ma, String str, String str2) {
        c0Ma.A0C("event", str);
        c0Ma.A0C("other_recipient_id", str2);
        c0Ma.A08(anonymousClass088, "entry_point");
        c0Ma.Beo();
    }

    public static final void A01(C39E c39e, FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, str);
        C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
        if (c39e == null || !c56332fOA06.A00.isSampled()) {
            return;
        }
        A00(c39e, c56332fOA06, "new_friend_bump_start_chat_negative_cta_click", str);
    }

    public static final void A02(C39E c39e, FbUserSession fbUserSession, String str) {
        C24750yX.A0I(fbUserSession, str);
        C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
        if (c39e == null || !c56332fOA06.A00.isSampled()) {
            return;
        }
        A00(c39e, c56332fOA06, "new_friend_bump_start_chat_positive_cta_click", str);
    }

    public static final void A03(C39E c39e, String str) {
        C24750yX.A0G(c39e, 2);
        C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
        if (c56332fOA06.A00.isSampled()) {
            A00(c39e, c56332fOA06, "new_friend_bump_start_chat_dialog_impression", str);
        }
    }

    public static final void A04(FbUserSession fbUserSession, String str, String str2, String str3) {
        C24750yX.A0G(fbUserSession, 0);
        C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
        if (c56332fOA06.A00.isSampled()) {
            c56332fOA06.A0C("event", "new_friend_bump_used");
            c56332fOA06.A0C("thread_id", str);
            c56332fOA06.A0C("other_recipient_id", str3);
            c56332fOA06.A0C("first_message_id", str2);
            c56332fOA06.Beo();
        }
    }

    public static final void A05(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
        if (c56332fOA06.A00.isSampled()) {
            c56332fOA06.A0C("event", "new_friend_bump_notification_setting_updated");
            c56332fOA06.A0A("notification_setting_enabled", Boolean.valueOf(z));
            c56332fOA06.Beo();
        }
    }

    public static final void A06(String str, String str2, long j) {
        C56332fO c56332fOA06 = C56332fO.A06(AbstractC187008qz.A01());
        if (c56332fOA06.A00.isSampled()) {
            c56332fOA06.A0C("event", "new_friend_bump_remove");
            c56332fOA06.A0C("thread_id", str);
            c56332fOA06.A0B(C18M.A00(1414), Long.valueOf(j));
            c56332fOA06.A0C("other_recipient_id", str2);
            c56332fOA06.Beo();
        }
    }
}
