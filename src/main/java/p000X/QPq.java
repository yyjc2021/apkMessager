package p000X;

import java.io.File;

/* loaded from: classes10.dex */
public final class QPq {
    public QOB A00;
    public boolean A01;
    public final String A02;
    public final long[] A03;
    public final /* synthetic */ RJZ A04;

    public QPq(RJZ rjz, String str) {
        this.A04 = rjz;
        this.A02 = str;
        this.A03 = new long[rjz.A06];
    }

    public File A00() {
        return AnonymousClass001.A0F(this.A04.A07, AbstractC10760Rg.A0h(this.A02, ".", 0));
    }

    public File A01() {
        return AnonymousClass001.A0F(this.A04.A07, AbstractC10760Rg.A0G(0, this.A02, ".", ".tmp"));
    }
}
