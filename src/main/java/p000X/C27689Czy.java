package p000X;

/* renamed from: X.Czy */
/* loaded from: classes6.dex */
public final class C27689Czy {
    public static void A00(String str, String str2, boolean z) {
        if (str == null || str2 == null) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "customer_feedback_end");
        if (c62112rgA0A.isSampled()) {
            AbstractC22363AkO.A1C(new C23244Azc(), c62112rgA0A, str);
            C23243Azb c23243Azb = new C23243Azb();
            c23243Azb.A07("form_id", str2);
            AbstractC165607oQ.A1I(c23243Azb, "end_mode", z ? 70 : 34);
            c62112rgA0A.A7h(c23243Azb, "feedback");
            c62112rgA0A.Beo();
        }
    }
}
