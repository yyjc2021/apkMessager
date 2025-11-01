package p000X;

/* renamed from: X.Gkj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35109Gkj implements InterfaceC36288HMo {
    public final InterfaceC36288HMo A00;
    public final C136426aV A01;
    public final /* synthetic */ C149806yJ A02;

    public C35109Gkj(InterfaceC36288HMo interfaceC36288HMo, C136426aV c136426aV, C149806yJ c149806yJ) {
        this.A02 = c149806yJ;
        this.A01 = c136426aV;
        this.A00 = interfaceC36288HMo;
    }

    @Override // p000X.InterfaceC36288HMo
    public void onSuccess() {
        C0X0 c0x0 = this.A02.A00;
        if (!c0x0.A0B) {
            C0A7 c0a7A0F = ECF.A0F(c0x0);
            c0a7A0F.A0L(this.A01);
            c0a7A0F.A07();
        }
        InterfaceC36288HMo interfaceC36288HMo = this.A00;
        if (interfaceC36288HMo != null) {
            interfaceC36288HMo.onSuccess();
        }
    }
}
