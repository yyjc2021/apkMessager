package p000X;

import com.facebook.graphservice.interfaces.Summary;

/* loaded from: classes7.dex */
public final class H8H implements C4LW {
    public C4LW A00;
    public boolean A01;
    public final /* synthetic */ C139956go A02;

    public H8H(C139956go c139956go, C4LW c4lw, boolean z) {
        this.A02 = c139956go;
        this.A00 = c4lw;
        this.A01 = z;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C139956go c139956go;
        if (this.A01) {
            this.A00.onFailure(th);
            c139956go = this.A02;
            ((C95214d3) c139956go.A01.get()).A0E(c139956go.A0E);
        } else {
            c139956go = this.A02;
            if (!c139956go.A0P) {
                this.A00.onFailure(th);
            }
        }
        c139956go.A0P = false;
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Summary summary;
        C139956go c139956go;
        C95214d3 c95214d3;
        String str;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        boolean z = this.A01;
        C4LW c4lw = this.A00;
        if (z) {
            c4lw.onSuccess(abstractC1519679d);
            c139956go = this.A02;
            c95214d3 = (C95214d3) c139956go.A01.get();
            str = c139956go.A0E;
        } else {
            c4lw.onSuccess(abstractC1519679d);
            if (abstractC1519679d == null || (summary = abstractC1519679d.A02) == null || !summary.isNetworkComplete) {
                return;
            }
            c139956go = this.A02;
            c95214d3 = (C95214d3) c139956go.A01.get();
            str = c139956go.A0D;
        }
        c95214d3.A0E(str);
        c139956go.A0P = false;
    }
}
