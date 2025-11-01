package p000X;

import android.view.ViewGroup;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6Tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134736Tv implements InterfaceC164967n3 {
    public final InterfaceC165367nq A00;

    public C134736Tv(InterfaceC165367nq interfaceC165367nq) {
        this.A00 = interfaceC165367nq;
    }

    @Override // p000X.InterfaceC164967n3
    public void A8m(int i) {
        C134476Sv c134476Sv = (C134476Sv) this.A00;
        c134476Sv.A0L = new C181438gI(i, true);
        c134476Sv.A0N.A1D(null);
        int iA1r = c134476Sv.A07.A1r();
        int top = c134476Sv.A0N.getChildCount() != 0 ? c134476Sv.A0N.getChildAt(0).getTop() : 0;
        c134476Sv.A07.A23(false);
        c134476Sv.A07.CuE(iA1r, top);
    }

    @Override // p000X.InterfaceC164967n3
    public int AXi() {
        return C134476Sv.A00((C134476Sv) this.A00);
    }

    @Override // p000X.InterfaceC164967n3
    public ImmutableList AXj() {
        return ((C134476Sv) this.A00).A0Q;
    }

    @Override // p000X.InterfaceC164967n3
    public int Aoy() {
        return ((C134476Sv) this.A00).A07.A1r();
    }

    @Override // p000X.InterfaceC164967n3
    public int Avf() {
        return ((C134476Sv) this.A00).A07.A1t();
    }

    @Override // p000X.InterfaceC164967n3
    public C6TO AzF() {
        return ((C134476Sv) this.A00).A0m;
    }

    @Override // p000X.InterfaceC164967n3
    public ViewGroup AzX() {
        return ((C134476Sv) this.A00).A0N;
    }

    @Override // p000X.InterfaceC164967n3
    public Runnable CoI() {
        C134476Sv c134476Sv = (C134476Sv) this.A00;
        c134476Sv.A0L = null;
        return new AQZ(c134476Sv);
    }

    @Override // p000X.InterfaceC164967n3
    public void CzX(C0RD c0rd) {
        C134476Sv c134476Sv = (C134476Sv) this.A00;
        c134476Sv.A0N.setOnTouchListener(new ViewOnTouchListenerC190798ya(c0rd, c134476Sv, 3));
    }

    @Override // p000X.InterfaceC164967n3
    public void D4l(InterfaceC22119Ag1 interfaceC22119Ag1) {
        ((C134476Sv) this.A00).A0I = interfaceC22119Ag1;
    }
}
