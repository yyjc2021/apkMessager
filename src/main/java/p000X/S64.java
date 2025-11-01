package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S64 extends AbstractC58722TbZ implements UCY, InterfaceC50573Oao {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public InterfaceC60085U7f A08;
    public Function1 A09;
    public boolean A0A;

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
        return UCG.A00(ucg, new C43772Kku(3, this, tuxBju), tuxBju.A01, tuxBju.A00);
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
        sbA0k.append("SimpleGraphicsLayerModifier(scaleX=");
        sbA0k.append(this.A02);
        sbA0k.append(", scaleY=");
        sbA0k.append(this.A03);
        sbA0k.append(", alpha = ");
        AbstractC56226RyZ.A1C(sbA0k, this.A00);
        sbA0k.append(this.A01);
        sbA0k.append(", transformOrigin=");
        long j = this.A07;
        long j2 = TGS.A01;
        sbA0k.append((Object) AbstractC10760Rg.A0S("TransformOrigin(packedValue=", ')', j));
        sbA0k.append(", shape=");
        sbA0k.append(this.A08);
        sbA0k.append(", clip=");
        sbA0k.append(this.A0A);
        AbstractC36440HSv.A1R(sbA0k, ", renderEffect=");
        sbA0k.append(AbstractC36434HSp.A00(60));
        AbstractC56225RyY.A18(this.A05, sbA0k);
        sbA0k.append(", spotShadowColor=");
        AbstractC56225RyY.A18(this.A06, sbA0k);
        sbA0k.append(", compositingStrategy=");
        sbA0k.append((Object) AbstractC10760Rg.A0R("CompositingStrategy(value=", ')', 0));
        sbA0k.append(", blendMode=");
        sbA0k.append((Object) AbstractC57393SmX.A00(this.A04));
        AbstractC36440HSv.A1R(sbA0k, ", colorFilter=");
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
