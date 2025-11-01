package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7Zp */
/* loaded from: classes4.dex */
public final class C157337Zp {
    public static final void A00(FbUserSession fbUserSession, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "messenger_android_unsend_notificaiton_retraction");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("message_id", str2);
            c62112rgA0A.A7f("tfbid", str);
            c62112rgA0A.A7f("retraction_result", "notification_retraction_succeed");
            c62112rgA0A.Beo();
        }
    }
}
