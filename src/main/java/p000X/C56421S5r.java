package p000X;

import androidx.compose.p002ui.unit.Constraints;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.S5r, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56421S5r extends AbstractC58722TbZ implements UCY {
    public Integer A00;
    public Function2 A01;

    @Override // p000X.UCY
    public /* synthetic */ int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A00(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A01(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, final UCG ucg, long j) {
        Integer num = this.A00;
        int iA03 = num != C0RG.A00 ? 0 : Constraints.A03(j);
        int iA02 = num == C0RG.A01 ? Constraints.A02(j) : 0;
        int iA01 = Constraints.A01(j);
        int iA00 = Constraints.A00(j);
        final TUX tuxBju = uci.Bju(TVn.A05(iA03, iA01, iA02, iA00));
        final int iA022 = AbstractC066207a.A02(tuxBju.A01, Constraints.A03(j), iA01);
        final int iA023 = AbstractC066207a.A02(tuxBju.A00, Constraints.A02(j), iA00);
        return UCG.A00(ucg, new Function1() { // from class: X.Tym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C56421S5r c56421S5r = this.A02;
                int i = iA022;
                TUX tux = tuxBju;
                ((AbstractC58758TcA) obj).A07(tux, 0.0f, ((C58542TMw) c56421S5r.A01.invoke(new TGM(AbstractC56224RyX.A0J(i - tux.A01, iA023 - tux.A00)), ucg.Avp())).A00);
                return C0Es.A00;
            }
        }, iA022, iA023);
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
