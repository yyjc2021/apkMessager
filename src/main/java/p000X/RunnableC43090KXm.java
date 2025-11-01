package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.KXm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43090KXm implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$5";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I14 A01;
    public final /* synthetic */ EnumC39830Ivb A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43090KXm(C41797Jnk c41797Jnk, I14 i14, EnumC39830Ivb enumC39830Ivb, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = i14;
        this.A02 = enumC39830Ivb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        float fA06;
        float fA062;
        float fA063;
        long j;
        IF9 if9;
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_get_content_protection");
            C03G c03g = this.A03;
            EnumC39830Ivb enumC39830Ivb = this.A02;
            C4A5 c4a5A05 = C1CO.A05(enumC39830Ivb);
            int iOrdinal = enumC39830Ivb.ordinal();
            if (iOrdinal == 2) {
                mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A05;
                fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224092684400L);
                fA062 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224089538665L);
                fA063 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224092618863L);
                j = 73184224089735275L;
            } else if (iOrdinal != 5) {
                if9 = new IF9(0.0f, 0.0f, 0.0f, 0.0f);
                AbstractC36438HSt.A1K(c41797Jnk, if9, "fds_text_get_content_protection", c03g);
            } else {
                mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A05;
                fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224092422252L);
                fA062 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224092487789L);
                fA063 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224092749937L);
                j = 73184224092553326L;
            }
            if9 = new IF9(fA06, fA062, fA063, AbstractC36435HSq.A06(mobileConfigUnsafeContext, j));
            AbstractC36438HSt.A1K(c41797Jnk, if9, "fds_text_get_content_protection", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "fds_text_get_content_protection");
            throw th;
        }
    }
}
