package p000X;

/* renamed from: X.JYy */
/* loaded from: classes8.dex */
public final class C40943JYy {
    public long A00;
    public final C273418w A02 = C273518x.A00(65687);
    public String A01 = "";

    public final void A00(String str) {
        AbstractC93744aC.A0O(this.A02).flowMarkPoint(this.A00, str);
        AbstractC93744aC.A0O(this.A02).flowEndSuccess(this.A00);
        this.A00 = 0L;
    }

    public final void A01(String str) {
        AbstractC93744aC.A0O(this.A02).flowEndFail(this.A00, "optin_flow_failed", str);
        this.A00 = 0L;
    }

    public final void A02(String str) {
        AbstractC93744aC.A0O(this.A02).flowMarkPoint(this.A00, str);
    }
}
