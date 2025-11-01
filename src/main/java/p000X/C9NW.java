package p000X;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9NW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NW extends C1H4 {
    public int A00;
    public long A01;
    public FbUserSession A02;
    public InterfaceC187048r6 A03;
    public MigColorScheme A04;
    public CharSequence A05;
    public boolean A06;

    public static final SpannableStringBuilder A05(InterfaceC881248q interfaceC881248q, Function0 function0) {
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC10760Rg.A0Z("... ", AbstractC480029j.A08(interfaceC881248q, 2132031408)));
        spannableStringBuilderA0A.setSpan(new StyleSpan(1), 4, spannableStringBuilderA0A.length(), 33);
        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new C1931399g(function0, 2), 0, 33);
        return spannableStringBuilderA0A;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C21695AXi.A00);
        Object objA00 = c2jgA00.A00();
        CharSequence charSequence = this.A05;
        if (charSequence.length() == 0) {
            return null;
        }
        if (this.A06) {
            SpannableStringBuilder spannableStringBuilderA05 = A05(c479229a, new C29102DnB(c2jgA00, 33));
            C178458aD c178458aD = (C178458aD) C2J4.A00(c479229a, new C29691Dwk(0, this, c2jgA00), new Object[]{objA00});
            C178438aB c178438aBA05 = C178428aA.A05(c479229a.A06);
            FbUserSession fbUserSession = this.A02;
            c178438aBA05.A2P(fbUserSession);
            c178438aBA05.A2S(charSequence);
            C178428aA c178428aA = c178438aBA05.A01;
            c178428aA.A08 = spannableStringBuilderA05;
            c178438aBA05.A0F();
            c178438aBA05.A2R(c178458aD);
            InterfaceC187048r6 interfaceC187048r6 = this.A03;
            c178438aBA05.A2Q(interfaceC187048r6);
            c178428aA.A01 = this.A04.B7S();
            return new C196379Ng(fbUserSession, c178438aBA05.A2N(), interfaceC187048r6, c178458aD, this.A04, true);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0U = AbstractC165637oT.A0U(AbstractC165637oT.A0T(null, C0RG.A0u, true), charSequence, 0);
        int iB7S = this.A04.B7S();
        long j = this.A01;
        SpannableStringBuilder spannableStringBuilderA052 = A05(c479229a, new C29102DnB(c2jgA00, 32));
        int i = AbstractC165627oS.A1Y(c2jgA00) ? this.A00 : Integer.MAX_VALUE;
        C29W c29w = C29W.A05;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c479229a.A06, charSequence, 0, iB7S);
        AbstractC165637oT.A1D(c479229a, c2imA0Y, 0, j);
        AbstractC165647oU.A0r(typeface, c479229a, c2imA0Y, jA04);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A16(c2imA0Y, i, false);
        AbstractC165637oT.A1E(c479229a, c2imA0Y, jA04);
        c2imA0Y.A39(true);
        c2imA0Y.A35(false);
        c2imA0Y.A38(false);
        c2imA0Y.A36(true);
        c2imA0Y.A01.A0c = spannableStringBuilderA052;
        c2imA0Y.A2R();
        c2imA0Y.A1m(null);
        return AbstractC165627oS.A0Z(c29xA0U, c2imA0Y);
    }
}
