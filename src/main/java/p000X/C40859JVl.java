package p000X;

/* renamed from: X.JVl */
/* loaded from: classes8.dex */
public final class C40859JVl {
    public final /* synthetic */ C40896JWz A00;

    public C40859JVl(C40896JWz c40896JWz) {
        this.A00 = c40896JWz;
    }

    public void A00(C40768JRn c40768JRn) {
        Integer num = c40768JRn.A02;
        int i = c40768JRn.A01;
        int i2 = c40768JRn.A00;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            C39194Iih c39194Iih = this.A00.A02;
            c39194Iih.A0W(i, i2);
            AbstractC36439HSu.A1A(c39194Iih);
            C39194Iih.A01(c39194Iih, (short) 2);
            return;
        }
        if (iIntValue == 1) {
            this.A00.A02.A0V(i, i2);
            return;
        }
        if (iIntValue == 4) {
            C39194Iih c39194Iih2 = this.A00.A02;
            AbstractC36439HSu.A1A(c39194Iih2);
            C39194Iih.A01(c39194Iih2, (short) 3);
        }
        this.A00.A02.A0U();
    }
}
