package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Eve, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31912Eve extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC36401HRb A02;
    public ImmutableList A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (this.A04) {
            C272118f.A01(147735);
            if (C18N.A1X(C1CO.A0B(this.A00, 0), 36326485497240696L)) {
                MigColorScheme migColorScheme = this.A01;
                int i = D9Y.A00;
                LightColorScheme.A00();
                C24750yX.A0G(migColorScheme, 0);
                String strValueOf = String.valueOf(c479229a.A06.A0E.A0C(2132027587));
                C24750yX.A0G(strValueOf, 0);
                C29T c29t = C29T.A02;
                C29V c29v = C29V.A0B;
                EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                builder.add((Object) D9Y.A00(c29v, c29t, migColorScheme, strValueOf, enumC45451zD.A00(), i, enumC45451zD.A00(), -1L, false));
            }
        }
        builder.addAll(this.A03);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        MigColorScheme migColorScheme2 = this.A01;
        EnumC34121dP enumC34121dP = EnumC34121dP.A02;
        InterfaceC36401HRb interfaceC36401HRb = this.A02;
        C41681s6 c41681s62 = c2h4A00.A00;
        c2h4A00.A00(new C25126Bqt(null, migColorScheme2, EnumC93924aW.A02, enumC34121dP, interfaceC36401HRb, null, c41681s62.A0E.A0C(2132027588), null, 0, true, false, false, false));
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s62);
        AbstractC22353AkE.A1G(c22957AuUA05, migColorScheme2);
        c22957AuUA05.A0J();
        c22957AuUA05.A2O(builder.build());
        c22957AuUA05.A0D();
        return AbstractC165617oR.A0H(c22957AuUA05.A01, c41681s6, c2h4A00);
    }
}
