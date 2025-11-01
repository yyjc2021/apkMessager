package p000X;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9NV */
/* loaded from: classes5.dex */
public final class C9NV extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public Message A02;
    public ThreadSummary A03;
    public String A04;
    public String A05;
    public boolean A06;

    public static final SpannableStringBuilder A05(String str, String str2, Function0 function0) {
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC10760Rg.A0b(str, str2, '\n'));
        StyleSpan styleSpan = new StyleSpan(1);
        int length = str != null ? str.length() : 0;
        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new C1931399g(function0, 0), length, AbstractC165627oS.A06(spannableStringBuilderA0A, styleSpan, length));
        return spannableStringBuilderA0A;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        SpannableStringBuilder spannableStringBuilderA05;
        C24750yX.A0G(c479229a, 0);
        Object objA05 = AbstractC272018e.A05(69154);
        C2JG c2jgA00 = C2JB.A00(c479229a, C21692AXf.A00);
        C2JI.A00(c479229a, new C29677DwW(14, this, objA05), new Object[]{C0Es.A00});
        C178458aD c178458aD = new C178458aD(this.A02.A0V, C0RG.A00, AbstractC165627oS.A1Y(c2jgA00) ? 5 : 0, false, this.A06, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false);
        C27124CpG c27124CpG = new C27124CpG(c479229a, this);
        CRX crx = new CRX();
        crx.A00 = c27124CpG;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0I(C61682qx.A00(null, C0RG.A0D, 0, AbstractC165627oS.A0H()), 245.0d, 0), C0RG.A03, new C29979E3u(24, objA05, crx, this, c479229a), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C178478aF c178478aFA05 = C178468aE.A05(c41681s62);
        FbUserSession fbUserSession = this.A00;
        c178478aFA05.A2P(fbUserSession);
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        C22496Ama c22496Ama = new C22496Ama(11, c2jgA00, this, objA05);
        C22496Ama c22496Ama2 = new C22496Ama(12, c2jgA00, this, objA05);
        C178438aB c178438aBA05 = C178428aA.A05(c41681s62);
        c178438aBA05.A2P(fbUserSession);
        c178438aBA05.A2R(c178458aD);
        c178438aBA05.A2Q(this.A01);
        boolean z = !this.A06;
        C178428aA c178428aA = c178438aBA05.A01;
        c178428aA.A0A = z;
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(AbstractC480029j.A08(c2h4A0V, 2132025797));
        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new C1931399g(c22496Ama, 1), 0, AbstractC165627oS.A06(spannableStringBuilderA0A, new StyleSpan(1), 2));
        c178428aA.A08 = spannableStringBuilderA0A;
        String str = this.A04;
        c178438aBA05.A2S(str);
        if (zA1Y) {
            if (C18O.A0w(str, "\n", 0).size() > 5) {
                spannableStringBuilderA05 = A05(C18O.A0j("\n", AbstractC12100Xa.A0p(C18O.A0w(this.A04, "\n", 0), 4), null), AbstractC480029j.A08(c2h4A0V, 2132025797), c22496Ama);
            }
            c178478aFA05.A2Q(c178438aBA05.A2N());
            c178478aFA05.A2S(c178458aD);
            c178478aFA05.A2R(this.A01);
            c178478aFA05.A27(this.A05);
            return AbstractC165607oQ.A0Y(c178478aFA05.A2N(), c41681s6, c2h4A0V, c29xA01);
        }
        spannableStringBuilderA05 = A05(str, AbstractC480029j.A08(c2h4A0V, 2132025796), c22496Ama2);
        c178438aBA05.A2S(spannableStringBuilderA05);
        c178478aFA05.A2Q(c178438aBA05.A2N());
        c178478aFA05.A2S(c178458aD);
        c178478aFA05.A2R(this.A01);
        c178478aFA05.A27(this.A05);
        return AbstractC165607oQ.A0Y(c178478aFA05.A2N(), c41681s6, c2h4A0V, c29xA01);
    }
}
