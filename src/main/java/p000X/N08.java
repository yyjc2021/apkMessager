package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class N08 {
    public final /* synthetic */ long A00;
    public final /* synthetic */ N3P A01;
    public final /* synthetic */ C47091Mc9 A02;
    public final /* synthetic */ String A03;

    public N08(N3P n3p, C47091Mc9 c47091Mc9, String str, long j) {
        this.A02 = c47091Mc9;
        this.A00 = j;
        this.A03 = str;
        this.A01 = n3p;
    }

    @NeverInline
    public void A00() {
        C52W c52w = (C52W) C272118f.A01(131190);
        long j = this.A00;
        c52w.A0D(new NE8(this.A01), this.A03, j);
    }
}
