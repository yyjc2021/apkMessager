package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.BbQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24167BbQ extends C1H4 {
    public FbUserSession A00;
    public UBW A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C139796gU c139796gU = (C139796gU) C272118f.A01(67737);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s6, migColorScheme);
        String strA08 = AbstractC480029j.A08(c479229a, 2132030968);
        UBW ubw = this.A01;
        C24750yX.A0G(ubw, 0);
        DBB.A06(dbbA00, ubw, "", strA08, c139796gU.A00());
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        FbUserSession fbUserSession = this.A00;
        Context contextA00 = C41681s6.A00(c41681s6);
        String strA082 = AbstractC480029j.A08(c479229a, 2132030967);
        AbstractC30254EFd abstractC30254EFdA0c = AbstractC22356AkH.A0c(contextA00, DFI.A01(contextA00, fbUserSession, 1), this.A02, AbstractC165627oS.A0p(), strA082);
        C0DK c0dkA0H = AbstractC165637oT.A0H(contextA00);
        AbstractC22354AkF.A1A(c0dkA0H, c479229a, 2132030966);
        SpannableString spannableStringA0D = AbstractC22359AkK.A0D(c0dkA0H, abstractC30254EFdA0c, "[[learn-more]]", strA082);
        C24750yX.A0G(spannableStringA0D, 0);
        C24750yX.A0G(migColorScheme, 0);
        DBB.A07(dbbA00, migColorScheme, spannableStringA0D, i2, i);
        return dbbA00.A0A();
    }
}
