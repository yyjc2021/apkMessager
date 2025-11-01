package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.D0k, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27700D0k {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC63432tz A00(FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme, String str, String str2, int i) {
        EnumC112645Ps enumC112645Ps;
        AbstractC63432tz abstractC63432tzA2N;
        if (i == 1) {
            enumC112645Ps = EnumC112645Ps.A03;
        } else {
            if (i != 5) {
                EnumC112645Ps enumC112645Ps2 = i == 6 ? EnumC112645Ps.A02 : EnumC112645Ps.A03;
                C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s6);
                c24068BZpA06.A1a(C9Q5.A05(c41681s6, str));
                c24068BZpA06.A2L("");
                c24068BZpA06.A0T();
                c24068BZpA06.A2T(str2);
                AbstractC93744aC.A1E(c24068BZpA06, EnumC45451zD.A05);
                c24068BZpA06.A2R(migColorScheme);
                c24068BZpA06.A01.A05 = enumC112645Ps2;
                if (i != 4) {
                    boolean z = i != 7;
                    c24068BZpA06.A2M(z);
                    if (i == 7) {
                        c24068BZpA06.A01.A06 = EnumC94054aj.A03;
                    }
                    abstractC63432tzA2N = c24068BZpA06.A2N();
                }
                C24750yX.A0C(abstractC63432tzA2N);
                return abstractC63432tzA2N;
            }
            enumC112645Ps = EnumC112645Ps.A02;
        }
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A1a(C9Q5.A05(c41681s6, str));
        c22824AsIA05.A2L("");
        c22824AsIA05.A0T();
        c22824AsIA05.A2T(str2);
        AbstractC93744aC.A1E(c22824AsIA05, EnumC45451zD.A05);
        c22824AsIA05.A2R(migColorScheme);
        c22824AsIA05.A01.A04 = enumC112645Ps;
        c22824AsIA05.A2M(true);
        abstractC63432tzA2N = c22824AsIA05.A2N();
        C24750yX.A0C(abstractC63432tzA2N);
        return abstractC63432tzA2N;
    }

    public static final AbstractC63432tz A01(C41681s6 c41681s6, MigColorScheme migColorScheme, String str, String str2, int i) {
        AbstractC63432tz abstractC63432tzA2N;
        EnumC112645Ps enumC112645Ps = (i == 5 || i == 6) ? EnumC112645Ps.A02 : EnumC112645Ps.A03;
        if (i == 1) {
            C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
            c24067BZoA05.A2T(str2);
            c24067BZoA05.A2L("");
            c24067BZoA05.A1a(C9Q5.A05(c41681s6, str));
            c24067BZoA05.A01.A04 = enumC112645Ps;
            AbstractC22357AkI.A1C(c24067BZoA05);
            c24067BZoA05.A2R(migColorScheme);
            c24067BZoA05.A2H(true);
            c24067BZoA05.A2M(true);
            abstractC63432tzA2N = c24067BZoA05.A2N();
        } else {
            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
            c22765ArHA05.A2T(str2);
            c22765ArHA05.A2L("");
            c22765ArHA05.A1a(C9Q5.A05(c41681s6, str));
            C22766ArI c22766ArI = c22765ArHA05.A01;
            c22766ArI.A04 = enumC112645Ps;
            AbstractC22357AkI.A1C(c22765ArHA05);
            c22765ArHA05.A2R(migColorScheme);
            c22765ArHA05.A2H(true);
            c22765ArHA05.A2M((i == 4 || i == 7) ? false : true);
            if (i == 7) {
                c22766ArI.A05 = EnumC94054aj.A03;
            }
            abstractC63432tzA2N = c22765ArHA05.A2N();
        }
        C24750yX.A0C(abstractC63432tzA2N);
        return abstractC63432tzA2N;
    }
}
