package p000X;

import androidx.compose.p002ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tb7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58695Tb7 implements InterfaceC60140UAg {
    public Function0 A00;
    public Function0 A01;

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int Bix(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A00(interfaceC60176UCg, this, list, i);
    }

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int Bj0(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A01(interfaceC60176UCg, this, list, i);
    }

    @Override // p000X.InterfaceC60140UAg
    public InterfaceC60141UAh Bjs(UCG ucg, List list, long j) {
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (!(((InterfaceC60139UAf) obj).B4Q() instanceof C58712TbP)) {
                arrayListA0r.add(obj);
            }
        }
        List list2 = (List) this.A00.invoke();
        ArrayList arrayListA0r2 = null;
        if (list2 != null) {
            arrayListA0r2 = C18O.A0r(list2);
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                TNO tno = (TNO) list2.get(i2);
                if (tno != null) {
                    UCI uci = (UCI) arrayListA0r.get(i2);
                    float f = tno.A02;
                    float f2 = tno.A01;
                    int iFloor = (int) Math.floor(f - f2);
                    float f3 = tno.A00;
                    float f4 = tno.A03;
                    TUX tuxBju = uci.Bju(TVn.A05(0, iFloor, 0, (int) Math.floor(f3 - f4)));
                    long jA0J = AbstractC56224RyX.A0J(Math.round(f2), Math.round(f4));
                    C58542TMw c58542TMw = new C58542TMw();
                    c58542TMw.A00 = jA0J;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22356AkH.A1V(tuxBju, c58542TMw, arrayListA0r2);
                }
            }
        }
        ArrayList arrayListA0r3 = C18O.A0r(list);
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Object obj2 = list.get(i3);
            if (((InterfaceC60139UAf) obj2).B4Q() instanceof C58712TbP) {
                arrayListA0r3.add(obj2);
            }
        }
        return UCG.A00(ucg, new C59830TyM(arrayListA0r2, TSQ.A00(arrayListA0r3, this.A01), 14), Constraints.A01(j), Constraints.A00(j));
    }

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int BkI(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A02(interfaceC60176UCg, this, list, i);
    }

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int BkL(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A03(interfaceC60176UCg, this, list, i);
    }
}
