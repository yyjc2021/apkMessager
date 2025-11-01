package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* loaded from: classes6.dex */
public final class CFU extends AbstractC1521779z {
    public final /* synthetic */ IQP A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C2JG A02;
    public final /* synthetic */ PlayerOrigin A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CFU(IQP iqp, C273418w c273418w, C2JG c2jg, PlayerOrigin playerOrigin) {
        super(false);
        this.A00 = iqp;
        this.A03 = playerOrigin;
        this.A02 = c2jg;
        this.A01 = c273418w;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C6IN.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        C6IN c6in = (C6IN) interfaceC21871Abq;
        C24750yX.A0G(c6in, 0);
        if (c6in.A01 == C6IX.A07) {
            IQP.A05(this.A00, this.A03, (C131276Fw) C273418w.A0D(this.A01), new C6IF(EnumC105054wK.A09));
            this.A02.A01();
        }
    }
}
