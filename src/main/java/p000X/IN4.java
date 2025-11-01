package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IN4 extends C1H4 {
    public C41835JqF A00;
    public CharSequence A01;
    public Integer A02;
    public Integer A03;
    public Function0 A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CharSequence charSequence = this.A01;
        Integer num = this.A02;
        Integer num2 = this.A03;
        C18P.A1I(num, num2);
        KKT kkt = new KKT();
        kkt.A00 = num;
        kkt.A01 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new IR0(C29X.A02, kkt, charSequence, charSequence, this.A04, this.A05, false);
    }
}
