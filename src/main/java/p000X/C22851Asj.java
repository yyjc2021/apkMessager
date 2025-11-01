package p000X;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bloks.stdlib.components.bkcomponentscollection.BloksStaggeredGridLayoutManager;
import com.bloks.stdlib.components.bkcomponentscollection.StickyHeadersLinearLayoutManager;

/* renamed from: X.Asj */
/* loaded from: classes6.dex */
public final class C22851Asj implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        AbstractC882949k gridLayoutManager;
        RecyclerView recyclerView = (RecyclerView) obj;
        AbstractC22866Asy abstractC22866Asy = ((C22842Asa) obj2).A0C;
        if (abstractC22866Asy instanceof C22868At0) {
            C22868At0 c22868At0 = (C22868At0) abstractC22866Asy;
            C24750yX.A0G(context, 0);
            boolean z = c22868At0.A00;
            int i = ((AbstractC22866Asy) c22868At0).A00;
            LinearLayoutManager stickyHeadersLinearLayoutManager = z ? new StickyHeadersLinearLayoutManager(context, i) : new LinearLayoutManager(context, i, false);
            stickyHeadersLinearLayoutManager.A23(c22868At0.A01);
            gridLayoutManager = stickyHeadersLinearLayoutManager;
        } else if (abstractC22866Asy instanceof C22982Aut) {
            C22982Aut c22982Aut = (C22982Aut) abstractC22866Asy;
            C24750yX.A0G(context, 0);
            gridLayoutManager = new GridLayoutManager(context, false, c22982Aut.A00, ((AbstractC22866Asy) c22982Aut).A00);
        } else {
            CEL cel = (CEL) abstractC22866Asy;
            BloksStaggeredGridLayoutManager bloksStaggeredGridLayoutManager = new BloksStaggeredGridLayoutManager(cel.A00, ((AbstractC22866Asy) cel).A00);
            bloksStaggeredGridLayoutManager.A00 = true;
            gridLayoutManager = bloksStaggeredGridLayoutManager;
        }
        recyclerView.A1G(gridLayoutManager);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x002a  */
    @Override // p000X.C4H0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        int i;
        int i2;
        AbstractC22866Asy abstractC22866Asy = ((C22842Asa) obj).A0C;
        AbstractC22866Asy abstractC22866Asy2 = ((C22842Asa) obj2).A0C;
        if (abstractC22866Asy instanceof C22868At0) {
            C22868At0 c22868At0 = (C22868At0) abstractC22866Asy;
            z = false;
            C24750yX.A0G(abstractC22866Asy2, 0);
            if (abstractC22866Asy2 instanceof C22868At0) {
                C22868At0 c22868At02 = (C22868At0) abstractC22866Asy2;
                if (((AbstractC22866Asy) c22868At0).A00 == ((AbstractC22866Asy) c22868At02).A00 && c22868At0.A01 == c22868At02.A01) {
                    boolean z2 = c22868At0.A00;
                    i2 = c22868At02.A00;
                    i = z2;
                    if (i == i2) {
                        z = true;
                    }
                }
            }
        } else if (abstractC22866Asy instanceof CEL) {
            CEL cel = (CEL) abstractC22866Asy;
            z = false;
            C24750yX.A0G(abstractC22866Asy2, 0);
            if (abstractC22866Asy2 instanceof CEL) {
                CEL cel2 = (CEL) abstractC22866Asy2;
                if (((AbstractC22866Asy) cel).A00 == ((AbstractC22866Asy) cel2).A00) {
                    int i3 = cel.A00;
                    i2 = cel2.A00;
                    i = i3;
                    if (i == i2) {
                    }
                }
            }
        } else {
            C22982Aut c22982Aut = (C22982Aut) abstractC22866Asy;
            z = false;
            C24750yX.A0G(abstractC22866Asy2, 0);
            if (abstractC22866Asy2 instanceof C22982Aut) {
                C22982Aut c22982Aut2 = (C22982Aut) abstractC22866Asy2;
                if (((AbstractC22866Asy) c22982Aut).A00 == ((AbstractC22866Asy) c22982Aut2).A00) {
                    int i4 = c22982Aut.A00;
                    i2 = c22982Aut2.A00;
                    i = i4;
                    if (i == i2) {
                    }
                }
            }
        }
        return !z;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        ((RecyclerView) obj).A1G(null);
    }
}
