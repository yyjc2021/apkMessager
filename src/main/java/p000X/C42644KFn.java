package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KFn */
/* loaded from: classes8.dex */
public final class C42644KFn implements InterfaceC89214Ea {
    public boolean A00;
    public final Function0 A01;

    @NeverInline
    public C42644KFn(Function0 function0) {
        C24750yX.A0G(function0, 1);
        this.A01 = function0;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        C24750yX.A0G(view, 1);
        if (this.A00) {
            return null;
        }
        ViewTreeObserverOnDrawListenerC42260K0r viewTreeObserverOnDrawListenerC42260K0r = new ViewTreeObserverOnDrawListenerC42260K0r(view, this, this.A01);
        view.getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC42260K0r);
        return viewTreeObserverOnDrawListenerC42260K0r;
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
        return false;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        View view = (View) obj;
        ViewTreeObserver.OnDrawListener onDrawListener = (ViewTreeObserver.OnDrawListener) obj4;
        C24750yX.A0G(view, 1);
        if (onDrawListener == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }
}
