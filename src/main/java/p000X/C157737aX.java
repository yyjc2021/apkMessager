package p000X;

/* renamed from: X.7aX */
/* loaded from: classes4.dex */
public final class C157737aX {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(C157737aX c157737aX, String str, String str2, String str3, String str4, long j, long j2) {
        if ("UNSET_OR_UNRECOGNIZED_ENUM_VALUE".equals(str)) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c157737aX.A00), "business_suggested_reply_action");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(EnumC40038IzE.valueOf(str), AbstractC22351AkC.A00(87));
            AbstractC93744aC.A1A(c62112rgA0A, j);
            c62112rgA0A.A6X("consumer_id", Long.valueOf(j2));
            c62112rgA0A.A7f("event_subtype", str2);
            c62112rgA0A.A7f("trigger_id", str3);
            c62112rgA0A.A7f("model_id", str4);
            c62112rgA0A.Beo();
        }
    }
}
