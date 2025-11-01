package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: X.Asf */
/* loaded from: classes6.dex */
public final class C22847Asf implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        AbstractC882949k abstractC882949k;
        C22842Asa c22842Asa = (C22842Asa) obj2;
        if (obj3 == null) {
            throw AnonymousClass001.A0P("List data was not computed during layout");
        }
        AbstractC36820Hdo abstractC36820Hdo = c22842Asa.A0D;
        C22865Asx c22865Asx = (C22865Asx) obj3;
        int i = abstractC36820Hdo.A00;
        int i2 = c22865Asx.A00;
        boolean z = true;
        boolean z2 = false;
        boolean zA1U = AbstractC93754aD.A1U(i, i2);
        int i3 = abstractC36820Hdo.A01;
        int i4 = c22865Asx.A01;
        boolean zA1U2 = AbstractC93754aD.A1U(i3, i4);
        RecyclerView recyclerView = abstractC36820Hdo.A02;
        if (recyclerView != null && (abstractC882949k = recyclerView.A0K) != null) {
            if ((!abstractC882949k.A1n() || !zA1U) && (!abstractC882949k.A1o() || !zA1U2)) {
                z = false;
            }
            z2 = z;
        }
        abstractC36820Hdo.A01 = i4;
        abstractC36820Hdo.A00 = i2;
        List list = abstractC36820Hdo.A03;
        abstractC36820Hdo.A03 = c22865Asx.A02;
        if (z2) {
            abstractC36820Hdo.A07();
            return null;
        }
        AbstractC40851qU.A01("diffingItems");
        C2QH c2qhA00 = C2QF.A00(new C36940Hfq(abstractC36820Hdo, list), true);
        AbstractC40851qU.A00();
        c2qhA00.A02(abstractC36820Hdo);
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        if (obj3 == null || obj4 == null) {
            return false;
        }
        C22865Asx c22865Asx = (C22865Asx) obj3;
        C22865Asx c22865Asx2 = (C22865Asx) obj4;
        return (c22865Asx.A01 == c22865Asx2.A01 && c22865Asx.A00 == c22865Asx2.A00 && c22865Asx.A02.equals(c22865Asx2.A02)) ? false : true;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
    }
}
