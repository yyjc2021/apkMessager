package p000X;

/* renamed from: X.8Md */
/* loaded from: classes5.dex */
public final class C176528Md {
    public final C56662gH A01 = (C56662gH) C272118f.A01(16824);
    public final C8Me A00 = (C8Me) C272118f.A01(66433);
    public final C0M4 A02 = new C271818c(131140);
    public final C0M4 A03 = new C271818c(131142);

    public void A00(C84783ws c84783ws) {
        C56662gH c56662gH = this.A01;
        c84783ws.A05(Integer.toString(c56662gH.A01()), "small_img_size");
        c84783ws.A05(Integer.toString(c56662gH.A00()), "big_img_size");
        c84783ws.A05(Integer.toString(c56662gH.A02(320)), "huge_img_size");
    }

    public void A01(C84783ws c84783ws) {
        c84783ws.A05(Boolean.valueOf(C02P.A0Q.equals(((C02S) this.A02.get()).A02)), AbstractC93724aA.A00(1239));
    }

    public void A02(C84783ws c84783ws) {
        c84783ws.A05(this.A03.get(), "is_work_build");
    }
}
