package p000X;

/* loaded from: classes6.dex */
public final class DPR implements EAX {
    public final /* synthetic */ C24516Bh3 A00;
    public final /* synthetic */ BVt A01;

    public DPR(C24516Bh3 c24516Bh3, BVt bVt) {
        this.A00 = c24516Bh3;
        this.A01 = bVt;
    }

    @Override // p000X.EAX
    public void Bxu(String str) {
        C26173CVz c26173CVz = this.A00.A01;
        c26173CVz.A06.A00(EnumC131656Hr.A0v, c26173CVz.A02, str);
    }

    @Override // p000X.EAX
    public void CMM() {
        C26173CVz c26173CVz = this.A00.A01;
        BVt bVt = this.A01;
        c26173CVz.A08.A05(bVt, C0RG.A0C);
        C477828k.A00(c26173CVz.A00, (C477828k) C273418w.A0D(c26173CVz.A04), bVt.A03, "PYMK_MESSENGER_PEOPLE_TAB", null, null);
    }

    @Override // p000X.EAX
    public void CMo(String str) {
        C26173CVz c26173CVz = this.A00.A01;
        c26173CVz.A06.A00(EnumC131656Hr.A0v, c26173CVz.A02, str);
    }

    @Override // p000X.EAX
    public void CST() {
        C26173CVz c26173CVz = this.A00.A01;
        BVt bVt = this.A01;
        c26173CVz.A08.A05(bVt, C0RG.A0N);
        C477828k.A01(c26173CVz.A00, (C477828k) C273418w.A0D(c26173CVz.A04), bVt.A03, "PYMK_MESSENGER_PEOPLE_TAB", null);
    }
}
