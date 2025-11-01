package p000X;

/* loaded from: classes6.dex */
public final class D4Q {
    public Long A00;
    public final C273418w A01 = AbstractC22354AkF.A0B();

    public static final void A00(D4Q d4q, String str) {
        Long l = d4q.A00;
        if (l != null) {
            AbstractC93744aC.A0O(d4q.A01).flowMarkPoint(l.longValue(), str, null);
        }
    }

    public final void A01(String str) {
        Long l = this.A00;
        if (l != null) {
            long jLongValue = l.longValue();
            AbstractC93744aC.A0O(this.A01).flowMarkPoint(jLongValue, "FETCH_OTID_ERROR", "");
            AbstractC93744aC.A0O(this.A01).flowAnnotate(jLongValue, "FAILURE_REASON", str);
        }
    }
}
