package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class D4P {
    public FbUserSession A00;
    public String A01;

    public static final void A00(D4P d4p, String str, String str2, int i, int i2, long j, long j2, long j3) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "msgr_cm_cv_update");
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, d4p.A01);
            c62112rgA0A.A0I("product");
            C62112rg.A07(c62112rgA0A, "step", i);
            c62112rgA0A.A0I("entry_point");
            c62112rgA0A.A0H("actor_target_relation");
            c62112rgA0A.A6X("community_id", Long.valueOf(j));
            c62112rgA0A.A6X("group_id", Long.valueOf(j2));
            c62112rgA0A.A6X("target_profile_id", Long.valueOf(j3));
            if (str == null) {
                str = "";
            }
            c62112rgA0A.A7f("current_value", str);
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("update_value", str2);
            C62112rg.A07(c62112rgA0A, "sector", i2);
            c62112rgA0A.A7f("task_id", "");
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(D4P d4p, String str, String str2, String str3, int i, long j, long j2, long j3, boolean z) {
        A00(d4p, null, str2, i, 1, j, j2, j3);
        A00(d4p, null, str, i, 2, j, j2, j3);
        A00(d4p, null, str3, i, 3, j, j2, j3);
        A00(d4p, null, String.valueOf(z ? 1 : 0), i, 4, j, j2, j3);
    }

    @NeverInline
    public final void A02(String str, long j, long j2, long j3, boolean z) {
        A00(this, str, null, 10, AbstractC165627oS.A00(z ? 1 : 0), j, j2, j3);
    }
}
