package p000X;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Auh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22970Auh implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        RecyclerView recyclerView = (RecyclerView) obj;
        C24750yX.A0G(recyclerView, 1);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if ((abstractC882949k instanceof GridLayoutManager) && (obj3 instanceof C22979Auq)) {
            ((GridLayoutManager) abstractC882949k).A03 = new C36975HgP(AbstractC12100Xa.A0m(((C22979Auq) obj3).A00), 1);
        }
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
        if (obj3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C22979Auq c22979Auq = (C22979Auq) obj3;
        if (obj4 != null) {
            return !C24750yX.areEqual(c22979Auq.A00, ((C22979Auq) obj4).A00);
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
    }
}
