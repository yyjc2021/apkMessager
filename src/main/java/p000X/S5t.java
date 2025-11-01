package p000X;

import androidx.compose.p002ui.unit.Constraints;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class S5t extends AbstractC58722TbZ implements UCY {
    public EnumC56735STs A00;
    public AnchoredDraggableState A01;
    public Function2 A02;
    public boolean A03;

    @Override // p000X.UCY
    public /* synthetic */ int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A00(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    @Override // p000X.UCY
    public /* synthetic */ int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return TSV.A01(interfaceC60139UAf, interfaceC60176UCg, this, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    @Override // p000X.UCY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        boolean z;
        boolean zA0Q = C24750yX.A0Q(0, ucg, uci);
        TUX tuxBju = uci.Bju(j);
        if (!ucg.BZ2() || !this.A03) {
            C03R c03r = (C03R) this.A02.invoke(new TGM(AbstractC56224RyX.A0K(tuxBju.A01, tuxBju.A00)), new Constraints(j));
            AnchoredDraggableState anchoredDraggableState = this.A01;
            Object obj = c03r.first;
            Object obj2 = c03r.second;
            C24750yX.A0G(obj, 0);
            if (!C24750yX.areEqual(anchoredDraggableState.A03.getValue(), obj)) {
                anchoredDraggableState.A03.D60(obj);
                C40753JQy c40753JQy = anchoredDraggableState.A0A;
                HUP hup = new HUP(15, obj2, anchoredDraggableState);
                C48M c48m = c40753JQy.A01;
                if (c48m.DG7()) {
                    try {
                        hup.invoke();
                    } finally {
                        c48m.DGa(null);
                    }
                } else {
                    anchoredDraggableState.A05.D60(obj2);
                }
            }
        }
        if (!ucg.BZ2()) {
            z = this.A03;
        }
        this.A03 = z;
        return UCG.A00(ucg, new C36486HVd(zA0Q ? 1 : 0, ucg, tuxBju, this), tuxBju.A01, tuxBju.A00);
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
