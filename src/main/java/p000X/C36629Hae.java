package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.Hae */
/* loaded from: classes8.dex */
public final class C36629Hae implements InterfaceC89214Ea {
    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        HZy hZy = (HZy) obj2;
        C24750yX.A0G(view, 1);
        C24750yX.A0G(hZy, 2);
        View.OnClickListener onClickListener = hZy.A04;
        if (onClickListener != null) {
            view.setOnClickListener(onClickListener);
        }
        view.setOnFocusChangeListener(null);
        view.setFocusable(hZy.A07);
        view.setFocusableInTouchMode(false);
        view.setEnabled(hZy.A06);
        if (hZy.A00 == -1) {
            return null;
        }
        view.setClickable(false);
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
        return true;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        View view = (View) obj;
        C24750yX.A0G(view, 1);
        view.setOnClickListener(null);
        view.setClickable(false);
        view.setOnFocusChangeListener(null);
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
    }
}
