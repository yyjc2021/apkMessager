package p000X;

import android.view.animation.PathInterpolator;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes8.dex */
public final class IQE extends C1H4 {
    public static final long A08 = AbstractC165627oS.A0E();
    public static final long A09 = AbstractC165627oS.A0D();
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C29X A04;
    public MigColorScheme A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        long j;
        C44301x5 c44301x5;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43495KgO.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43494KgN.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C43493KgM.A00);
        C0Es c0Es = C0Es.A00;
        AbstractC51102Nw.A00(c479229a, new C36497HVq(c2jgA00, this, (InterfaceC09350Kg) null, 7), new Object[]{c0Es});
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            return null;
        }
        PathInterpolator pathInterpolator = new PathInterpolator(0.8f, -0.4f, 0.3f, 1.0f);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C2S0 c2s0 = new C2S0(pathInterpolator, 800);
        Object objA00 = C2J4.A00(c479229a, HUP.A00(c479229a, this, 2), new Object[]{this.A05});
        int i = this.A00;
        if ((i == -1 || this.A01 <= i) && !AbstractC165627oS.A1Y(c2jgA002)) {
            z = true;
            if (this.A07) {
                z = false;
                j = A09;
            } else {
                AbstractC22355AkG.A1W(((C2O8) C272118f.A01(67326)).A00, true);
                j = A08;
            }
        }
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, new C29110DnJ(11, j, this, c479229a), new Object[]{AbstractC22352AkD.A0f(j)});
        C1GB c1gb2 = (C1GB) C2J4.A00(c479229a, HUP.A00(c479229a, this, 3), new Object[0]);
        if (z) {
            c44301x5 = new C44301x5();
            c1gb2.measure(c479229a.A06, 0, 0, c44301x5);
        } else {
            c44301x5 = null;
        }
        AbstractC51102Nw.A00(c479229a, new C22797Arp(this, c2jgA003, c44301x5, c2jgA002, null, 7, z), new Object[]{c0Es});
        C2S1.A01(c479229a, new C22394Aku(48, c2s0, this, c2jgA002), new Object[]{c2jgA002.A00()});
        C41681s6 c41681s6 = c479229a.A06;
        int i2 = C01882._name_removed__res_0x7f190008;
        if (z) {
            i2 = 2132344837;
        }
        long jA05 = AbstractC480029j.A05(new C479229a(c41681s6), i2);
        long jA052 = AbstractC480029j.A05(new C479229a(c41681s6), C01882._name_removed__res_0x7f190008);
        C29X c29x = this.A04;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A00, objA00, 2);
        C29X c29xA00 = C29X.A02;
        if (c29x == c29xA00) {
            c29x = null;
        }
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, AbstractC165637oT.A0L(AbstractC165607oQ.A0d(c29x, c61692qyA0t), AbstractC165607oQ.A0r(0, jA05), 0, jA052), EnumC51922Rv.LOCAL, AbstractC22351AkC.A00(342));
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb, c41681s6);
        if (z) {
            c2h4A0O.A00(c1gb2);
        }
        AnonymousClass271 anonymousClass271A0c = C2H5.A0c(c41681s6, c2h4A0O, c29xA0X);
        C2H6 c2h6 = (C2H6) c2jgA003.A00();
        if (c2h6 != null) {
            c29xA00 = C61682qx.A00(null, C0RG.A1G, 0, c2h6.A00);
        }
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A0C, 0.0f, 1);
        if (c29xA00 == c29xA00) {
            c29xA00 = null;
        }
        return C2H5.A0c(c41681s6, AbstractC22360AkL.A0O(anonymousClass271A0c, c41681s6), AbstractC165607oQ.A0d(c29xA00, c61672qwA0q));
    }
}
