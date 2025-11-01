package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.KZz */
/* loaded from: classes8.dex */
public final class RunnableC43155KZz implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$profilePhotoWithSizeVito2$lambda$11$$inlined$tracePoint$2";
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ C40334JAd A02;
    public final /* synthetic */ EnumC41571rt A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ C41797Jnk A05;
    public final /* synthetic */ I18 A06;
    public final /* synthetic */ C03G A07;

    public RunnableC43155KZz(C40334JAd c40334JAd, EnumC41571rt enumC41571rt, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I18 i18, C03G c03g, float f, float f2) {
        this.A05 = c41797Jnk;
        this.A07 = c03g;
        this.A04 = c41797Jnk2;
        this.A06 = i18;
        this.A01 = f;
        this.A02 = c40334JAd;
        this.A03 = enumC41571rt;
        this.A00 = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A05;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_fresco_vito_creation");
            C03G c03g = this.A07;
            C41797Jnk c41797Jnk2 = this.A04;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            I18 i18 = this.A06;
            C40334JAd c40334JAd = this.A02;
            EnumC41571rt enumC41571rt = this.A03;
            float f = this.A00;
            C1287664v c1287664v = (C1287664v) AbstractC36435HSq.A1H(new KZH(c40334JAd, enumC41571rt, c41797Jnk2, i18, c03gA0x, f), "profile_photo_border_creation", c03gA0x);
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) AbstractC36435HSq.A1H(new KWE(c41797Jnk2, i18, c03gA0x2), "profile_photo_image_source_creation", c03gA0x2);
            C03G c03gA0x3 = AbstractC22352AkD.A0x();
            C53F c53f = (C53F) AbstractC36435HSq.A1H(new KYZ(c40334JAd, c41797Jnk2, i18, c03gA0x3, f), "profile_photo_image_options_creation", c03gA0x3);
            C53E c53eA06 = C53C.A06(((AbstractC37931I1b) i18).A04);
            float f2 = this.A01;
            c53eA06.A0p(f2);
            c53eA06.A0a(f2);
            CallerContext callerContext = i18.A05;
            if (callerContext == null && (callerContext = c40334JAd.A00) == null) {
                callerContext = CallerContext.A08;
                C24750yX.A0D(callerContext);
            }
            c53eA06.A2T(callerContext);
            c53eA06.A2Q(null);
            c53eA06.A1U(c1287664v);
            c53eA06.A2S(interfaceC162197iL);
            c53eA06.A2R(c53f);
            AbstractC36438HSt.A1K(c41797Jnk, c53eA06, "profile_photo_fresco_vito_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A05, "profile_photo_fresco_vito_creation");
            throw th;
        }
    }
}
