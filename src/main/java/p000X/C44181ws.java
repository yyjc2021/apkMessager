package p000X;

import android.view.View;

/* renamed from: X.1ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44181ws {
    public C44191wt A00 = new C44191wt();
    public final InterfaceC88794Bz A01;

    public C44181ws(InterfaceC88794Bz interfaceC88794Bz) {
        this.A01 = interfaceC88794Bz;
    }

    public View A00(int i, int i2, int i3, int i4) {
        InterfaceC88794Bz interfaceC88794Bz = this.A01;
        int iB4W = interfaceC88794Bz.B4W();
        int iB4R = interfaceC88794Bz.B4R();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewAeR = interfaceC88794Bz.AeR(i);
            int iAeW = interfaceC88794Bz.AeW(viewAeR);
            int iAeT = interfaceC88794Bz.AeT(viewAeR);
            C44191wt c44191wt = this.A00;
            c44191wt.A04 = iB4W;
            c44191wt.A03 = iB4R;
            c44191wt.A02 = iAeW;
            c44191wt.A01 = iAeT;
            c44191wt.A00 = 0;
            c44191wt.A00 = i3;
            if (c44191wt.A00()) {
                return viewAeR;
            }
            if (i4 != 0) {
                c44191wt.A00 = 0;
                c44191wt.A00 = i4;
                if (c44191wt.A00()) {
                    view = viewAeR;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean A01(View view) {
        C44191wt c44191wt = this.A00;
        InterfaceC88794Bz interfaceC88794Bz = this.A01;
        int iB4W = interfaceC88794Bz.B4W();
        int iB4R = interfaceC88794Bz.B4R();
        int iAeW = interfaceC88794Bz.AeW(view);
        int iAeT = interfaceC88794Bz.AeT(view);
        c44191wt.A04 = iB4W;
        c44191wt.A03 = iB4R;
        c44191wt.A02 = iAeW;
        c44191wt.A01 = iAeT;
        c44191wt.A00 = 0;
        c44191wt.A00 = 24579;
        return c44191wt.A00();
    }
}
