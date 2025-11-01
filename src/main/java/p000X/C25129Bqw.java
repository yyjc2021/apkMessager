package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25129Bqw extends C1H4 {
    public int A00;
    public C0X0 A01;
    public AbstractC89334Eq A02;
    public FbUserSession A03;
    public BTN A04;
    public BTN A05;
    public C120855mo A06;
    public EAV A07;
    public C21D A08;
    public C27786D4d A09;
    public C26910ClZ A0A;
    public C26911Cla A0B;
    public MigColorScheme A0C;

    public static final boolean A05(C25129Bqw c25129Bqw) {
        return AbstractC22352AkD.A02(c25129Bqw.A04.A00) <= 0 && !AbstractC165607oQ.A1b((ImmutableList) c25129Bqw.A05.A00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C873844v c873844v;
        C45251ym c45251ym;
        C45251ym c45251ym2;
        C24750yX.A0G(c479229a, 0);
        C873844v c873844v2 = this.A06.A00;
        if ((c873844v2 == null || (c45251ym2 = c873844v2.A01) == null || !c45251ym2.A0E) && A05(this) && (this.A04.A01 || this.A05.A01)) {
            FbUserSession fbUserSession = this.A03;
            MigColorScheme migColorScheme = this.A0C;
            C18P.A1I(fbUserSession, migColorScheme);
            C24109BaU c24109BaU = new C24109BaU();
            c24109BaU.A00 = fbUserSession;
            c24109BaU.A01 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c24109BaU;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (A05(this)) {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A01, 1, AbstractC165617oR.A04());
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            FbUserSession fbUserSession2 = this.A03;
            MigColorScheme migColorScheme2 = this.A0C;
            C24750yX.A0H(fbUserSession2, 1, migColorScheme2);
            C24110BaV c24110BaV = new C24110BaV();
            c24110BaV.A00 = fbUserSession2;
            c24110BaV.A01 = migColorScheme2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22358AkJ.A1C(c24110BaV, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        }
        FbUserSession fbUserSession3 = this.A03;
        MigColorScheme migColorScheme3 = this.A0C;
        int iAeB = migColorScheme3.AeB();
        int iAWt = migColorScheme3.AWt();
        C120855mo c120855mo = this.A06;
        C29Y c29y2 = C29X.A02;
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        AbstractC89334Eq abstractC89334Eq = this.A02;
        C27096Con c27096Con = new C27096Con(new C29102DnB(this, 41), 0);
        C43621vt c43621vt = new C43621vt();
        Integer numValueOf = Integer.valueOf(iAeB);
        Integer numValueOf2 = Integer.valueOf(iAWt);
        C29102DnB c29102DnB = new C29102DnB(this, 42);
        E54 e54 = new E54(this, 1);
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s63 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s63.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s63);
        Iterator itA10 = AbstractC22353AkE.A10(this.A04.A00);
        int iA02 = 0;
        while (itA10.hasNext()) {
            iA02 += AbstractC22352AkD.A02(((BTS) itA10.next()).A00);
        }
        if (iA02 >= this.A00 && this.A09.A01()) {
            MigColorScheme migColorScheme4 = this.A0C;
            C29102DnB c29102DnB2 = new C29102DnB(this, 43);
            C29102DnB c29102DnB3 = new C29102DnB(this, 44);
            C24750yX.A0H(fbUserSession3, 1, migColorScheme4);
            C24376Ben c24376Ben = new C24376Ben();
            c24376Ben.A00 = fbUserSession3;
            c24376Ben.A01 = migColorScheme4;
            c24376Ben.A03 = c29102DnB2;
            c24376Ben.A02 = c29102DnB3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24376Ben, anonymousClass655A0Y, -1L, false);
        }
        if (AbstractC22352AkD.A02(this.A04.A00) > 0 || !AbstractC165607oQ.A1b((ImmutableList) this.A05.A00)) {
            C0CN c0cn = new C0CN();
            Iterator itA102 = AbstractC22353AkE.A10(this.A04.A00);
            while (itA102.hasNext()) {
                BTS bts = (BTS) itA102.next();
                EnumC25962CLi enumC25962CLi = (EnumC25962CLi) bts.A01;
                Iterable iterable = (Iterable) bts.A00;
                long j = enumC25962CLi.f1146id;
                FbUserSession fbUserSession4 = this.A03;
                MigColorScheme migColorScheme5 = this.A0C;
                C24750yX.A0H(fbUserSession4, 1, migColorScheme5);
                C24241Bcc c24241Bcc = new C24241Bcc();
                c24241Bcc.A00 = fbUserSession4;
                c24241Bcc.A02 = migColorScheme5;
                c24241Bcc.A01 = enumC25962CLi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass655.A00(c24241Bcc, anonymousClass655A0Y, Long.valueOf(j), false);
                AnonymousClass655.A02(anonymousClass655A0Y, iterable, C29879Dzy.A00, new C22608AoS(17, enumC25962CLi, this, c0cn));
            }
        } else {
            FbUserSession fbUserSession5 = this.A03;
            MigColorScheme migColorScheme6 = this.A0C;
            C24750yX.A0H(fbUserSession5, 1, migColorScheme6);
            C24110BaV c24110BaV2 = new C24110BaV();
            c24110BaV2.A00 = fbUserSession5;
            c24110BaV2.A01 = migColorScheme6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24110BaV2, anonymousClass655A0Y, null, false);
        }
        AbstractCollection abstractCollection = (AbstractCollection) this.A05.A00;
        if (!abstractCollection.isEmpty()) {
            C22833AsR c22833AsRA0V = AbstractC22359AkK.A0V();
            Iterator itA103 = AbstractC22353AkE.A10(this.A04.A00);
            int iA022 = 0;
            while (itA103.hasNext()) {
                iA022 += AbstractC22352AkD.A02(((BTS) itA103.next()).A00);
            }
            long j2 = iA022 + 1;
            long size = abstractCollection.size();
            FbUserSession fbUserSession6 = this.A03;
            MigColorScheme migColorScheme7 = this.A0C;
            C0X0 c0x0 = this.A01;
            C21D c21d = this.A08;
            C18Q.A0J(1, fbUserSession6, migColorScheme7, c0x0, c21d);
            C24750yX.A0G(c22833AsRA0V, 5);
            C24677Bje c24677Bje = new C24677Bje();
            c24677Bje.A03 = fbUserSession6;
            c24677Bje.A06 = migColorScheme7;
            c24677Bje.A02 = c0x0;
            c24677Bje.A05 = c21d;
            c24677Bje.A04 = c22833AsRA0V;
            c24677Bje.A00 = j2;
            c24677Bje.A01 = size;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24677Bje, anonymousClass655A0Y, null, false);
            AnonymousClass655.A02(anonymousClass655A0Y, abstractCollection, C29880Dzz.A00, new C22476AmG(44, this, new C0CN()));
        }
        if ((this.A04.A01 || this.A05.A01) && ((c873844v = c120855mo.A00) == null || (c45251ym = c873844v.A01) == null || !c45251ym.A0E)) {
            C24082Ba3 c24082Ba3 = new C24082Ba3();
            c24082Ba3.A00 = migColorScheme3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24082Ba3, anonymousClass655A0Y, null, false);
        }
        return AbstractC165617oR.A0H(new C120995n2(c43621vt, null, null, abstractC89334Eq, null, c29xA002, null, AnonymousClass657.A06(c41681s63, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, c120855mo, c27096Con, null, null, null, null, null, null, null, null, null, numValueOf, numValueOf2, null, c29102DnB, null, null, e54, true, true, true, true, true, false, false), c41681s6, c2h4A0V);
    }
}
