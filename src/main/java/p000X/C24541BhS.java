package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BhS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24541BhS extends C1H4 {
    public FbUserSession A00;
    public G8P A01;
    public BW2 A02;
    public MigColorScheme A03;
    public String A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.1GB, X.9PB] */
    /* JADX WARN: Type inference failed for: r12v10, types: [X.1GB, X.Bfq] */
    /* JADX WARN: Type inference failed for: r12v2, types: [X.9PB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [X.But, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4, types: [X.Buu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5, types: [X.Bus, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [X.1GB, X.BpH] */
    /* JADX WARN: Type inference failed for: r12v7, types: [X.1GB, X.BdA] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rHA0K;
        C25333Buv c25333Buv;
        String strName;
        C24750yX.A0G(c479229a, 0);
        BW2 bw2 = this.A02;
        Boolean bool = bw2.A05;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            int i = zBooleanValue ? -100 : 100;
            Integer num = C0RG.A0C;
            C125505vU c125505vU = new C125505vU(num, i);
            C125505vU c125505vU2 = new C125505vU(num, zBooleanValue ? 100 : -100);
            C51932Rw c51932RwA02 = AbstractC51872Rq.A02(bw2.A03.name());
            AnonymousClass488 anonymousClass488 = C2IU.A07;
            c51932RwA02.A03(anonymousClass488);
            InterfaceC89594Fw interfaceC89594Fw = AbstractC51872Rq.A02;
            c51932RwA02.A02 = interfaceC89594Fw;
            c51932RwA02.A04(c125505vU);
            CLN cln = bw2.A02;
            if (cln == null || (strName = cln.name()) == null) {
                strName = "";
            }
            C51932Rw c51932RwA022 = AbstractC51872Rq.A02(strName);
            c51932RwA022.A03(anonymousClass488);
            c51932RwA022.A02 = interfaceC89594Fw;
            c51932RwA022.A05(c125505vU2);
            c123295rHA0K = AbstractC22357AkI.A0K(c51932RwA02, c51932RwA022);
        } else {
            c123295rHA0K = null;
        }
        C2S1.A00(c479229a, c123295rHA0K);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
        C28u c28u = C28u.STRETCH;
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        BW2 bw22 = this.A02;
        switch (bw22.A03.ordinal()) {
            case 0:
                String str = this.A04;
                FbUserSession fbUserSession = this.A00;
                C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, null, EnumC51922Rv.GLOBAL, "DETAILS");
                BW2 bw23 = this.A02;
                MigColorScheme migColorScheme = this.A03;
                G8P g8p = this.A01;
                C24750yX.A0G(str, 1);
                AbstractC22363AkO.A0u(2, fbUserSession, bw23, migColorScheme, g8p);
                ?? c25026BpH = new C25026BpH();
                c25026BpH.A05 = str;
                c25026BpH.A00 = fbUserSession;
                c25026BpH.A01 = c29xA0X;
                c25026BpH.A03 = bw23;
                c25026BpH.A04 = migColorScheme;
                c25026BpH.A02 = g8p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25333Buv = c25026BpH;
                break;
            case 1:
                C25333Buv c25333Buv2 = new C25333Buv();
                C23981BWd c23981BWd = new C23981BWd(c25333Buv2, c41681s6, 0, 0);
                c23981BWd.A01 = c25333Buv2;
                c23981BWd.A00 = c41681s6;
                c23981BWd.A0Y(1.0f);
                c23981BWd.A0S();
                c23981BWd.A2C("SETTINGS");
                c23981BWd.A0D();
                C25333Buv c25333Buv3 = c23981BWd.A01;
                C24750yX.A0C(c25333Buv3);
                c25333Buv = c25333Buv3;
                break;
            case 2:
                FbUserSession fbUserSession2 = this.A00;
                C29X c29xA0X2 = AbstractC165627oS.A0X(c41681s6, null, EnumC51922Rv.GLOBAL, "FEEDBACK");
                MigColorScheme migColorScheme2 = this.A03;
                C18O.A1L(fbUserSession2, 1, migColorScheme2);
                ?? c24275BdA = new C24275BdA();
                c24275BdA.A00 = fbUserSession2;
                c24275BdA.A01 = c29xA0X2;
                c24275BdA.A02 = migColorScheme2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25333Buv = c24275BdA;
                break;
            case 3:
                FbUserSession fbUserSession3 = this.A00;
                MigColorScheme migColorScheme3 = this.A03;
                C27610CyY c27610CyY = bw22.A04;
                if (c27610CyY == null) {
                    throw AnonymousClass001.A0O();
                }
                C24750yX.A0H(fbUserSession3, 1, migColorScheme3);
                ?? c24441Bfq = new C24441Bfq();
                c24441Bfq.A00 = fbUserSession3;
                c24441Bfq.A01 = migColorScheme3;
                c24441Bfq.A02 = c27610CyY;
                c24441Bfq.A03 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25333Buv = c24441Bfq;
                break;
            case 4:
                ?? r0 = new AbstractC63432tz() { // from class: X.9PB
                    @Override // p000X.AbstractC63432tz
                    public boolean A0z(C1GB c1gb, boolean z) {
                        if (this != c1gb) {
                            return c1gb != null && getClass() == c1gb.getClass();
                        }
                        return true;
                    }

                    @Override // p000X.C1GB
                    public EnumC472725y getMountType() {
                        return EnumC472725y.VIEW;
                    }

                    @Override // p000X.C1GB
                    public boolean isPureRender() {
                        return true;
                    }

                    @Override // p000X.C1GB
                    public Object onCreateMountContent(Context context) {
                        C24750yX.A0G(context, 0);
                        C9A4 c9a4 = new C9A4(context);
                        ((C176308Kz) c9a4.A06).A0K = "ROSTER_TYPE_HALO_DRAWER";
                        c9a4.A07.A00.A08 = "ROSTER_TYPE_HALO_DRAWER";
                        return c9a4;
                    }
                };
                C23979BWb c23979BWb = new C23979BWb(r0, c41681s6, 0, 0);
                c23979BWb.A01 = r0;
                c23979BWb.A00 = c41681s6;
                c23979BWb.A0Y(1.0f);
                c23979BWb.A0S();
                c23979BWb.A2C("ROSTER");
                c23979BWb.A0D();
                ?? r12 = c23979BWb.A01;
                C24750yX.A0C(r12);
                c25333Buv = r12;
                break;
            case 5:
                C25331But c25331But = new C25331But();
                C23978BWa c23978BWa = new C23978BWa(c25331But, c41681s6, 0, 0);
                c23978BWa.A01 = c25331But;
                c23978BWa.A00 = c41681s6;
                c23978BWa.A0Y(1.0f);
                c23978BWa.A0S();
                c23978BWa.A2C("ADD_PEOPLE");
                c23978BWa.A0D();
                ?? r122 = c23978BWa.A01;
                C24750yX.A0C(r122);
                c25333Buv = r122;
                break;
            case 6:
                C25332Buu c25332Buu = new C25332Buu();
                C23980BWc c23980BWc = new C23980BWc(c25332Buu, c41681s6, 0, 0);
                c23980BWc.A01 = c25332Buu;
                c23980BWc.A00 = c41681s6;
                c23980BWc.A0Y(1.0f);
                c23980BWc.A0S();
                c23980BWc.A2C("SCREEN_SHARING");
                c23980BWc.A0D();
                ?? r123 = c23980BWc.A01;
                C24750yX.A0C(r123);
                c25333Buv = r123;
                break;
            case 7:
                C25330Bus c25330Bus = new C25330Bus();
                BWZ bwz = new BWZ(c25330Bus, c41681s6, 0, 0);
                bwz.A01 = c25330Bus;
                bwz.A00 = c41681s6;
                bwz.A0Y(1.0f);
                bwz.A0S();
                bwz.A2C("OVERREACT");
                bwz.A0D();
                ?? r124 = bwz.A01;
                C24750yX.A0C(r124);
                c25333Buv = r124;
                break;
            default:
                throw C18N.A16();
        }
        arrayListA0t.add(c25333Buv);
        C26T c26t = new C26T(c28u, c28u, null, null, null, arrayListA0t, false);
        c29xA0d.A01(c26t.A0J(), c41681s6);
        return c26t;
    }
}
