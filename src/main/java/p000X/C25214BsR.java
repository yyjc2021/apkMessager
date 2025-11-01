package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsR */
/* loaded from: classes6.dex */
public final class C25214BsR extends C1H4 {
    public static final Typeface A06 = AbstractC22364AkP.A06();
    public FbUserSession A00;
    public C22485AmP A01;
    public C22711AqC A02;
    public HighlightsFeedContent A03;
    public C23916BQt A04;
    public MigColorScheme A05;

    private final SpannableStringBuilder A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q) {
        String str;
        Function0 c29678DwX;
        HighlightsFeedContent highlightsFeedContent = this.A03;
        CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int iOrdinal = cluA00 == null ? -1 : cluA00.ordinal();
        if (iOrdinal == 2) {
            DB4 db4 = DB4.A00;
            DB4.A03(AbstractC22356AkH.A08(interfaceC881248q), spannableStringBuilder, highlightsFeedContent, "[[LINKIFY_TOKEN_PRIMARY_TITLE]]");
        } else {
            if (iOrdinal != 4) {
                if (iOrdinal == 6) {
                    C22727AqX c22727AqX = C22727AqX.A00;
                    Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q);
                    HighlightsFeedContent highlightsFeedContent2 = this.A03;
                    spannableStringBuilder.append(c22727AqX.A01(contextA08, fbUserSession, this.A05, "[[LINKIFY_TOKEN_CHANNEL_NAME]]", highlightsFeedContent2.A0Y, C22496Ama.A00(interfaceC881248q, this, fbUserSession, 33), 2132030959, AbstractC26642ChB.A00.A00(highlightsFeedContent2), true));
                    return spannableStringBuilder;
                }
                if (iOrdinal == 5) {
                    spannableStringBuilder.append(AbstractC480029j.A09(interfaceC881248q, "[[LINKIFY_TOKEN_PRIMARY_TITLE]]", 2132025532));
                    str = this.A03.A0Y;
                    c29678DwX = new C29102DnB(this, 27);
                    A06(spannableStringBuilder, interfaceC881248q, "[[LINKIFY_TOKEN_PRIMARY_TITLE]]", str, c29678DwX);
                    return spannableStringBuilder;
                }
                if (iOrdinal == 7) {
                    spannableStringBuilder.append(AbstractC480029j.A09(interfaceC881248q, "[[LINKIFY_TOKEN_BROADCAST_CHANNEL_NAME]]", 2132024543));
                    A06(spannableStringBuilder, interfaceC881248q, "[[LINKIFY_TOKEN_BROADCAST_CHANNEL_NAME]]", this.A03.A0Y, new C29678DwX(39, this, interfaceC881248q));
                    return spannableStringBuilder;
                }
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append(this.A03.A0Y);
                AbstractC165607oQ.A1H(spannableStringBuilder, new TypefaceSpan(A06), length, 33);
                int iB7S = this.A05.B7S();
                C22496Ama c22496AmaA00 = C22496Ama.A00(interfaceC881248q, this, cluA00, 32);
                C23025Ave c23025Ave = new C23025Ave();
                c23025Ave.A00 = iB7S;
                c23025Ave.A01 = c22496AmaA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC165607oQ.A1H(spannableStringBuilder, c23025Ave, length, 33);
                String str2 = highlightsFeedContent.A0d;
                if (str2 != null && str2.length() != 0) {
                    if (cluA00 != null && cluA00.ordinal() == 0) {
                        spannableStringBuilder.append(" ");
                    }
                    int length2 = spannableStringBuilder.length();
                    spannableStringBuilder.append(this.A03.A0d);
                    int iBCT = this.A05.BCT();
                    C29102DnB c29102DnB = new C29102DnB(this, 25);
                    C23025Ave c23025Ave2 = new C23025Ave();
                    c23025Ave2.A00 = iBCT;
                    c23025Ave2.A01 = c29102DnB;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    spannableStringBuilder.setSpan(c23025Ave2, length2, spannableStringBuilder.length(), 33);
                }
                return spannableStringBuilder;
            }
            spannableStringBuilder.append(AbstractC480029j.A09(interfaceC881248q, "[[LINKIFY_TOKEN_PRIMARY_TITLE]]", 2132029303));
        }
        str = this.A03.A0Y;
        c29678DwX = new C29678DwX(40, this, interfaceC881248q);
        A06(spannableStringBuilder, interfaceC881248q, "[[LINKIFY_TOKEN_PRIMARY_TITLE]]", str, c29678DwX);
        return spannableStringBuilder;
    }

    private final void A06(SpannableStringBuilder spannableStringBuilder, InterfaceC881248q interfaceC881248q, String str, String str2, Function0 function0) {
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(str2);
        spannableStringBuilderA0A.setSpan(new TypefaceSpan(A06), 0, spannableStringBuilderA0A.length(), 33);
        MigColorScheme migColorScheme = this.A05;
        AbstractC165607oQ.A1H(spannableStringBuilderA0A, new ForegroundColorSpan(migColorScheme.B7S()), 0, 33);
        int iB7S = migColorScheme.B7S();
        C23025Ave c23025Ave = new C23025Ave();
        c23025Ave.A00 = iB7S;
        c23025Ave.A01 = function0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165607oQ.A1H(spannableStringBuilderA0A, c23025Ave, 0, 33);
        new C0DK(AbstractC22358AkJ.A0E(interfaceC881248q.AgU()), spannableStringBuilder).A04(spannableStringBuilderA0A, str, new Object[0], 33);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, 0);
        FbUserSession fbUserSession = this.A00;
        c2heA0p.A2q(A05(fbUserSession, c2h4A0V2));
        MigColorScheme migColorScheme = this.A05;
        c2heA0p.A2p(migColorScheme);
        c2heA0p.A2Z();
        CLU cluA00 = AbstractC27691D0a.A00(this.A03);
        c2heA0p.A2n((cluA00 == CLU.A03 || cluA00 == CLU.A0F || cluA00 == CLU.A0D) ? C29V.A0B : C29V.A09);
        c2heA0p.A2g(Integer.MAX_VALUE);
        c2heA0p.A2l(C29W.A08);
        c2heA0p.A2L(A05(fbUserSession, c2h4A0V2));
        c2heA0p.A2H(true);
        AbstractC22359AkK.A1J(c2heA0p.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        HighlightsFeedContent highlightsFeedContent = this.A03;
        C22485AmP c22485AmP = this.A01;
        C23916BQt c23916BQt = this.A04;
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, highlightsFeedContent, c22485AmP);
        C24750yX.A0G(c23916BQt, 5);
        C24501Bgo c24501Bgo = new C24501Bgo();
        c24501Bgo.A00 = fbUserSession;
        c24501Bgo.A04 = migColorScheme;
        c24501Bgo.A02 = highlightsFeedContent;
        c24501Bgo.A01 = c22485AmP;
        c24501Bgo.A03 = c23916BQt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0c(c24501Bgo, c41681s6, c2h4A0V, null, c28u);
    }
}
