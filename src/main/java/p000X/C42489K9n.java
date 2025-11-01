package p000X;

import com.facebook.litho.LithoView;

/* renamed from: X.K9n, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42489K9n implements InterfaceC75733dX {

    /* renamed from: $t */
    public final int f2379$t;
    public final Object A00;

    public C42489K9n(Object obj, int i) {
        this.f2379$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC75733dX
    public final void CLO() {
        LithoView lithoView;
        C38787IZp c38787IZp;
        int i = this.f2379$t;
        Object obj = this.A00;
        if (i != 0) {
            C38786IZo c38786IZo = (C38786IZo) obj;
            lithoView = c38786IZo.A03;
            c38787IZp = c38786IZo;
            if (lithoView == null) {
                return;
            }
        } else {
            C38787IZp c38787IZp2 = (C38787IZp) obj;
            lithoView = c38787IZp2.A04;
            c38787IZp = c38787IZp2;
            if (lithoView == null) {
                return;
            }
        }
        lithoView.A03 = null;
        c38787IZp.A0N();
    }
}
