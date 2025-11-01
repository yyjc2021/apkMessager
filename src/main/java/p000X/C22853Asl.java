package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Asl */
/* loaded from: classes6.dex */
public final class C22853Asl implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        RecyclerView recyclerView = (RecyclerView) obj;
        List list = ((C22842Asa) obj2).A08;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            recyclerView.A1E((C4CK) it.next());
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
        return !AbstractC57752iI.A00(((C22842Asa) obj).A08, ((C22842Asa) obj2).A08);
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        RecyclerView recyclerView = (RecyclerView) obj;
        List list = ((C22842Asa) obj2).A08;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                recyclerView.A1F((C4CK) it.next());
            }
        }
    }
}
