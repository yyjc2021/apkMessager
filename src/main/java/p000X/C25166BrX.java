package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BrX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25166BrX extends C1H4 {
    public FbUserSession A00;
    public EAB A01;
    public MigColorScheme A02;
    public Integer A03;
    public boolean A04;
    public boolean A05;

    private final C25014Bp5 A05(InterfaceC881248q interfaceC881248q) {
        int i;
        AbstractC26053CPw abstractC26053CPwA00;
        List listA0w;
        switch (this.A03.intValue()) {
            case 0:
            case 1:
            case 2:
            case 5:
                i = 2132023483;
                break;
            case 3:
                i = 2132023481;
                break;
            case 4:
                i = 2132023477;
                break;
            case 6:
                i = 2132023482;
                break;
            default:
                throw C18N.A16();
        }
        String strA08 = AbstractC480029j.A08(interfaceC881248q, i);
        switch (this.A03.intValue()) {
            case 0:
            case 1:
            case 3:
            case 5:
                abstractC26053CPwA00 = CAZ.A00(COA.A0K, null);
                break;
            case 2:
            case 4:
            case 6:
                D9f d9fA0T = AbstractC22359AkK.A0T();
                MigColorScheme migColorScheme = this.A02;
                int iA03 = d9fA0T.A03(CO9.A0O, migColorScheme);
                abstractC26053CPwA00 = new CAY(null, Integer.valueOf(iA03), d9fA0T.A03(CO9.A0N, migColorScheme), 250, false);
                break;
            default:
                throw C18N.A16();
        }
        switch (this.A03.intValue()) {
            case 0:
            case 3:
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A59;
                String strA082 = AbstractC480029j.A08(interfaceC881248q, 2132023479);
                C29V c29v = C29V.A09;
                C29T c29t = C29T.A0D;
                listA0w = AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A4n, c29v, c29t, AbstractC480029j.A08(interfaceC881248q, 2132023480)));
                break;
            case 1:
            case 2:
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A24;
                String strA083 = AbstractC480029j.A08(interfaceC881248q, 2132023471);
                String strA084 = AbstractC480029j.A08(interfaceC881248q, 2132023470);
                C29V c29v2 = C29V.A09;
                C29T c29t2 = C29T.A0D;
                listA0w = AbstractC22355AkG.A0w(new BSR(enumC34131dQ2, c29v2, c29t2, strA083, strA084, null), new BSR(EnumC34131dQ.A2q, c29v2, c29t2, AbstractC480029j.A08(interfaceC881248q, 2132023473), AbstractC480029j.A08(interfaceC881248q, 2132023472), null));
                break;
            case 4:
            case 5:
            case 6:
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A6G;
                String strA085 = AbstractC480029j.A08(interfaceC881248q, 2132023475);
                String strA086 = AbstractC480029j.A08(interfaceC881248q, 2132023474);
                C29V c29v3 = C29V.A09;
                C29T c29t3 = C29T.A0D;
                listA0w = AbstractC22355AkG.A0w(new BSR(enumC34131dQ3, c29v3, c29t3, strA085, strA086, null), new BSR(EnumC34131dQ.A24, c29v3, c29t3, AbstractC480029j.A08(interfaceC881248q, 2132023476), AbstractC480029j.A08(interfaceC881248q, 2132023478), null));
                break;
            default:
                throw C18N.A16();
        }
        return new C25014Bp5(null, CJ9.A02, null, new BW6(null, BT7.A00(DFG.A00(this, 141), AbstractC480029j.A08(interfaceC881248q, 2132029420), AbstractC480029j.A08(interfaceC881248q, 2132023087), this, 142), null, abstractC26053CPwA00, strA08, null, null, null, null, listA0w, false, true), this.A02, this.A04);
    }

    private final C93914aV A06(InterfaceC881248q interfaceC881248q) {
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(interfaceC881248q.AgU(), false);
        AbstractC22361AkM.A1O(this.A02, c93934aXA0X, false);
        C28261DSh.A03(c93934aXA0X, this, 119);
        c93934aXA0X.A2U(EnumC34121dP.A06);
        if (this.A05) {
            int i = AbstractC93944aY.A00;
            DBA dbaA02 = DBA.A02(interfaceC881248q, 2132023080);
            dbaA02.A0B(this.A02);
            dbaA02.A04 = "TAG_RESTORE_SKIP";
            DBA.A06(dbaA02, interfaceC881248q, 2132023080);
            DBA.A05(c93934aXA0X, dbaA02, this, 57);
        }
        Integer num = this.A03;
        if (num == C0RG.A0C || num == C0RG.A0Y || num == C0RG.A0u) {
            c93934aXA0X.A2Z(false);
            c93934aXA0X.A0R();
            c93934aXA0X.A0H();
        }
        return c93934aXA0X.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA06;
        AbstractC22356AkH.A1R(c479229a);
        C29X c29xA0F = AbstractC22362AkN.A0F(AbstractC22355AkG.A0L(AbstractC22362AkN.A0m(this.A02)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num = this.A03;
        if (num == C0RG.A0C || num == C0RG.A0Y || num == C0RG.A0u) {
            c2h4A0V.A00(A05(c2h4A0V));
            c1gbA06 = A06(c2h4A0V);
        } else {
            c2h4A0V.A00(A06(c2h4A0V));
            c1gbA06 = A05(c2h4A0V);
        }
        return AbstractC165607oQ.A0Y(c1gbA06, c41681s6, c2h4A0V, c29xA0F);
    }
}
