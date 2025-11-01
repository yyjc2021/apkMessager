package p000X;

import android.view.View;

/* loaded from: classes5.dex */
public final class A9Y implements InterfaceC22159Agn {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C8Cs A01;

    public A9Y(View view, C8Cs c8Cs) {
        this.A01 = c8Cs;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC22159Agn
    public float AjX() {
        View view = this.A00;
        AnonymousClass066.A00(view);
        return C18O.A08(view.getContext()).density;
    }

    @Override // p000X.InterfaceC22159Agn
    public int getHeight() {
        View view = this.A00;
        AnonymousClass066.A00(view);
        return view.getHeight();
    }

    @Override // p000X.InterfaceC22159Agn
    public int getWidth() {
        View view = this.A00;
        AnonymousClass066.A00(view);
        return view.getWidth();
    }
}
