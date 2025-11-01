package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24785BlO extends C1H4 {
    public FbUserSession A00;
    public Cr2 A01;
    public MigColorScheme A02;
    public Integer A03;
    public List A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    /* JADX WARN: Removed duplicated region for block: B:11:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0137  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        String strA09;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        Function3 function3A03 = AbstractC76923hg.A03(c479229a, new HT6(this, 11));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A02.BHB()), 2)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        D9f d9fA0T = AbstractC22359AkK.A0T();
        MigColorScheme migColorScheme = this.A02;
        CAY cay = new CAY(null, Integer.valueOf(d9fA0T.A03(CO9.A0X, migColorScheme)), d9fA0T.A03(CO9.A0N, migColorScheme), 196, false);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132029573);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132029572);
        MigColorScheme migColorScheme2 = this.A02;
        List list = this.A04;
        if (list == null) {
            list = C17700kr.A00;
        }
        boolean zA1T = AnonymousClass001.A1T(list);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132022316);
        String strA084 = AbstractC480029j.A08(c2h4A0V, 2132022318);
        C26858Cki c26858Cki = new C26858Cki(this);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme2, 2);
        C24727BkS c24727BkS = new C24727BkS();
        c24727BkS.A00 = fbUserSession;
        c24727BkS.A02 = migColorScheme2;
        c24727BkS.A01 = c26858Cki;
        c24727BkS.A05 = strA083;
        c24727BkS.A04 = strA084;
        c24727BkS.A03 = 2;
        c24727BkS.A06 = list;
        c24727BkS.A07 = zA1T;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z2 = this.A05;
        if (z2) {
            i = 2132029568;
        } else {
            Integer num = this.A03;
            if (num != null) {
                strA09 = AbstractC480029j.A09(c2h4A0V, num, 2132029570);
                DFI dfiA01 = DFI.A01(function3A03, this, 23);
                if (z2) {
                    z = this.A03 == null;
                }
                C93934aX c93934aXA0X = AbstractC22355AkG.A0X(AbstractC22352AkD.A0M(new C25014Bp5(null, CJ9.A02, null, new BW6(c24727BkS, new BT7(dfiA01, DFI.A01(c2h4A0V, this, 24), strA09, AbstractC480029j.A08(c2h4A0V, this.A06 ? 2132022313 : 2132029569), z, true), null, cay, strA08, strA082, null, null, null, null, false, true), migColorScheme, this.A08), c2h4A0V), false);
                c93934aXA0X.A2a(false);
                c93934aXA0X.A2Z(false);
                c93934aXA0X.A0R();
                c93934aXA0X.A0T();
                MigColorScheme migColorScheme3 = this.A02;
                c93934aXA0X.A2T(migColorScheme3);
                C28261DSh.A03(c93934aXA0X, this, 121);
                c93934aXA0X.A2X("");
                if (this.A07) {
                    c93934aXA0X.A2P();
                }
                if (this.A09) {
                    int i2 = AbstractC93944aY.A00;
                    DBA dbaA02 = DBA.A02(c2h4A0V, 2132029856);
                    dbaA02.A0B(migColorScheme3);
                    dbaA02.A04 = "restore_skip";
                    DBA.A06(dbaA02, c2h4A0V, 2132029856);
                    DBA.A05(c93934aXA0X, dbaA02, this, 59);
                }
                AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
                return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
            }
            i = 2132029571;
        }
        strA09 = AbstractC480029j.A08(c2h4A0V, i);
        DFI dfiA012 = DFI.A01(function3A03, this, 23);
        if (z2) {
        }
        C93934aX c93934aXA0X2 = AbstractC22355AkG.A0X(AbstractC22352AkD.A0M(new C25014Bp5(null, CJ9.A02, null, new BW6(c24727BkS, new BT7(dfiA012, DFI.A01(c2h4A0V, this, 24), strA09, AbstractC480029j.A08(c2h4A0V, this.A06 ? 2132022313 : 2132029569), z, true), null, cay, strA08, strA082, null, null, null, null, false, true), migColorScheme, this.A08), c2h4A0V), false);
        c93934aXA0X2.A2a(false);
        c93934aXA0X2.A2Z(false);
        c93934aXA0X2.A0R();
        c93934aXA0X2.A0T();
        MigColorScheme migColorScheme32 = this.A02;
        c93934aXA0X2.A2T(migColorScheme32);
        C28261DSh.A03(c93934aXA0X2, this, 121);
        c93934aXA0X2.A2X("");
        if (this.A07) {
        }
        if (this.A09) {
        }
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X2);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}
