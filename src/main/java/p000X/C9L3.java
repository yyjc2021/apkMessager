package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.9L3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9L3 extends C1H4 {
    public FbUserSession A00;
    public InterfaceC22305AjS A01;
    public MigColorScheme A02;
    public Float A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C119085j7 c119085j7A0y;
        String strA15;
        String strA12;
        C24750yX.A0G(c479229a, 0);
        InterfaceC22305AjS interfaceC22305AjS = this.A01;
        C138736ef c138736efAyI = interfaceC22305AjS.AyI();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || (strA15 = AbstractC165607oQ.A15(c119085j7A0y)) == null) {
            return null;
        }
        int iA04 = AbstractC165607oQ.A04(c119085j7A0y);
        Integer numValueOf = Integer.valueOf(iA04);
        int iA05 = AbstractC165607oQ.A05(c119085j7A0y);
        float fFloatValue = (numValueOf == null || Integer.valueOf(iA05) == null) ? 1.0f : iA05 / iA04;
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        C41681s6 c41681s6 = c479229a.A06;
        C84Z c84zA07 = C84Z.A07(c41681s6);
        FbUserSession fbUserSession = this.A00;
        c84zA07.A2P(fbUserSession);
        MigColorScheme migColorScheme = this.A02;
        c84zA07.A2Q(migColorScheme);
        C84Y c84y = c84zA07.A01;
        c84y.A09 = strA15;
        C4ZN c4znA00 = null;
        if (c118275hOAzx != null && (strA12 = c118275hOAzx.A12()) != null && strA12.hashCode() == 2041959 && strA12.equals("BLUR")) {
            c4znA00 = ((C85Z) AbstractC272018e.A05(67609)).A00();
        }
        c84y.A05 = c4znA00;
        Float f = this.A03;
        if (f != null) {
            fFloatValue = f.floatValue();
        }
        c84y.A00 = fFloatValue;
        C84Y c84yA2N = c84zA07.A2N();
        C9NT c9nt = null;
        if (C24750yX.areEqual(c118275hOAzx != null ? c118275hOAzx.A12() : null, "PILL")) {
            int intValue = c118275hOAzx != null ? c118275hOAzx.getIntValue(-2119515225) : 0;
            AO0 ao0 = new AO0(migColorScheme);
            C206269qQ c206269qQ = new C206269qQ(c41681s6);
            C2ZU c2zu = new C2ZU(EnumC34131dQ.A22);
            C2ZT c2zt = new C2ZT(C41681s6.A00(c41681s6), EnumC45771zl.SIZE_32, -1);
            C24750yX.A0G(fbUserSession, 1);
            c9nt = new C9NT();
            c9nt.A01 = fbUserSession;
            c9nt.A00 = intValue;
            c9nt.A05 = ao0;
            c9nt.A02 = c206269qQ;
            c9nt.A03 = c2zu;
            c9nt.A04 = c2zt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        C26T c26tA0a = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(c84yA2N);
        String strA122 = c118275hOAzx != null ? c118275hOAzx.A12() : null;
        C41681s6 c41681s62 = c2h4A0V.A00;
        if (C24750yX.areEqual(strA122, "BLUR")) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(C61672qw.A00(C61672qw.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A00, 100.0f, 0), C0RG.A01, 100.0f, 0), C0RG.A08, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014));
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            AbstractC165607oQ.A1Q(c2h4A0V2, AbstractC165637oT.A0X(c45761zkA0O.A09(EnumC34131dQ.A22), c2h4A0V2.A00));
            c26tA0a = AbstractC165607oQ.A0a(new C2H1(Layout.Alignment.ALIGN_CENTER, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0A, null, C29T.A03, this.A02, null, c41681s62.A0E.A0C(2132021885), null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false), c41681s62, c2h4A0V2, c29xA00);
        }
        c2h4A0V.A00(c26tA0a);
        return AbstractC165617oR.A0H(c9nt, c41681s6, c2h4A0V);
    }
}
