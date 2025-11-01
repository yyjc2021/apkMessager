package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BqX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25104BqX extends C1H4 {
    public EnumC131656Hr A00;
    public FbUserSession A01;
    public C273418w A02;
    public C27648CzJ A03;
    public C23906BQj A04;
    public MigColorScheme A05;
    public User A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    private final void A05(EnumC81693qi enumC81693qi) {
        ((C22583Ao2) AbstractC272018e.A05(82505)).A01(enumC81693qi, this.A00, C2KO.A0K, this.A07, AbstractC22358AkJ.A0B(this.A06));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02b4  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA08;
        EnumC34141dR enumC34141dR;
        String strA082;
        DFJ dfjA01;
        BTB btb;
        FbUserSession fbUserSession;
        int i;
        C23906BQj c23906BQj;
        String str;
        String str2;
        CVD c05;
        String str3;
        int iOrdinal;
        String str4;
        int i2;
        int i3;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22590Ao9(this, 29));
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29417DsI.A00);
        int iAeB = this.A05.AeB();
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC50172Iv.A05(AbstractC165627oS.A04(c41681s6.A0C), iAeB), 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A05;
        C273418w.A0G(this.A02);
        if (C27746D2h.A00(this.A01) || (iOrdinal = ((C1CQ) c2jgA00.A00()).ordinal()) == 2 || iOrdinal == 0 || iOrdinal == 1) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int iOrdinal2 = ((C1CQ) c2jgA00.A00()).ordinal();
            if (iOrdinal2 == 2) {
                strA08 = AbstractC480029j.A08(c2h4A0V, 2132020887);
                enumC34141dR = EnumC34141dR.A1g;
                strA082 = AbstractC480029j.A08(c2h4A0V, 2132020887);
                dfjA01 = DFJ.A01(c2jgA00, c2jgA0T, this, 30);
            } else if (iOrdinal2 == 3) {
                strA08 = AbstractC480029j.A08(c2h4A0V, 2132020888);
                enumC34141dR = EnumC34141dR.A1g;
                strA082 = AbstractC480029j.A08(c2h4A0V, 2132020888);
                dfjA01 = DFJ.A01(c2jgA00, c2jgA0T, this, 32);
            } else if (iOrdinal2 != 4) {
                if (iOrdinal2 == 5) {
                    btb = new BTB(DFJ.A01(c2jgA00, c2jgA0T, this, 33), EnumC34141dR.A1f, null, AbstractC480029j.A08(c2h4A0V, 2132020885), AbstractC480029j.A08(c2h4A0V, 2132020885), 16, AbstractC165627oS.A1Y(c2jgA0T));
                    arrayListA0t.add(btb);
                    C1CQ c1cq = this.A06.A0e;
                    C24750yX.A0C(c1cq);
                    int iOrdinal3 = c1cq.ordinal();
                    A05(iOrdinal3 == 3 ? iOrdinal3 != 4 ? iOrdinal3 != 5 ? EnumC81693qi.A0v : EnumC81693qi.A05 : EnumC81693qi.A0O : EnumC81693qi.A0U);
                }
                C273418w.A0G(this.A02);
                fbUserSession = this.A01;
                if (C27746D2h.A00(fbUserSession)) {
                    arrayListA0t.add(new BTB(DFH.A01(this, 70), EnumC34141dR.A0A, null, AbstractC480029j.A08(c2h4A0V, 2132020881), AbstractC480029j.A08(c2h4A0V, 2132020881), 48, false));
                    A05(EnumC81693qi.A1Q);
                }
                i = 0;
                arrayListA0t.add(new BTB(DFH.A01(this, 71), EnumC34141dR.A2G, null, AbstractC480029j.A08(c2h4A0V, 2132020889), AbstractC480029j.A08(c2h4A0V, 2132020889), 48, false));
                A05(EnumC81693qi.A1D);
                if (this.A08) {
                    C273418w.A0G(this.A02);
                    if (!C27746D2h.A00(fbUserSession)) {
                        arrayListA0t.add(new BTB(DFH.A01(this, 72), EnumC34141dR.A2h, null, AbstractC480029j.A08(c2h4A0V, 2132020878), AbstractC480029j.A08(c2h4A0V, 2132020878), 48, false));
                        A05(EnumC81693qi.A0H);
                    }
                }
                if (this.A09) {
                    C273418w.A0G(this.A02);
                    if (!C27746D2h.A00(fbUserSession)) {
                        arrayListA0t.add(new BTB(DFH.A01(this, 73), EnumC34141dR.A0i, null, AbstractC480029j.A08(c2h4A0V, 2132020890), AbstractC480029j.A08(c2h4A0V, 2132020890), 48, false));
                        A05(EnumC81693qi.A20);
                    }
                }
                c23906BQj = this.A04;
                str = c23906BQj == null ? c23906BQj.A05 : null;
                str2 = "";
                if (str == null) {
                    str = "";
                }
                if (c23906BQj != null && (str3 = c23906BQj.A06) != null) {
                    str2 = str3;
                }
                c05 = new C05(EnumC25883CId.A03, AnonymousClass001.A0K(), str, str2, null, arrayListA0t);
            } else {
                strA08 = AbstractC480029j.A08(c2h4A0V, 2132020886);
                enumC34141dR = EnumC34141dR.A1d;
                strA082 = AbstractC480029j.A08(c2h4A0V, 2132020886);
                dfjA01 = DFJ.A01(c2jgA00, c2jgA0T, this, 31);
            }
            btb = new BTB(dfjA01, enumC34141dR, null, strA08, strA082, 16, AbstractC165627oS.A1Y(c2jgA0T));
            arrayListA0t.add(btb);
            C1CQ c1cq2 = this.A06.A0e;
            C24750yX.A0C(c1cq2);
            int iOrdinal32 = c1cq2.ordinal();
            A05(iOrdinal32 == 3 ? iOrdinal32 != 4 ? iOrdinal32 != 5 ? EnumC81693qi.A0v : EnumC81693qi.A05 : EnumC81693qi.A0O : EnumC81693qi.A0U);
            C273418w.A0G(this.A02);
            fbUserSession = this.A01;
            if (C27746D2h.A00(fbUserSession)) {
            }
            i = 0;
            arrayListA0t.add(new BTB(DFH.A01(this, 71), EnumC34141dR.A2G, null, AbstractC480029j.A08(c2h4A0V, 2132020889), AbstractC480029j.A08(c2h4A0V, 2132020889), 48, false));
            A05(EnumC81693qi.A1D);
            if (this.A08) {
            }
            if (this.A09) {
            }
            c23906BQj = this.A04;
            if (c23906BQj == null) {
            }
            str2 = "";
            if (str == null) {
            }
            if (c23906BQj != null) {
                str2 = str3;
            }
            c05 = new C05(EnumC25883CId.A03, AnonymousClass001.A0K(), str, str2, null, arrayListA0t);
        } else {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            User user = this.A06;
            if (!user.A05) {
                int iOrdinal4 = ((C1CQ) c2jgA00.A00()).ordinal();
                if (iOrdinal4 != 3) {
                    i2 = 2132023762;
                    if (iOrdinal4 != 4) {
                        i2 = 2132020885;
                    }
                } else {
                    i2 = 2132023763;
                }
                String strA083 = AbstractC480029j.A08(c2h4A0V, i2);
                EnumC34141dR enumC34141dR2 = EnumC34141dR.A1v;
                int iOrdinal5 = ((C1CQ) c2jgA00.A00()).ordinal();
                if (iOrdinal5 != 3) {
                    i3 = 2132023762;
                    if (iOrdinal5 != 4) {
                        i3 = 2132020885;
                    }
                } else {
                    i3 = 2132023763;
                }
                arrayListA0t2.add(new BTB(DFJ.A01(c2jgA00, c2jgA0T, this, 29), enumC34141dR2, C0RG.A0C, strA083, AbstractC480029j.A08(c2h4A0V, i3), AbstractC165627oS.A1Y(c2jgA0T)));
                C1CQ c1cq3 = user.A0e;
                C24750yX.A0C(c1cq3);
                int iOrdinal6 = c1cq3.ordinal();
                A05(iOrdinal6 != 3 ? iOrdinal6 != 4 ? iOrdinal6 != 5 ? EnumC81693qi.A0v : EnumC81693qi.A05 : EnumC81693qi.A0O : EnumC81693qi.A0U);
            }
            i = 0;
            arrayListA0t2.add(new BTB(DFH.A01(this, 74), EnumC34141dR.A1v, C0RG.A01, AbstractC480029j.A08(c2h4A0V, 2132020889), AbstractC480029j.A08(c2h4A0V, 2132020889), 32, false));
            A05(EnumC81693qi.A1D);
            C23906BQj c23906BQj2 = this.A04;
            String str5 = c23906BQj2 != null ? c23906BQj2.A05 : null;
            String str6 = "";
            if (str5 == null) {
                str5 = "";
            }
            if (c23906BQj2 != null && (str4 = c23906BQj2.A06) != null) {
                str6 = str4;
            }
            EnumC25883CId enumC25883CId = EnumC25883CId.A03;
            c05 = new C04();
            c05.A05 = str5;
            c05.A03 = str6;
            c05.A04 = null;
            c05.A02 = null;
            c05.A06 = arrayListA0t2;
            c05.A01 = true;
            c05.A00 = enumC25883CId;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (arrayListA0t2.isEmpty() || arrayListA0t2.size() > 2) {
                throw AnonymousClass001.A0P("Primary buttons list should not be empty and can have at most 2 items");
            }
        }
        BTP btp = new BTP(DFH.A01(this, 75), EnumC34141dR.A15, AbstractC480029j.A08(c2h4A0V, 2132020897));
        C03 c03 = new C03();
        c03.A01 = btp;
        c03.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = i;
        return AbstractC165607oQ.A0Z(new C25210BsN(c03, c05, migColorScheme), c41681s6, c2h4A0V, c29xA0d);
    }
}
