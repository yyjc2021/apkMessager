package p000X;

import android.view.View;

/* loaded from: classes5.dex */
public final class A9X implements InterfaceC22159Agn {
    public final /* synthetic */ C8D2 A00;

    public A9X(C8D2 c8d2) {
        this.A00 = c8d2;
    }

    @Override // p000X.InterfaceC22159Agn
    public float AjX() {
        TGW tgw = this.A00.A0D;
        AnonymousClass066.A00(tgw);
        View view = (View) tgw.A00.get();
        if (view != null) {
            return C18O.A08(view.getContext()).density;
        }
        return 0.0f;
    }

    @Override // p000X.InterfaceC22159Agn
    public int getHeight() {
        TGW tgw = this.A00.A0D;
        AnonymousClass066.A00(tgw);
        View view = (View) tgw.A00.get();
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    @Override // p000X.InterfaceC22159Agn
    public int getWidth() {
        TGW tgw = this.A00.A0D;
        AnonymousClass066.A00(tgw);
        View view = (View) tgw.A00.get();
        if (view != null) {
            return view.getWidth();
        }
        return 0;
    }
}
