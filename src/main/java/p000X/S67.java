package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S67 extends AbstractC58722TbZ implements UCY, InterfaceC60171UCb {
    public RunnableC37414Hq7 A00;
    public Function1 A01;

    @Override // p000X.InterfaceC60171UCb
    public Object BKz() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // p000X.UCY
    public /* synthetic */ int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A00(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A01(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        TUX tuxBju = uci.Bju(j);
        int i = tuxBju.A01;
        int i2 = tuxBju.A00;
        return ucg.BdZ(C05A.A0E(), this.A01, U3P.A00(tuxBju, 22), i, i2);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A02(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A03(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }
}
