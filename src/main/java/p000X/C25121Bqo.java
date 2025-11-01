package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bqo */
/* loaded from: classes6.dex */
public final class C25121Bqo extends C1H4 {
    public int A00;
    public int A01;
    public EnumC81693qi A02;
    public EnumC131656Hr A03;
    public FbUserSession A04;
    public InterfaceC875145m A05;
    public MigColorScheme A06;
    public C81443qI A07;
    public NotesAudienceControlType A08;
    public C27045Cnw A09;
    public Long A0A;
    public boolean A0B;

    public static final C27312CsS A05(InterfaceC881248q interfaceC881248q, int i, boolean z) throws Resources.NotFoundException {
        Resources resourcesA09 = AbstractC165607oQ.A09(interfaceC881248q.AgU());
        int i2 = R.plurals._name_removed__res_0x7f1200c6;
        if (z) {
            i2 = R.plurals._name_removed__res_0x7f1200c7;
        }
        Integer numValueOf = Integer.valueOf(i);
        String quantityString = resourcesA09.getQuantityString(i2, i, numValueOf);
        C24750yX.A0C(quantityString);
        C24750yX.A0G(numValueOf, 2);
        return C27312CsS.A00(quantityString, "", numValueOf, true);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvY = (C27464CvY) C2J4.A00(c479229a, C29526Du3.A00, AbstractC22352AkD.A1b(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A06;
        DBB dbbA00 = c27464CvY.A00(c41681s6, migColorScheme);
        String strA08 = AbstractC480029j.A08(c479229a, 2132029281);
        LightColorScheme.A00();
        C1087258t c1087258tA0U = AbstractC22364AkP.A0U(this.A06, strA08, "");
        ImmutableList.Builder builder = dbbA00.A03;
        builder.add((Object) c1087258tA0U);
        AbstractC272018e.A05(68418);
        C27808D5i c27808D5i = new C27808D5i();
        C27808D5i.A00(c27808D5i, this, 6);
        c27808D5i.A01 = this.A08;
        FbUserSession fbUserSession = this.A04;
        if (C18N.A1X(C1CO.A05(fbUserSession), 72340576553145875L)) {
            c27808D5i.A04(AbstractC480029j.A08(c479229a, 2132029279), AbstractC22362AkN.A0x(c41681s6.A0C, c479229a, 2132029278), NotesAudienceControlType.A06);
        }
        c27808D5i.A04(AbstractC480029j.A08(c479229a, 2132029266), AbstractC480029j.A08(c479229a, 2132029265), NotesAudienceControlType.A02);
        c27808D5i.A04(AbstractC480029j.A08(c479229a, 2132029273), AbstractC480029j.A08(c479229a, 2132029272), NotesAudienceControlType.A04);
        String strA082 = AbstractC480029j.A08(c479229a, 2132029268);
        String strA083 = AbstractC480029j.A08(c479229a, 2132029267);
        NotesAudienceControlType notesAudienceControlType = NotesAudienceControlType.A03;
        c27808D5i.A04(strA082, strA083, notesAudienceControlType);
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320077410091004L)) {
            c27808D5i.A04(AbstractC480029j.A08(c479229a, 2132029276), AbstractC480029j.A08(c479229a, 2132029275), NotesAudienceControlType.A05);
        }
        DBB.A04(c27808D5i, dbbA00);
        NotesAudienceControlType notesAudienceControlType2 = this.A08;
        if (notesAudienceControlType2 != NotesAudienceControlType.A05 && notesAudienceControlType2 != NotesAudienceControlType.A06) {
            EnumC34131dQ enumC34131dQ = AbstractC49292Ff.A00(AbstractC480329m.A00(c479229a)) ? EnumC34131dQ.A1t : EnumC34131dQ.A1u;
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
            EnumC45781zm enumC45781zm = EnumC45781zm.A0K;
            MigColorScheme migColorScheme2 = this.A06;
            C24750yX.A0G(migColorScheme2, 0);
            C1083556v c1083556vA00 = AbstractC22601AoK.A00(enumC34131dQ, enumC45771zl, enumC45781zm, migColorScheme2, "");
            DAl dAlA01 = DAl.A01();
            dAlA01.A07 = migColorScheme2;
            dAlA01.A03 = null;
            DAl.A03(dAlA01, c479229a, this.A08 == notesAudienceControlType ? 2132029267 : 2132029274);
            dAlA01.A02 = AbstractC22743Aqr.A00(AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s6), this.A01, R.plurals._name_removed__res_0x7f1200c5));
            dAlA01.A05 = c1083556vA00;
            dAlA01.A04 = new DRA(this, 15);
            InterfaceC163557ke interfaceC163557keA05 = dAlA01.A05();
            C24750yX.A0C(interfaceC163557keA05);
            builder.add((Object) interfaceC163557keA05);
        }
        FbUserSession fbUserSession2 = this.A04;
        AbstractC272018e.A05(68418);
        dbbA00.A0L(AbstractC480029j.A08(c479229a, C18N.A1X(C1CO.A0A(fbUserSession2), 36320077410680829L) ? 2132029284 : 2132029282));
        String strA084 = AbstractC480029j.A08(c479229a, 2132029297);
        LightColorScheme.A00();
        builder.add((Object) AbstractC22364AkP.A0U(this.A06, strA084, ""));
        AbstractC272018e.A05(68418);
        C27808D5i c27808D5i2 = new C27808D5i();
        C27808D5i.A00(c27808D5i2, this, 7);
        c27808D5i2.A01 = Integer.valueOf(this.A00);
        C24750yX.A0G(this.A04, 0);
        if (C1CO.A0C(36320077410091004L)) {
            c27808D5i2.A02(A05(c479229a, 72, true));
        }
        c27808D5i2.A02(A05(c479229a, 24, false));
        c27808D5i2.A02(A05(c479229a, 12, false));
        c27808D5i2.A02(A05(c479229a, 6, false));
        c27808D5i2.A02(A05(c479229a, 3, false));
        DBB.A04(c27808D5i2, dbbA00);
        C29Y c29y = C29X.A02;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0P(AbstractC165637oT.A0V(num, AbstractC165607oQ.A0f(iBHB), 2), C0RG.A01, 0), num, C22663ApP.A01(this, 0));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA085 = AbstractC480029j.A08(c2h4A0V, 2132029190);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        c93934aXA0h.A2X(strA085);
        c93934aXA0h.A2L(strA085);
        MigColorScheme migColorScheme3 = this.A06;
        c93934aXA0h.A2T(migColorScheme3);
        c93934aXA0h.A2P();
        c93934aXA0h.A2a(false);
        int i = AbstractC93944aY.A00;
        DBA dbaA02 = DBA.A02(c2h4A0V, 2132029283);
        dbaA02.A0B(migColorScheme3);
        dbaA02.A05 = this.A0B;
        DBA.A06(dbaA02, c2h4A0V, 2132029283);
        dbaA02.A0A(new DS1(this, 2));
        DBA.A04(c93934aXA0h, dbaA02);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA0h, C28260DSg.A00(this, 67));
        return DBB.A00(c41681s6, c2h4A0V, c29xA0Y, dbbA00);
    }
}
