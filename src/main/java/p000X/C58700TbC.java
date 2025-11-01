package p000X;

import androidx.compose.p002ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.TbC, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58700TbC implements InterfaceC60140UAg {
    public static final C58700TbC A00 = new C58700TbC();

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int Bix(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A00(interfaceC60176UCg, this, list, i);
    }

    @Override // p000X.InterfaceC60140UAg
    public /* synthetic */ int Bj0(InterfaceC60176UCg interfaceC60176UCg, List list, int i) {
        return TSU.A01(interfaceC60176UCg, this, list, i);
    }

    @Override // p000X.InterfaceC60140UAg
    public final InterfaceC60141UAh Bjs(UCG ucg, List list, long j) {
        ArrayList arrayListA0r = C18O.A0r(list);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayListA0r.add(((UCI) list.get(i)).Bju(j));
        }
        return UCG.A00(ucg, C59831TyN.A00(arrayListA0r, 22), Constraints.A01(j), Constraints.A00(j));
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
