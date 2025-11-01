package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.A0u */
/* loaded from: classes5.dex */
public final class C21064A0u {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    @NeverInline
    public static final void A00(FbUserSession fbUserSession, C21064A0u c21064A0u, String str, String str2) {
        A01(fbUserSession, c21064A0u, str, str2, null, null);
    }

    public static final void A01(FbUserSession fbUserSession, C21064A0u c21064A0u, String str, String str2, String str3, String str4) {
        if (C18N.A1X(C273418w.A09(c21064A0u.A01), 36313901246848948L)) {
            str3 = null;
            str4 = null;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "rtc_avatar_call_action");
        if (c62112rgA0A.isSampled()) {
            C49W c49w = (C49W) AbstractC93754aD.A0m(c21064A0u.A00, fbUserSession, 65713);
            c62112rgA0A.A7f("action_source", str2);
            c62112rgA0A.A7f("action_name", str);
            c62112rgA0A.A6X("steady_time", Long.valueOf(C273418w.A01(c21064A0u.A03)));
            c62112rgA0A.A7f("local_call_id", ((C40531pn) c49w).A0j);
            c62112rgA0A.A7f("effect_instance_id", str4);
            c62112rgA0A.A7f("effect_id", str3);
            c62112rgA0A.A7f("stacked_effect_id", null);
            c62112rgA0A.A7f("server_info_data", AbstractC165637oT.A0m(((C8QM) C273418w.A0D(c21064A0u.A02)).A00).A0F);
            c62112rgA0A.Beo();
        }
    }
}
