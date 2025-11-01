package p000X;

import com.facebook.orca.R;

/* renamed from: X.KDz */
/* loaded from: classes8.dex */
public final class C42605KDz implements InterfaceC36322HNx {

    /* renamed from: $t */
    public final int f2400$t;
    public final Object A00;

    public C42605KDz(Object obj, int i) {
        this.f2400$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36322HNx
    public /* bridge */ /* synthetic */ void CIh(InterfaceC36411HRl interfaceC36411HRl) {
        if (this.f2400$t == 0) {
            C35028GjL c35028GjL = (C35028GjL) this.A00;
            c35028GjL.A01(((C35513Gtc) interfaceC36411HRl).A00);
            D5Q d5q = c35028GjL.A0E;
            if (d5q != null) {
                d5q.A01();
                c35028GjL.A0E = null;
                return;
            }
            return;
        }
        C24750yX.A0G(interfaceC36411HRl, 0);
        KCQ kcq = (KCQ) this.A00;
        int iAs9 = interfaceC36411HRl.As9();
        InterfaceC44613KzX interfaceC44613KzX = kcq.A0E;
        if (interfaceC44613KzX != null) {
            if (iAs9 == R.id._name_removed__res_0x7f0b08f4) {
                interfaceC44613KzX.BQJ();
            } else if (iAs9 == R.id._name_removed__res_0x7f0b1385) {
                interfaceC44613KzX.BQr();
            } else if (iAs9 == R.id._name_removed__res_0x7f0b0a6c) {
                interfaceC44613KzX.BQL();
            } else if (iAs9 == R.id._name_removed__res_0x7f0b145f) {
                interfaceC44613KzX.BQy();
            } else if (iAs9 == R.id._name_removed__res_0x7f0b073c) {
                interfaceC44613KzX.BQj();
            } else if (iAs9 == R.id._name_removed__res_0x7f0b00b1) {
                interfaceC44613KzX.BPu();
            } else if (iAs9 == R.id._name_removed__res_0x7f0b00ad) {
                interfaceC44613KzX.BPs("MEDIA_VIEWER_MENU");
            } else if (iAs9 == R.id._name_removed__res_0x7f0b1407) {
                interfaceC44613KzX.BQt();
            }
        }
        kcq.BjI();
    }
}
