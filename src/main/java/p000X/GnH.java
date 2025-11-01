package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GnH implements HNF {
    public final /* synthetic */ C35419Grj A00;

    public GnH(C35419Grj c35419Grj) {
        this.A00 = c35419Grj;
    }

    @Override // p000X.HNF
    public final void Bwi(FXx fXx) {
        C35419Grj c35419Grj = this.A00;
        c35419Grj.A01 = AbstractC22358AkJ.A1a(fXx.A01);
        c35419Grj.A00 = fXx.A02;
        ImmutableList immutableList = fXx.A00;
        if (immutableList != null) {
            c35419Grj.A02.DGA(immutableList);
        }
    }
}
