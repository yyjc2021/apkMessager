package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.Bbx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24200Bbx extends C1H4 {
    public FbUserSession A00;
    public C26832CkH A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(C0RG.A00, zA1b ? 1 : 0)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        D9f d9fA0T = AbstractC22359AkK.A0T();
        MigColorScheme migColorScheme2 = this.A02;
        int iA03 = d9fA0T.A03(CO9.A0O, migColorScheme2);
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A03, null, new BW6(null, BT7.A00(DFG.A00(this, 103), AbstractC480029j.A08(c2h4A0V, 2132020935), AbstractC480029j.A08(c2h4A0V, 2132022821), this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), null, new CAY(null, Integer.valueOf(iA03), d9fA0T.A03(CO9.A0N, migColorScheme2), 196, true), AbstractC480029j.A08(c2h4A0V, 2132030522), AbstractC480029j.A08(c2h4A0V, 2132030521), null, null, null, null, zA1b, true), migColorScheme, zA1b), c41681s6, c2h4A0V, c29xA00);
    }
}
