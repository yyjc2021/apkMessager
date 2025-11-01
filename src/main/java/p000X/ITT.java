package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.LigerSamplePolicy;

/* loaded from: classes8.dex */
public final class ITT extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A02;

    public ITT() {
        super("MediaSyncGrootContentRatingPluginComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0T(C41681s6 c41681s6) {
        IX3 ix3 = (IX3) AbstractC165617oR.A0K(c41681s6);
        C6J9 c6j9 = this.A01;
        InterfaceC44304KuP interfaceC44304KuP = ix3.A00;
        C4JB c4jb = ix3.A01;
        AbstractC93764aE.A0k(2, c6j9, interfaceC44304KuP, c4jb);
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0F(fbUserSession);
        JYG jyg = (JYG) AbstractC29061Hl.A06(fbUserSession, 114754);
        C40601pw c40601pw = (C40601pw) AbstractC29061Hl.A06(fbUserSession, 68132);
        jyg.A01(interfaceC44304KuP);
        c40601pw.A02(c4jb);
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        IX3 ix3 = (IX3) AbstractC165617oR.A0K(c41681s6);
        C6J9 c6j9 = this.A01;
        InterfaceC44304KuP interfaceC44304KuP = ix3.A00;
        C4JB c4jb = ix3.A01;
        AbstractC93764aE.A0k(2, c6j9, interfaceC44304KuP, c4jb);
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0F(fbUserSession);
        JYG jyg = (JYG) AbstractC29061Hl.A06(fbUserSession, 114754);
        C40601pw c40601pw = (C40601pw) AbstractC29061Hl.A06(fbUserSession, 68132);
        jyg.A02(interfaceC44304KuP);
        c40601pw.A03(c4jb);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IX3 ix3 = (IX3) AbstractC165617oR.A0K(c41681s6);
        C6J9 c6j9 = this.A01;
        MigColorScheme migColorScheme = this.A00;
        boolean z = ix3.A05;
        boolean z2 = ix3.A06;
        Runnable runnable = ix3.A02;
        String str = ix3.A04;
        String str2 = ix3.A03;
        C18P.A1I(c6j9, migColorScheme);
        C24750yX.A0G(runnable, 5);
        C0M4 c0m4 = C273318u.A00(16396).A00;
        ((Handler) c0m4.get()).removeCallbacks(runnable);
        C26u c26uA00 = C26D.A00(c41681s6);
        if (str == null || !str.equals(c6j9.A03())) {
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22352AkD.A0U(new Object[]{c6j9}, 2), "updateState:MediaSyncGrootContentRatingPluginComponent.updateContentRating");
            }
        } else if (str2 != null && str2.length() > 0 && !z && z2) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2q(str2);
            c2heA05.A2d();
            c2heA05.A2U();
            c2heA05.A2p(migColorScheme);
            c26uA00.A2O(c2heA05);
            c26uA00.A1t(AnonymousClass277.LEFT, 16.0f);
            c26uA00.A0y(12.0f);
            ((Handler) c0m4.get()).postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        }
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IX3();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IX3 ix3 = (IX3) abstractC64162vT;
        C6J9 c6j9 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        boolean z = true;
        C24750yX.A0G(c6j9, 7);
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0F(fbUserSession);
        JYG jyg = (JYG) AbstractC29061Hl.A06(fbUserSession, 114754);
        C40601pw c40601pw = (C40601pw) AbstractC29061Hl.A06(fbUserSession, 68132);
        Object objA02 = c6j9.A02("CoWatchContentRating");
        if (!c40601pw.A05() && !jyg.A07) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        C38809IaO c38809IaO = new C38809IaO(c41681s6, jyg, c40601pw);
        C42595KDp c42595KDp = new C42595KDp(c41681s6, jyg, c40601pw);
        KSH ksh = new KSH(c41681s6);
        ix3.A05 = boolValueOf.booleanValue();
        ix3.A06 = true;
        ix3.A00 = c38809IaO;
        ix3.A01 = c42595KDp;
        ix3.A02 = ksh;
        ix3.A03 = (String) objA02;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
