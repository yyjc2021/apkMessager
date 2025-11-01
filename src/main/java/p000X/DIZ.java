package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class DIZ implements E77 {
    public final /* synthetic */ BOE A00;
    public final /* synthetic */ E7V A01;
    public final /* synthetic */ C22709Aq9 A02;
    public final /* synthetic */ ImmutableList A03;

    public DIZ(BOE boe, E7V e7v, C22709Aq9 c22709Aq9, ImmutableList immutableList) {
        this.A02 = c22709Aq9;
        this.A00 = boe;
        this.A03 = immutableList;
        this.A01 = e7v;
    }

    @Override // p000X.E77
    public void CPd(boolean z, String str) {
        C22709Aq9 c22709Aq9 = this.A02;
        if (z) {
            C22709Aq9.A00(this.A00, this.A01, c22709Aq9, this.A03);
        } else {
            C22709Aq9.A01(c22709Aq9, str != null ? new Throwable(str) : null);
        }
    }
}
