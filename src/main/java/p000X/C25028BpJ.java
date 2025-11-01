package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpJ */
/* loaded from: classes6.dex */
public final class C25028BpJ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Note A02;
    public BS3 A03;
    public EB2 A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A05(InterfaceC881248q interfaceC881248q) {
        int i;
        AbstractC272018e.A05(68418);
        NoteTypeEnum noteTypeEnum = this.A02.A0C;
        NoteTypeEnum noteTypeEnum2 = NoteTypeEnum.A03;
        boolean zA1W = C18O.A1W(noteTypeEnum, noteTypeEnum2);
        FbUserSession fbUserSession = this.A00;
        if (C35791gc.A05(fbUserSession, zA1W)) {
            boolean z = noteTypeEnum == noteTypeEnum2;
            C24750yX.A0G(fbUserSession, 1);
            if (z) {
                i = 2132027018;
                if (!C18N.A1X(C1CO.A03(), 72340576556553775L)) {
                }
            }
        } else {
            i = 2132029289;
        }
        return AbstractC480029j.A08(interfaceC881248q, i);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, zA1b ? 1 : 0, jA0E);
        Integer num = C0RG.A0C;
        Boolean boolValueOf = Boolean.valueOf(zA1b);
        C29X c29xA01 = C61692qy.A01(c29xA00, num, boolValueOf, 2);
        C22663ApP c22663ApPA01 = C22663ApP.A01(this, 13);
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA01, num2, c22663ApPA01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A00);
        C53292Zf c53292Zf = AbstractC53282Ze.A0B;
        C24750yX.A0D(c53292Zf);
        BS3 bs3 = this.A03;
        String strA05 = A05(c2h4A0V);
        C29685Dwe c29685DweA01 = this.A05 ? C29685Dwe.A01(this, 15) : null;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5n;
        AbstractC22360AkL.A0x(1, 2, fbUserSession, migColorScheme, userKeyA0a);
        C24750yX.A0G(bs3, 5);
        C24818Blv c24818Blv = new C24818Blv();
        c24818Blv.A00 = fbUserSession;
        c24818Blv.A03 = migColorScheme;
        c24818Blv.A07 = userKeyA0a;
        c24818Blv.A02 = c53292Zf;
        c24818Blv.A05 = bs3;
        c24818Blv.A08 = strA05;
        c24818Blv.A09 = c29685DweA01;
        c24818Blv.A06 = null;
        c24818Blv.A04 = null;
        c24818Blv.A0A = zA1b;
        c24818Blv.A01 = enumC34131dQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24818Blv);
        String strA052 = A05(c2h4A0V);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(78.0d);
        Integer num3 = C0RG.A0Y;
        C29X c29xA002 = C61682qx.A00(null, num3, 1, jA0E);
        Integer num4 = C0RG.A0j;
        C29X c29xA0b = AbstractC22362AkN.A0b(AbstractC165637oT.A0O(C61692qy.A01(C61682qx.A00(c29xA002, num4, 1, jDoubleToRawLongBits), num3, C2GD.ABSOLUTE, 1), num4, 94.0d, zA1b ? 1 : 0), EnumC49692Gu.A05, num4, zA1b ? 1 : 0);
        C28u c28u = C28u.CENTER;
        C29X c29xA012 = C61692qy.A01(c29xA0b, num2, c28u, 1);
        if (this.A05) {
            c29xA012 = c29xA012.A00(AbstractC22360AkL.A0W(null, C22663ApP.A01(this, 12), 2));
        }
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme2 = this.A01;
        Integer num5 = C0RG.A01;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29X c29x = C81613qa.A0C;
        return AbstractC165607oQ.A0Y(new C81613qa(fbUserSession2, null, c29xA012, migColorScheme2, null, c28u, enumC49622Gn, boolValueOf, num5, strA052, new C22481AmL(strA052, this, 34), new E43(strA052, c2h4A0V, 5)), c41681s6, c2h4A0V, c29xA0Y);
    }
}
