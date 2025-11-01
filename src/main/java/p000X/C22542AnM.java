package p000X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.AnM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22542AnM extends RecyclerView {
    public long A00;
    public C22543AnN A01;
    public boolean A02;
    public InterfaceC880948m A03;

    public static final void A00(C22542AnM c22542AnM) {
        if (c22542AnM.A02) {
            InterfaceC880948m interfaceC880948m = c22542AnM.A03;
            C42701u9 c42701u9A02 = null;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(c22542AnM);
            if (lifecycleOwner != null) {
                c42701u9A02 = AbstractC42681u7.A02(null, null, new C22411AlB(c22542AnM, null, 22), AbstractC22355AkG.A0E(lifecycleOwner), 3);
            }
            c22542AnM.A03 = c42701u9A02;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A19(C4K7 c4k7) {
        super.A19(c4k7);
        this.A01 = (C22543AnN) c4k7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1420968981);
        super.onAttachedToWindow();
        if (this.A02) {
            setOnTouchListener(new DFY(this, 7));
            A00(this);
        }
        C0DX.A0C(1766289855, iA06);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(2057881019);
        super.onDetachedFromWindow();
        InterfaceC880948m interfaceC880948m = this.A03;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A03 = null;
        setOnTouchListener(null);
        C0DX.A0C(-541617202, iA06);
    }
}
