package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ask */
/* loaded from: classes6.dex */
public final class C22852Ask implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        RecyclerView recyclerView = (RecyclerView) obj;
        C22842Asa c22842Asa = (C22842Asa) obj2;
        recyclerView.A19(c22842Asa.A0D);
        recyclerView.A1D(null);
        C27051Co2 c27051Co2 = c22842Asa.A07;
        if (c27051Co2 != null && c27051Co2.A00 != null) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            abstractC882949k.getClass();
            abstractC882949k.A1W(c22842Asa.A07.A00);
            return null;
        }
        int i = c22842Asa.A03;
        if (i < 0) {
            return null;
        }
        recyclerView.A0w(i);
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
        return ((C22842Asa) obj).A0D != ((C22842Asa) obj2).A0D;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        RecyclerView recyclerView = (RecyclerView) obj;
        C27051Co2 c27051Co2 = ((C22842Asa) obj2).A07;
        if (c27051Co2 != null) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            abstractC882949k.getClass();
            c27051Co2.A00 = abstractC882949k.A1K();
        }
        recyclerView.A19(null);
    }
}
