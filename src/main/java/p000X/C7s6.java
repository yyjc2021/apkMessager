package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7s6 */
/* loaded from: classes5.dex */
public final class C7s6 {
    public final C273418w A00 = C273518x.A00(16518);

    @NeverInline
    public static final EnumC167427sU A00(int i) {
        return i != 1 ? i != 15 ? EnumC167427sU.A03 : EnumC167427sU.A01 : EnumC167427sU.A02;
    }

    public static void A01(C0Ma c0Ma, Object obj, int i) {
        c0Ma.A0C("thread_id", String.valueOf(obj));
        c0Ma.A08(A00(i), "thread_type");
        c0Ma.Beo();
    }

    public final void A02(C9ZS c9zs, C186298pl c186298pl, String str, String str2, String str3, String str4, int i) {
        C24750yX.A0G(str4, 5);
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(this.A00), C18M.A00(2093)), 205);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("client_session_id", str);
            c56332fO.A08(c9zs, "intervention_engagement_type");
            c56332fO.A0C("intervention_engagement_action_type", str4);
            c56332fO.A0B("other_user_id", Long.valueOf(c186298pl.A00));
            c56332fO.A0C("safety_intervention_type", str3);
            c56332fO.A0C("server_evaluation_id", str2);
            A01(c56332fO, c186298pl.A01, i);
        }
    }

    public final void A03(C186298pl c186298pl, String str, String str2, String str3, int i) {
        C24750yX.A0I(str, str2);
        C24750yX.A0G(c186298pl, 3);
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(this.A00), C18M.A00(2094)), 206);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("extra_field", str);
            c56332fO.A0C("client_session_id", str2);
            c56332fO.A0B("other_user_id", Long.valueOf(c186298pl.A00));
            c56332fO.A0C("server_evaluation_id", str3);
            A01(c56332fO, c186298pl.A01, i);
        }
    }
}
