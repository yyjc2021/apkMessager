package p000X;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* renamed from: X.Bo6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24953Bo6 extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;

    private final void A05(SpannableStringBuilder spannableStringBuilder, String str) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.A02.BCT()), length, spannableStringBuilder.length(), 33);
        AbstractC165607oQ.A1H(spannableStringBuilder, new AbsoluteSizeSpan(12, true), length, 33);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long j = this.A00;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("h:mm a", AbstractC22364AkP.A0E().A04());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String strA12 = AbstractC22357AkI.A12(simpleDateFormat, j);
        C24750yX.A0C(strA12);
        String strA0Z = AbstractC10760Rg.A0Z(" \u2022 ", strA12);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(this.A03);
        A05(spannableStringBuilderA0A, strA0Z);
        int iB7S = this.A02.B7S();
        C41681s6 c41681s6 = c479229a.A06;
        Typeface typefaceA01 = C43911wQ.A01(c41681s6.A0C, C0RG.A0C);
        SpannableStringBuilder spannableStringBuilderA0A2 = AbstractC165607oQ.A0A("\u2026");
        A05(spannableStringBuilderA0A2, strA0Z);
        long jA0A = AbstractC165637oT.A0A(14.0f);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, spannableStringBuilderA0A, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(iB7S);
        AbstractC165637oT.A1D(c479229a, c2imA0h, 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c479229a, c2imA0h, jA04);
        AbstractC165627oS.A1L(c2imA0h, null, 0);
        c2imA0h.A2V();
        c2imA0h.A37(false);
        c2imA0h.A2m(0);
        c2imA0h.A2l(1);
        c2imA0h.A33(null);
        AbstractC165637oT.A1E(c479229a, c2imA0h, jA04);
        c2imA0h.A39(true);
        c2imA0h.A35(false);
        c2imA0h.A38(false);
        c2imA0h.A36(true);
        c2imA0h.A01.A0c = spannableStringBuilderA0A2;
        c2imA0h.A2R();
        c2imA0h.A1m(null);
        return AbstractC165607oQ.A0i(null, c2imA0h);
    }
}
