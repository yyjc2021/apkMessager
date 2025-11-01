package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;

/* loaded from: classes8.dex */
public final class KIJ implements InterfaceC879347t {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ZeroInterstitialEligibilityManager A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public KIJ(FbUserSession fbUserSession, ZeroInterstitialEligibilityManager zeroInterstitialEligibilityManager, String str, String str2) {
        this.A01 = zeroInterstitialEligibilityManager;
        this.A00 = fbUserSession;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.InterfaceC879347t
    public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
        String str2 = ZeroInterstitialEligibilityManager.A0J;
        th.getMessage();
        AbstractC36440HSv.A13(this.A01.A05, this);
    }

    @Override // p000X.InterfaceC879347t
    public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) {
        String str3 = ZeroInterstitialEligibilityManager.A0J;
        try {
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession.equals(fbUserSession2)) {
                ZeroInterstitialEligibilityManager zeroInterstitialEligibilityManager = this.A01;
                JXG jxg = (JXG) zeroInterstitialEligibilityManager.A0B.get();
                Context contextA00 = FbInjector.A00();
                String str4 = this.A02;
                C0M4 c0m4 = zeroInterstitialEligibilityManager.A06;
                jxg.A00(contextA00, fbUserSession2, str4, C36881iW.A04(c0m4), C18N.A0b(c0m4).A0G(C36881iW.A02(), ""), C18N.A0b(c0m4).A0C(AbstractC41861sQ.A00()), this.A03);
            }
        } finally {
            AbstractC36440HSv.A13(this.A01.A05, this);
        }
    }
}
