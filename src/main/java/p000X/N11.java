package p000X;

import android.content.Context;
import android.view.animation.AlphaAnimation;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N11 {
    public Context A00;
    public MJ3 A01;
    public C0M4 A02;
    public C47837Mp8 A03;
    public NH0 A04;
    public C45782Lk3 A05;
    public C45783Lk4 A06;
    public LJT A07;
    public String A08;
    public boolean A09;

    public static void A00(FbUserSession fbUserSession, N11 n11) {
        C45783Lk4 c45783Lk4 = n11.A06;
        if ((c45783Lk4 != null && c45783Lk4.A0h(EnumC46630MIm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1095358963) == EnumC46630MIm.YES) || n11.A05 == null || n11.A08 == null || fbUserSession == null || !C18N.A1X(C1CO.A08(), 36325385985677649L)) {
            return;
        }
        C27257CrV c27257CrV = new C27257CrV(fbUserSession, n11, n11.A08);
        LJT ljt = n11.A07;
        C45782Lk3 c45782Lk3 = n11.A05;
        LithoView lithoView = ljt.A00;
        if (lithoView != null && c45782Lk3.A0t(2107719112) != null && c45782Lk3.A0t(-114813105) != null) {
            String strA0t = c45782Lk3.A0t(2107719112);
            String strA0t2 = c45782Lk3.A0t(-114813105);
            ImmutableList immutableListA0R = AbstractC93764aE.A0R(c45782Lk3, -1416019938);
            ImmutableList immutableListA0R2 = AbstractC93764aE.A0R(c45782Lk3, 1612235188);
            C24750yX.A0J(strA0t, strA0t2);
            C38551IPs c38551IPs = new C38551IPs();
            c38551IPs.A00 = fbUserSession;
            c38551IPs.A04 = strA0t;
            c38551IPs.A05 = strA0t2;
            c38551IPs.A02 = immutableListA0R;
            c38551IPs.A03 = immutableListA0R2;
            c38551IPs.A01 = c27257CrV;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c38551IPs);
        }
        MJ3 mj3 = n11.A01;
        if (mj3 == MJ3.SANDBOX_ONBOARDING || mj3 == MJ3.SANDBOX_NEW_GAME_NOTICE || mj3 == MJ3.NONE) {
            AnonymousClass001.A09().postDelayed(new RunnableC50010O8e(n11), 4000L);
        }
    }

    public void A01() {
        this.A09 = true;
        LJT ljt = this.A07;
        LithoView lithoView = ljt.A00;
        if (lithoView != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(100L);
            alphaAnimation.setAnimationListener(new AnimationAnimationListenerC48833Nbk(ljt, 2));
            lithoView.startAnimation(alphaAnimation);
        }
    }
}
