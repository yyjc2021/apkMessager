package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25219BsW extends C1H4 {
    public final int A00;
    public final EAV A01;
    public final C22614AoY A02;
    public final C21D A03;
    public final E9V A04;
    public final MigColorScheme A05;
    public final Integer A06;
    public final FbUserSession A07;

    public C25219BsW(FbUserSession fbUserSession, EAV eav, C22614AoY c22614AoY, C21D c21d, E9V e9v, MigColorScheme migColorScheme, Integer num, int i) {
        AbstractC22363AkO.A1U(fbUserSession, c22614AoY, migColorScheme, eav);
        C18O.A1P(c21d, 5, num);
        this.A07 = fbUserSession;
        this.A02 = c22614AoY;
        this.A05 = migColorScheme;
        this.A01 = eav;
        this.A03 = c21d;
        this.A04 = e9v;
        this.A06 = num;
        this.A00 = i;
    }

    private final C5B5 A05(InterfaceC881248q interfaceC881248q) {
        String strA00 = D98.A00(AbstractC22356AkH.A08(interfaceC881248q), this.A02);
        MigColorScheme migColorScheme = this.A05;
        DS3 ds3 = new DS3(interfaceC881248q, this, 25);
        C24750yX.A0G(migColorScheme, 1);
        C5B5 c5b5 = new C5B5();
        c5b5.A02 = strA00;
        c5b5.A04 = true;
        c5b5.A01 = migColorScheme;
        c5b5.A03 = null;
        c5b5.A00 = ds3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5b5;
    }

    private final C109795Cw A06(C37601jo c37601jo) {
        C53292Zf c53292Zf;
        String str = this.A02.A04;
        if (str != null && str.length() != 0) {
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
                    MigColorScheme migColorScheme = this.A05;
                    switch (this.A06.intValue()) {
                        case 0:
                        case 2:
                        case 5:
                        case 6:
                            c53292Zf = C18N.A1X(C37601jo.A00(c37601jo), 36322985100988046L) ? AbstractC53282Ze.A0A : AbstractC53282Ze.A06;
                            C24750yX.A0F(c53292Zf);
                            break;
                        case 1:
                            c53292Zf = AbstractC26692Ci0.A01;
                            break;
                        case 3:
                        case 4:
                            c53292Zf = AbstractC53282Ze.A06;
                            C24750yX.A0D(c53292Zf);
                            break;
                        default:
                            throw C18N.A16();
                    }
                    return AbstractC157497a8.A01(uriA04, c53292Zf, enumC53302Zg, migColorScheme, "", 0);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0141  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        boolean z;
        InterfaceC165347no interfaceC165347noA05;
        InterfaceC163557ke interfaceC163557keA00;
        String strA0r;
        C24750yX.A0G(c479229a, 0);
        C22614AoY c22614AoY = this.A02;
        if (AbstractC29281Ij.A09(c22614AoY.A03)) {
            return C2H5.A0R(c479229a.A06);
        }
        C37601jo c37601jo = (C37601jo) C272118f.A01(66943);
        Integer num = this.A06;
        Integer num2 = C0RG.A00;
        if ((num == num2 || num == C0RG.A0C || num == C0RG.A0j || num == C0RG.A0u || num == C0RG.A01) && C18N.A1X(C37601jo.A00(c37601jo), 36322985100988046L)) {
            C27650CzL c27650CzL = new C27650CzL();
            c27650CzL.A00 = Long.parseLong(c22614AoY.A06);
            c27650CzL.A06(c22614AoY.A03);
            MigColorScheme migColorScheme = this.A05;
            c27650CzL.A03(migColorScheme);
            DRS drsA00 = DRS.A00(this, 105);
            DRV drv = new DRV(this, 0);
            c27650CzL.A05 = drsA00;
            c27650CzL.A06 = drv;
            c27650CzL.A02(A05(c479229a));
            E7D e7dA06 = A06(c37601jo);
            if (e7dA06 == null) {
                e7dA06 = AbstractC27822D5y.A02(EnumC34131dQ.A5w, migColorScheme, "", 0);
            }
            c27650CzL.A01(e7dA06);
            D98 d98 = D98.A00;
            c41681s6 = c479229a.A06;
            Context contextA00 = C41681s6.A00(c41681s6);
            String strA03 = d98.A03(contextA00, c22614AoY);
            if (C18N.A1X(C37601jo.A00(c37601jo), 36322985100267147L) && c22614AoY.A01 == C1CQ.CAN_REQUEST && c22614AoY.A02 != C1CQ.OUTGOING_REQUEST) {
                List list = c22614AoY.A08;
                if (!list.isEmpty()) {
                    int i = c22614AoY.A00;
                    if (i > 0) {
                        strA0r = AbstractC22360AkL.A0r(contextA00.getResources(), i, R.plurals._name_removed__res_0x7f1200e5);
                        C24750yX.A0F(strA0r);
                    } else {
                        strA0r = " ";
                    }
                    c27650CzL.A03 = new C109835Da(strA0r, list);
                }
                if (num == C0RG.A0C) {
                    if (num == C0RG.A0u) {
                    }
                    if (num == C0RG.A01) {
                    }
                    if (z) {
                    }
                    c27650CzL.A02(interfaceC165347noA05);
                    interfaceC163557keA00 = c27650CzL.A00();
                    if (interfaceC163557keA00 == null) {
                    }
                } else {
                    if (num == C0RG.A0u) {
                    }
                    if (num == C0RG.A01) {
                    }
                    if (z) {
                    }
                    c27650CzL.A02(interfaceC165347noA05);
                    interfaceC163557keA00 = c27650CzL.A00();
                    if (interfaceC163557keA00 == null) {
                    }
                }
            } else {
                c27650CzL.A05(strA03);
                if ((num == C0RG.A0C || !C18N.A1X(C37601jo.A00(c37601jo), 36322985101184655L)) && (num != num2 || this.A00 > c37601jo.A01() || !C18N.A1X(C37601jo.A00(c37601jo), 36322985101315728L))) {
                    z = num == C0RG.A0u;
                    boolean z2 = num == C0RG.A01;
                    if (z) {
                        C24750yX.A0C(contextA00);
                        interfaceC165347noA05 = AbstractC22363AkO.A0T(new DS3(c479229a, this, 27), migColorScheme, D98.A00(contextA00, c22614AoY), null);
                    } else if (z2) {
                        C24750yX.A0C(contextA00);
                        interfaceC165347noA05 = AbstractC22770ArN.A00(new DS3(c479229a, this, 26), migColorScheme, D98.A00(contextA00, c22614AoY), null);
                    } else {
                        interfaceC165347noA05 = A05(c479229a);
                    }
                    c27650CzL.A02(interfaceC165347noA05);
                    interfaceC163557keA00 = c27650CzL.A00();
                    if (interfaceC163557keA00 == null) {
                        return null;
                    }
                }
            }
        } else {
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = Long.parseLong(c22614AoY.A06);
            c1083656wA0c.A03 = A06(c37601jo);
            c1083656wA0c.A08(c22614AoY.A03);
            c1083656wA0c.A05(this.A05);
            DRS drsA002 = DRS.A00(this, 106);
            DRV drv2 = new DRV(this, 1);
            c1083656wA0c.A04 = drsA002;
            c1083656wA0c.A05 = drv2;
            AbstractC22355AkG.A1S(c1083656wA0c, A05(c479229a));
            D98 d982 = D98.A00;
            c41681s6 = c479229a.A06;
            c1083656wA0c.A07(d982.A03(C41681s6.A00(c41681s6), c22614AoY));
            interfaceC163557keA00 = c1083656wA0c.A00();
            C24750yX.A0F(interfaceC163557keA00);
        }
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(interfaceC163557keA00);
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(c58hA05, AbstractC165627oS.A0Y(null, num2, E3Z.A00(this, 38)), C0RG.A01, E3Z.A00(this, 39));
        c58hA05.A2A("pymk_vlist_row");
        return c58hA05.A2N();
    }
}
