package p000X;

/* renamed from: X.5vU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125505vU implements InterfaceC89614Fy {
    public final float A00;
    public final Integer A01;

    public C125505vU(Integer num, float f) {
        this.A01 = num;
        this.A00 = f;
    }

    @Override // p000X.InterfaceC89614Fy
    public float CsE(C123385rQ c123385rQ, InterfaceC163547kd interfaceC163547kd) {
        float fAhz;
        float fAhz2 = interfaceC163547kd.Ahz(c123385rQ);
        int iIntValue = this.A01.intValue();
        if (iIntValue != 1) {
            fAhz = (this.A00 / 100.0f) * interfaceC163547kd.Ahz(new C123385rQ(c123385rQ.A00, iIntValue != 2 ? C2IU.A01 : C2IU.A06));
        } else {
            fAhz = this.A00;
        }
        return fAhz + fAhz2;
    }
}
