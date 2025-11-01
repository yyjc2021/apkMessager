package p000X;

import android.content.res.Resources;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class ITV extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40675JNs A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public ITV() {
        super("CowatchAdCountdownComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0T(C41681s6 c41681s6) {
        C38721IWk c38721IWk = (C38721IWk) AbstractC165617oR.A0K(c41681s6);
        c38721IWk.A00.postDelayed(c38721IWk.A02, 500L);
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        C38721IWk c38721IWk = (C38721IWk) AbstractC165617oR.A0K(c41681s6);
        c38721IWk.A00.removeCallbacks(c38721IWk.A02);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C38721IWk c38721IWk = (C38721IWk) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A04;
        Integer num = c38721IWk.A01;
        JYG jyg = (JYG) C1C7.A04(fbUserSession, 114754);
        if (((C40601pw) C1C7.A04(fbUserSession, 68132)).A05() || jyg.A07) {
            return null;
        }
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        C64X c64x = new C64X(resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190014), migColorScheme.Aoq());
        c64x.setAlpha(200);
        int dimensionPixelSize = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0R();
        c26uA01.A1v(AnonymousClass277.ALL, 0.0f);
        c26uA01.A1A(C01882._name_removed__res_0x7f19001a);
        c26uA01.A16(C01903.ad_bottom_gradient);
        c26uA01.A00.A05 = true;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1Q(c64x);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        int iIntValue = num.intValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j = iIntValue;
        c2heA05.A2q(c41681s6.A0Q(2132021078, AbstractC93754aD.A1a(timeUnit.toMinutes(j), timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j)))));
        c2heA05.A2U();
        c2heA05.A2o(C29T.A0A);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        c2heA05.A2g(1);
        c2heA05.A0J();
        c2heA05.A1z(AnonymousClass277.VERTICAL, C01882._name_removed__res_0x7f190008);
        c2heA05.A1L(C01882._name_removed__res_0x7f190004);
        anonymousClass273A01.A2P(c2heA05.A2N());
        anonymousClass273A01.A1y(AnonymousClass277.RIGHT, dimensionPixelSize);
        anonymousClass273A01.A1M(C01882._name_removed__res_0x7f19001b);
        anonymousClass273A01.A0H();
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38721IWk();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        int iA02;
        C38721IWk c38721IWk = (C38721IWk) abstractC64162vT;
        C40675JNs c40675JNs = this.A03;
        C167227rv c167227rv = c40675JNs.A00;
        if (c167227rv.A0I != null) {
            VideoPlayerParams videoPlayerParams = c167227rv.A0I;
            C24750yX.A0F(videoPlayerParams);
            iA02 = videoPlayerParams.A0O - c167227rv.A02();
        } else {
            iA02 = 0;
        }
        Integer numValueOf = Integer.valueOf(iA02);
        Handler handlerA09 = AnonymousClass001.A09();
        KWS kws = new KWS(handlerA09, c41681s6, c40675JNs);
        c38721IWk.A01 = numValueOf;
        c38721IWk.A02 = kws;
        c38721IWk.A00 = handlerA09;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, Integer.valueOf(this.A00), this.A02, C18N.A0g(), Integer.valueOf(this.A01)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
