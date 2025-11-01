package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BkQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24725BkQ extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public MigColorScheme A02;
    public String A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String strA08;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132034062);
        if (AbstractC93754aD.A1Y(this.A01)) {
            strA082 = AbstractC480029j.A08(c2h4A0V, 2132034063);
        }
        MigColorScheme migColorScheme = this.A02;
        Context context = c2h4A0V.A00.A0C;
        C0DK c0dkA0H = AbstractC165637oT.A0H(context);
        AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V, 2132034065);
        c0dkA0H.A03("\n");
        c0dkA0H.A03(AbstractC480029j.A09(c2h4A0V, this.A03, 2132034066));
        String strA03 = C24750yX.A03(c0dkA0H.A00());
        DFG dfg = null;
        CAZ cazA00 = CAZ.A00(COA.A0U, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3h;
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132034061);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        List listA10 = AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA083), BSR.A00(EnumC34131dQ.A5V, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A16, c29v, c29t, D0I.A00(C18N.A0F(AbstractC480329m.A00(c2h4A0V)), fbUserSession, migColorScheme, AbstractC22362AkN.A0x(context, c2h4A0V, 2132034064), "https://www.messenger.com/help/2750564398424947", "[[Learn more]]", AbstractC480029j.A08(c2h4A0V, 2132034044))));
        String strA084 = AbstractC480029j.A08(c2h4A0V, 2132034042);
        DFG dfgA00 = DFG.A00(this, 78);
        if (this.A06) {
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132034060);
            dfg = new DFG((Function1) C29963E3e.A00(this, 29), 79);
        } else {
            strA08 = null;
        }
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, new BW5(new BT7(dfgA00, dfg, strA084, strA08), cazA00, null, null, strA03, listA10, zA1b, true), null, migColorScheme, this.A07), c41681s6, c2h4A0V, c29xA0d);
    }
}
