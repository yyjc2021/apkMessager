package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BqT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25100BqT extends C1H4 {
    public FbUserSession A00;
    public UBW A01;
    public UBW A02;
    public UBW A03;
    public UBW A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public static final SpannableString A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme, int i) {
        EFW efwA0p = AbstractC165627oS.A0p();
        C273418w c273418wA00 = C273318u.A00(66261);
        C273418w c273418wA0G = AbstractC22354AkF.A0G();
        String strA08 = AbstractC480029j.A08(interfaceC881248q, 2132034416);
        String strA09 = AbstractC480029j.A09(interfaceC881248q, strA08, i);
        return AbstractC22364AkP.A09(AbstractC22361AkM.A0D(AbstractC480329m.A00(interfaceC881248q), strA09), AbstractC22352AkD.A0h(AbstractC480329m.A00(interfaceC881248q), new ViewOnClickListenerC27922DEv(0, c273418wA0G, fbUserSession, interfaceC881248q, c273418wA00), migColorScheme, efwA0p), strA08);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A05;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        dbbA00.A0D(2132034415);
        String strA08 = AbstractC480029j.A08(c479229a, 2132034418);
        UBW ubw = this.A02;
        C24750yX.A0G(ubw, 0);
        boolean z = this.A06;
        DBB.A02(null, dbbA00, ubw, "", strA08, 0L, this.A08, z);
        int i = D9Y.A01;
        LightColorScheme.A00();
        FbUserSession fbUserSession = this.A00;
        SpannableString spannableStringA05 = A05(fbUserSession, c479229a, migColorScheme, 2132034413);
        C24750yX.A0G(spannableStringA05, 0);
        C24750yX.A0G(migColorScheme, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        int iA00 = enumC45451zD.A00();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A08;
        AnonymousClass578 anonymousClass578A01 = D9Y.A01(migColorScheme, spannableStringA05, enumC45451zD2.A00(), iA00, 0);
        ImmutableList.Builder builder = dbbA00.A03;
        builder.add((Object) anonymousClass578A01);
        if (z) {
            if (this.A09) {
                String strA082 = AbstractC480029j.A08(c479229a, 2132032937);
                boolean z2 = this.A07;
                UBW ubw2 = this.A01;
                C24750yX.A0G(ubw2, 0);
                DBB.A06(dbbA00, ubw2, "", strA082, z2);
                LightColorScheme.A00();
                SpannableString spannableStringA052 = A05(fbUserSession, c479229a, migColorScheme, 2132032936);
                C24750yX.A0G(spannableStringA052, 0);
                builder.add((Object) D9Y.A02(migColorScheme, spannableStringA052, enumC45451zD2.A00(), enumC45451zD.A00(), 0));
            }
            dbbA00.A0D(2132034414);
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA00, c479229a, 2132034417);
            c27858DAoA00.A06(this.A03);
            C27858DAo.A01(dbbA00, c27858DAoA00);
            C27858DAo c27858DAoA002 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA002, c479229a, 2132034419);
            c27858DAoA002.A06(this.A04);
            C27858DAo.A01(dbbA00, c27858DAoA002);
        }
        return dbbA00.A0A();
    }
}
