package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ew9 */
/* loaded from: classes7.dex */
public final class C31943Ew9 extends C1H4 {
    public SpannableString A00;
    public FbUserSession A01;
    public C33760FvF A02;
    public S2B A03;
    public MigColorScheme A04;
    public InterfaceC36401HRb A05;
    public List A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        C1GB c1gbA2N;
        String strA0t;
        C24750yX.A0G(c479229a, 0);
        if (this.A07) {
            c41681s6 = c479229a.A06;
            C29Y c29y = C29X.A02;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22359AkK.A0n(C0RG.A01));
            C2H4 c2h4A00 = C1GB.A00(c41681s6);
            BZP bzpA05 = C25452Bwq.A05(c41681s6);
            bzpA05.A2Q(this.A01);
            bzpA05.A2P();
            bzpA05.A0G();
            bzpA05.A2R(this.A04);
            c2h4A00.A00(bzpA05.A2N());
            c1gbA2N = C2H5.A0C(c41681s6, c2h4A00, c29xA0d);
        } else {
            FbUserSession fbUserSession = this.A01;
            c41681s6 = c479229a.A06;
            List list = this.A06;
            if (list != null) {
                C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
                c31881EuyA05.A2R(fbUserSession);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 16670);
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    User userA0Z = C18N.A0Z(it);
                    Name name = userA0Z.A0a;
                    if (name.A00() != null) {
                        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                        anonymousClass572.A03(((C36571hz) C273418w.A0D(c273418wA02)).A0Q(userA0Z));
                        c1083656wA0c.A03 = anonymousClass572.A00();
                        c1083656wA0c.A00 = AbstractC22358AkJ.A0B(userA0Z);
                        c1083656wA0c.A08(name.A00());
                        if (userA0Z.A0C()) {
                            String str = userA0Z.A1S;
                            if (str == null) {
                                throw AnonymousClass001.A0O();
                            }
                            strA0t = AbstractC22356AkH.A0t(c479229a, str, AbstractC165607oQ.A09(c41681s6).getString(2132024214), 2132023498);
                        } else {
                            strA0t = null;
                        }
                        c1083656wA0c.A07(strA0t);
                        c1083656wA0c.A05(this.A04);
                        String strA08 = AbstractC480029j.A08(c479229a, 2132023496);
                        c1083656wA0c.A06(AbstractC93734aB.A0y(AbstractC22770ArN.A00(new DS3(userA0Z, this, 28), this.A04, strA08, null)));
                        AbstractC22354AkF.A1V(c1083656wA0c, builder);
                    }
                }
                c31881EuyA05.A2S(C1C4.A01(builder));
                c31881EuyA05.A0K();
                c1gbA2N = c31881EuyA05.A2N();
            } else {
                c1gbA2N = null;
            }
        }
        C29Y c29y2 = C29X.A02;
        MigColorScheme migColorScheme = this.A04;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0V(C0RG.A00, new C480229l(migColorScheme.BHB()), 2), C0RG.A01, AnonymousClass001.A0K(), 2);
        C2H4 c2h4A002 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession2 = this.A01;
        String strA082 = AbstractC480029j.A08(c2h4A002, 2132023495);
        InterfaceC36401HRb interfaceC36401HRb = this.A05;
        c2h4A002.A00(new C25018Bp9(fbUserSession2, this.A03, migColorScheme, EnumC34121dP.A02, interfaceC36401HRb, strA082));
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A002, 0);
        MigColorScheme migColorScheme2 = this.A04;
        AbstractC22353AkE.A1G(c2heA0p, migColorScheme2);
        c2heA0p.A2p(migColorScheme2);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        c2heA0p.A21(anonymousClass277, enumC45451zD.sizeRes);
        c2heA0p.A21(AnonymousClass277.RIGHT, enumC45451zD.sizeRes);
        c2heA0p.A2Z();
        c2heA0p.A2V();
        c2heA0p.A2q(this.A00);
        AbstractC93744aC.A1H(c2h4A002, c2heA0p);
        return AbstractC165607oQ.A0Y(c1gbA2N, c41681s6, c2h4A002, c29xA01);
    }
}
