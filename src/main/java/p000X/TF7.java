package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TF7 {
    public C57153Sh6 A00;
    public SYU A01;
    public SYW A02;
    public C57154Sh7 A03;
    public C57216Sj0 A04;

    public final C57175Shx A00() {
        C57175Shx c57175Shx = new C57175Shx();
        c57175Shx.A04 = this.A04;
        c57175Shx.A02 = this.A02;
        c57175Shx.A01 = this.A01;
        c57175Shx.A03 = this.A03;
        c57175Shx.A00 = this.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57175Shx;
    }
}
