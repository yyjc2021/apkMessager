package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class DS9 implements S2B {
    public final /* synthetic */ BRZ A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ InterfaceC881248q A02;
    public final /* synthetic */ C24536BhN A03;
    public final /* synthetic */ C4D0 A04;

    public DS9(BRZ brz, C41681s6 c41681s6, InterfaceC881248q interfaceC881248q, C24536BhN c24536BhN, C4D0 c4d0) {
        this.A03 = c24536BhN;
        this.A02 = interfaceC881248q;
        this.A01 = c41681s6;
        this.A00 = brz;
        this.A04 = c4d0;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        C24536BhN c24536BhN = this.A03;
        InterfaceC881248q interfaceC881248q = this.A02;
        C41681s6 c41681s6 = this.A01;
        BRZ brz = this.A00;
        C4D0 c4d0 = this.A04;
        C23061AwO c23061AwOA04 = ((C93784aG) AbstractC93744aC.A0a(68401)).A04(C41681s6.A00(c41681s6));
        c23061AwOA04.A0J(AbstractC480029j.A09(interfaceC881248q, brz.A01, 2132027531));
        c23061AwOA04.A0G(new DBX(8, c4d0, brz, c24536BhN), AbstractC480029j.A08(interfaceC881248q, 2132027530));
        c23061AwOA04.A0E(null, AbstractC480029j.A08(interfaceC881248q, 2132027529));
        c23061AwOA04.A03();
    }
}
