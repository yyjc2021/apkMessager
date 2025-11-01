package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U2C extends C0RQ implements Function1 {
    public static final U2C A00 = new U2C();

    public U2C() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        long jA05 = TVs.A05(TUP.A00, ((TVs) obj).A00);
        float fA03 = TVs.A03(jA05);
        float fA02 = TVs.A02(jA05);
        float fA01 = TVs.A01(jA05);
        float fA00 = TVs.A00(jA05);
        C56380S3z c56380S3z = new C56380S3z();
        c56380S3z.A00 = fA00;
        c56380S3z.A01 = fA03;
        c56380S3z.A02 = fA02;
        c56380S3z.A03 = fA01;
        return c56380S3z;
    }
}
