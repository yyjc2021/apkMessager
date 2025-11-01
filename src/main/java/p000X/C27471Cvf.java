package p000X;

import java.util.List;

/* renamed from: X.Cvf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27471Cvf {
    public final /* synthetic */ D3R A00;

    public C27471Cvf(D3R d3r) {
        this.A00 = d3r;
    }

    public void A00(List list) {
        D3R d3r = this.A00;
        d3r.A03 = list;
        Object objA0T = AbstractC12100Xa.A0T(list, AbstractC08010Dg.A00);
        C27188CqJ c27188CqJ = d3r.A01;
        if (c27188CqJ != null) {
            c27188CqJ.A00.A03(objA0T);
        }
        if (objA0T != null) {
            D3R.A00(d3r);
        } else {
            D3R.A01(d3r, false);
        }
    }
}
