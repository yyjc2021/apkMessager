package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.D3i */
/* loaded from: classes6.dex */
public final class C27772D3i {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final float A05;
    public final float A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final Typeface A0M;
    public final Typeface A0N;
    public final Typeface A0O;
    public final Drawable A0P;
    public final Drawable A0Q;
    public final Drawable A0R;
    public final Drawable A0S;
    public final C273418w A0T = AbstractC165607oQ.A0M();

    public C27772D3i(Context context, MigColorScheme migColorScheme) {
        C29T c29t = C29T.A0E;
        this.A0O = AbstractC49822Hj.A04(c29t).A00(context);
        this.A06 = AbstractC165607oQ.A03(c29t);
        this.A0E = migColorScheme.CsG(C29V.A09);
        C29T c29t2 = C29T.A04;
        this.A0N = AbstractC49822Hj.A04(c29t2).A00(context);
        this.A05 = AbstractC165607oQ.A03(c29t2);
        C29V c29v = C29V.A0B;
        this.A0C = migColorScheme.CsG(c29v);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        this.A01 = AbstractC165607oQ.A02(enumC45451zD);
        this.A00 = AbstractC165607oQ.A02(enumC45451zD);
        this.A0R = AbstractC22356AkH.A09(EnumC34131dQ.A1o, AbstractC165617oR.A0D(this.A0T), migColorScheme);
        this.A0Q = AbstractC165617oR.A0D(this.A0T).A0A(EnumC34131dQ.A1p, migColorScheme.AWt());
        C29T c29t3 = C29T.A05;
        this.A0M = AbstractC49822Hj.A04(c29t3).A00(context);
        this.A03 = AbstractC165607oQ.A03(c29t3);
        this.A0A = migColorScheme.CsG(c29v);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        this.A04 = AbstractC165607oQ.A02(enumC45451zD2);
        this.A02 = AbstractC165607oQ.A02(enumC45451zD);
        this.A07 = migColorScheme.AlR();
        this.A0B = migColorScheme.BCk();
        this.A08 = migColorScheme.AbD();
        this.A09 = migColorScheme.B7P();
        this.A0D = migColorScheme.BHB();
        this.A0P = AbstractC22356AkH.A09(EnumC34131dQ.A3u, AbstractC165617oR.A0D(this.A0T), migColorScheme);
        this.A0G = migColorScheme.B7V();
        this.A0H = enumC45451zD2.A00();
        this.A0L = AbstractC22353AkE.A02();
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A06;
        this.A0F = enumC45451zD3.A00();
        this.A0J = enumC45451zD3.A00();
        this.A0I = EnumC45451zD.A07.A00();
        this.A0K = enumC45451zD3.A00();
        this.A0S = AbstractC22356AkH.A09(EnumC34131dQ.A5e, AbstractC165617oR.A0D(this.A0T), migColorScheme);
    }

    public static void A00(C41681s6 c41681s6, C51502Pv c51502Pv, C27772D3i c27772D3i, int i) {
        String strA0P = c41681s6.A0P(i);
        Typeface typeface = c27772D3i.A0M;
        int i2 = c27772D3i.A0A;
        float f = c27772D3i.A03;
        float f2 = c27772D3i.A04;
        float f3 = c27772D3i.A02;
        C24654BjH c24654BjH = new C24654BjH();
        c24654BjH.A05 = strA0P;
        c24654BjH.A04 = typeface;
        c24654BjH.A03 = i2;
        c24654BjH.A01 = f;
        c24654BjH.A02 = f2;
        c24654BjH.A00 = f3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51502Pv.A05(c24654BjH);
    }
}
