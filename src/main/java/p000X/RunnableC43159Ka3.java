package p000X;

import android.graphics.Typeface;

/* renamed from: X.Ka3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43159Ka3 implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSText$Builder$onBuild$lambda$17$$inlined$tracePoint$7";
    public final /* synthetic */ float A00;
    public final /* synthetic */ Typeface A01;
    public final /* synthetic */ C40334JAd A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ IF9 A04;
    public final /* synthetic */ I14 A05;
    public final /* synthetic */ CharSequence A06;
    public final /* synthetic */ C03G A07;

    public RunnableC43159Ka3(Typeface typeface, C40334JAd c40334JAd, C41797Jnk c41797Jnk, IF9 if9, I14 i14, CharSequence charSequence, C03G c03g, float f) {
        this.A03 = c41797Jnk;
        this.A07 = c03g;
        this.A05 = i14;
        this.A06 = charSequence;
        this.A00 = f;
        this.A04 = if9;
        this.A02 = c40334JAd;
        this.A01 = typeface;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int iA00;
        int i;
        int i2;
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_text_create_builder");
            C03G c03g = this.A07;
            I14 i14 = this.A05;
            C2IM c2imA05 = C2IK.A05(((AbstractC37931I1b) i14).A04, 0);
            c2imA05.A34(this.A06);
            c2imA05.A2j(this.A00);
            c2imA05.A39(false);
            if (i14.A05.A0G) {
                z = this.A04.A03 <= 1.0f;
            }
            c2imA05.A36(z);
            C2IK c2ik = c2imA05.A01;
            c2ik.A0A = 0;
            C40334JAd c40334JAd = this.A02;
            c2ik.A0F = c40334JAd.A00(EnumC41571rt.A0B);
            c2imA05.A2v(this.A01);
            EnumC40022Iym enumC40022Iym = i14.A04;
            boolean z2 = enumC40022Iym == EnumC40022Iym.A0M || enumC40022Iym == EnumC40022Iym.A0N || enumC40022Iym == EnumC40022Iym.A0O || enumC40022Iym == EnumC40022Iym.A0Q;
            C41673JlX c41673JlX = i14.A05.A06;
            boolean z3 = (c41673JlX != null ? c41673JlX.A02 : null) == EnumC41571rt.A20;
            if (z2 && z3 && C18N.A08(C1CO.A03(), 72622429482255392L) > 0) {
                iA00 = c40334JAd.A00(EnumC41571rt.A0w);
            } else {
                C40831JUi c40831JUi = i14.A05;
                EnumC41571rt enumC41571rt = EnumC41571rt.A1X;
                C41673JlX c41673JlX2 = c40831JUi.A06;
                iA00 = c41673JlX2 == null ? c40334JAd.A00(enumC41571rt) : c40334JAd.A01(c41673JlX2);
            }
            c2imA05.A2o(iA00);
            C40831JUi c40831JUi2 = i14.A05;
            c2imA05.A2l(c40831JUi2.A01);
            c2imA05.A2m(c40831JUi2.A02);
            c2imA05.A2x(c40831JUi2.A04);
            switch (c40831JUi2.A0C.intValue()) {
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                default:
                    i = 0;
                    break;
            }
            c2ik.A0D = i;
            switch (c40831JUi2.A0B.intValue()) {
                case 1:
                    i2 = 1;
                    break;
                case 2:
                    i2 = 2;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            c2imA05.A2k(i2);
            c2ik.A0E = 1 - c40831JUi2.A0D.intValue() != 0 ? 0 : 1;
            c2imA05.A31(c40831JUi2.A08);
            c2imA05.A38(c40831JUi2.A0H);
            c2ik.A0M = AbstractC22352AkD.A01(c2imA05, c40831JUi2.A03);
            C40831JUi c40831JUi3 = i14.A05;
            c2ik.A0c = c40831JUi3.A0A;
            c2imA05.A30(c40831JUi3.A07);
            AbstractC36438HSt.A1K(c41797Jnk, c2imA05, "fds_text_create_builder", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "fds_text_create_builder");
            throw th;
        }
    }
}
