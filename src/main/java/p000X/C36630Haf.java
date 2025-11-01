package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.Haf */
/* loaded from: classes8.dex */
public final class C36630Haf implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        HZy hZy = (HZy) obj2;
        C24750yX.A0G(view, 1);
        C24750yX.A0G(hZy, 2);
        view.setForeground(hZy.A03);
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
        HZy hZy = (HZy) obj;
        HZy hZy2 = (HZy) obj2;
        C24750yX.A0G(hZy, 0);
        C24750yX.A0G(hZy2, 1);
        Drawable drawable = hZy.A03;
        Drawable drawable2 = hZy2.A03;
        if (drawable == null) {
            if (drawable2 != null) {
                return true;
            }
        } else if (drawable2 != null && !drawable.equals(drawable2)) {
            return true;
        }
        return false;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        View view = (View) obj;
        C24750yX.A0G(view, 1);
        view.setForeground(null);
    }
}
