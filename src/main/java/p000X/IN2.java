package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IN2 extends C1H4 {
    public C1GB A00;
    public C29X A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Function0 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gb = this.A00;
        KKZ kkz = new KKZ(this.A03, this.A04, this.A02);
        Function0 function0 = this.A05;
        C29X c29x = this.A01;
        if (c29x == null) {
            c29x = C29X.A02;
        }
        return AbstractC36435HSq.A16(c1gb, c29x, kkz, function0, null);
    }
}
