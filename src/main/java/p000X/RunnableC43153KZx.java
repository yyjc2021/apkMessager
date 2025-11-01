package p000X;

/* renamed from: X.KZx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43153KZx implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$onBuild$lambda$5$$inlined$tracePoint$3";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ InterfaceC44632Kzr A02;
    public final /* synthetic */ I18 A03;
    public final /* synthetic */ AbstractC88894Cm A04;
    public final /* synthetic */ C03G A05;
    public final /* synthetic */ C03G A06;
    public final /* synthetic */ boolean A07;

    public RunnableC43153KZx(C41797Jnk c41797Jnk, InterfaceC44632Kzr interfaceC44632Kzr, I18 i18, AbstractC88894Cm abstractC88894Cm, C03G c03g, C03G c03g2, int i, boolean z) {
        this.A01 = c41797Jnk;
        this.A06 = c03g;
        this.A03 = i18;
        this.A04 = abstractC88894Cm;
        this.A07 = z;
        this.A00 = i;
        this.A02 = interfaceC44632Kzr;
        this.A05 = c03g2;
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x010e: IGET (r1 I:X.Jnk) = (r9 I:X.KZx) X.KZx.A01 X.Jnk, block:B:50:0x010e */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.KZx] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r9;
        C49312Fh c49312FhACW;
        float fSqrt;
        try {
            C41797Jnk c41797Jnk = this.A01;
            AbstractC36438HSt.A1M(c41797Jnk, "profile_photo_badge_creation");
            C03G c03g = this.A06;
            I18 i18 = this.A03;
            C41681s6 c41681s6 = ((AbstractC37931I1b) i18).A04;
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, "FDSProfilePhotoWithBadge");
            anonymousClass273A01.A2O(this.A04);
            anonymousClass273A01.A2P(i18.A0B);
            if (!this.A07 || this.A00 >= 24) {
                InterfaceC44632Kzr interfaceC44632Kzr = this.A02;
                int i = this.A00;
                if (Float.valueOf((i <= 24 ? EnumC40079Izt.SIZE_10 : i <= 32 ? EnumC40079Izt.SIZE_12 : EnumC40079Izt.SIZE_16).mSizeDp + 1.0f) == null) {
                    c49312FhACW = interfaceC44632Kzr.ACW((C40334JAd) this.A05.element, i);
                } else {
                    C24750yX.A0G(c41681s6, 0);
                    C2GD c2gd = C2GD.RELATIVE;
                    c49312FhACW = interfaceC44632Kzr.ACW((C40334JAd) this.A05.element, i);
                    float f = (i <= 24 ? EnumC40079Izt.SIZE_10 : i <= 32 ? EnumC40079Izt.SIZE_12 : EnumC40079Izt.SIZE_16).mSizeDp + 1.0f;
                    if (Float.valueOf(f) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    int i2 = i18.A02;
                    J33 j33 = i18.A08;
                    C24750yX.A0F(j33);
                    Integer num = j33.A01;
                    C24750yX.A0G(num, 0);
                    if (num == C0RG.A0C) {
                        c49312FhACW.A0R();
                        float f2 = i2 - f;
                        c49312FhACW.A1v(AnonymousClass277.START, f2);
                        c49312FhACW.A13(f2);
                    } else {
                        float f3 = 0.0f + (f / 2.0f);
                        float f4 = i2;
                        if (!C18N.A1X(C41868Jqo.A00(), 72342135622082853L)) {
                            float f5 = f4 / 2.0f;
                            fSqrt = (float) ((f5 - r3) - Math.sqrt(Math.abs(((2.0f * f5) * f3) - (f3 * f3))));
                        } else if (f4 >= 172.0f) {
                            fSqrt = 12.0f;
                        } else {
                            fSqrt = 0.0f;
                            if (f4 >= 132.0f) {
                                fSqrt = 4.0f;
                            }
                        }
                        c49312FhACW.A25(c2gd);
                        c49312FhACW.A0w((-1.0f) * (f + fSqrt));
                        if (fSqrt <= 0.0f) {
                            fSqrt = 0.0f;
                        }
                        c49312FhACW.A0t(fSqrt);
                        c49312FhACW.A0s(num != C0RG.A00 ? f4 - (f + 0.0f) : 0.0f);
                    }
                }
            } else {
                c49312FhACW = null;
            }
            anonymousClass273A01.A2O(c49312FhACW);
            AbstractC36438HSt.A1K(c41797Jnk, anonymousClass273A01, "profile_photo_badge_creation", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(r9.A01, "profile_photo_badge_creation");
            throw th;
        }
    }
}
