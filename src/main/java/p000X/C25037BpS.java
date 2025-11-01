package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.HashMap;

/* renamed from: X.BpS */
/* loaded from: classes6.dex */
public final class C25037BpS extends C1H4 {
    public static final HashMap A06;
    public static final CLH[] A07;
    public static final CLH[] A08;
    public static final long A09 = Double.doubleToRawLongBits(60.0d);
    public FbUserSession A00;
    public C23364B5k A01;
    public CLH A02;
    public CLH A03;
    public MigColorScheme A04;
    public boolean A05;

    static {
        CLH clh = CLH.A04;
        CLH clh2 = CLH.A03;
        CLH clh3 = CLH.A06;
        A08 = new CLH[]{clh, clh2, clh3};
        CLH clh4 = CLH.A05;
        CLH clh5 = CLH.A02;
        A07 = new CLH[]{clh2, clh4, clh5};
        A06 = C05A.A03(C18O.A0y(clh, 2132022379), C18O.A0y(clh2, 2132022378), C18O.A0y(clh3, 2132022381), C18O.A0y(clh4, 2132022380), C18O.A0y(clh5, 2132022377));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        boolean z;
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(C0RG.A00, this.A04.AlR()));
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        int i2 = 0;
        do {
            C29X c29xA0L = AbstractC22362AkN.A0L(null, AbstractC22353AkE.A02(), zA1b ? 1 : 0);
            c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            CLH clh = (this.A05 ? A08 : A07)[i2];
            FbUserSession fbUserSession = this.A00;
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C24059BZg c24059BZgA05 = C25400Bw0.A05(c41681s63);
            c24059BZgA05.A2P(fbUserSession);
            c24059BZgA05.A27(clh.toString());
            CLH clh2 = this.A02;
            boolean z2 = true;
            if (clh2 == null ? this.A03 != clh : clh != clh2) {
                z2 = false;
            }
            c24059BZgA05.A01.A03 = Boolean.valueOf(z2);
            c24059BZgA05.A2Q(this.A04);
            c24059BZgA05.A2M(true);
            AbstractC165617oR.A1L(c24059BZgA05, new C29969E3k(3, clh, this));
            C25400Bw0 c25400Bw0A2N = c24059BZgA05.A2N();
            C24750yX.A0C(c25400Bw0A2N);
            C2HE c2heA0e = AbstractC22353AkE.A0e(c25400Bw0A2N, c41681s63, c2h4A0V2, zA1b ? 1 : 0);
            c2heA0e.A2p(this.A04);
            Object obj = A06.get(clh);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC165607oQ.A1S(c2heA0e, c2h4A0V2, AnonymousClass001.A01(obj));
            c2heA0e.A2U();
            c2heA0e.A2c();
            AbstractC165617oR.A1J(c2heA0e, EnumC45451zD.A03, AnonymousClass277.LEFT);
            AbstractC165627oS.A1H(c2heA0e.A2N(), c41681s6, c2h4A0V2, c2h4A0V, c29xA0L);
            i2++;
        } while (i2 < 3);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, A09);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        if (this.A03 == CLH.A07) {
            z = true;
            i = 2132022375;
            if (this.A02 != null) {
                z = false;
                i = 2132022376;
            }
        }
        AbstractC165627oS.A1I(new C25098BqR(null, C29V.A0B, new DS2(3, this, z), EnumC94054aj.A02, this.A04, AbstractC480029j.A08(c2h4A0V3, i), null, null, null, true), c41681s6, c2h4A0V3, c2h4A0V, c29xA00);
        return C2H5.A0F(c41681s62, c2h4A0V, c29xA0d);
    }
}
