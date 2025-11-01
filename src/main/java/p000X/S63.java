package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S63 extends AbstractC58722TbZ implements UCY, InterfaceC50573Oao {
    public Function1 A00;

    @Override // p000X.InterfaceC50573Oao
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDv() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public boolean BYF() {
        return false;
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
        return UCG.A00(ucg, new C43772Kku(2, this, tuxBju), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A02(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A03(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BlockGraphicsLayerModifier(block=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
