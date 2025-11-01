package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.Bc9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24212Bc9 extends C1H4 {
    public FbUserSession A00;
    public C27444CvD A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        AbstractC22364AkP.A18(this.A02, c93934aXA05, zA1b);
        C28261DSh.A01(c2h4A0V, c93934aXA05, this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4n;
        String strA0x = AbstractC22362AkN.A0x(c41681s62.A0C, c2h4A0V, 2132029422);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BSR bsrA00 = BSR.A00(enumC34131dQ, c29v, c29t, strA0x);
        BSR bsrA002 = BSR.A00(EnumC34131dQ.A5S, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132029423));
        MigColorScheme migColorScheme = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132029455);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(null, BT7.A00(DFG.A00(this, 123), AbstractC480029j.A08(c2h4A0V, 2132032970), AbstractC480029j.A08(c2h4A0V, 2132029456), this, 124), null, CAZ.A00(COA.A0V, null), strA08, null, null, null, null, AbstractC22355AkG.A0w(bsrA00, bsrA002), zA1b, true), migColorScheme, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
