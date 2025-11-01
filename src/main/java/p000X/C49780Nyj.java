package p000X;

import android.os.Bundle;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;

/* renamed from: X.Nyj */
/* loaded from: classes9.dex */
public final class C49780Nyj implements EB9 {
    public final /* synthetic */ QuicksilverWebViewActivity A00;

    public C49780Nyj(QuicksilverWebViewActivity quicksilverWebViewActivity) {
        this.A00 = quicksilverWebViewActivity;
    }

    @Override // p000X.EB9
    public void BpP() {
    }

    @Override // p000X.EB9
    public void Bvx() {
        QuicksilverWebViewActivity quicksilverWebViewActivity = this.A00;
        NzB nzB = quicksilverWebViewActivity.A06;
        if (nzB != null) {
            nzB.A09(null, WebViewToServiceMessageEnum.A06);
        }
        String str = quicksilverWebViewActivity.A08;
        if (str == null) {
            C24750yX.A0O("confirmCloseMessage");
            throw C0RU.createAndThrow();
        }
        QuicksilverWebViewActivity.A00(quicksilverWebViewActivity, str);
    }

    @Override // p000X.EB9
    public void BwL() {
        QuicksilverWebViewActivity quicksilverWebViewActivity = this.A00;
        if (quicksilverWebViewActivity.A06 != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("promiseID", "communityHudPromiseId");
            bundleA0G.putString("request", "community_hud");
            NzB nzB = quicksilverWebViewActivity.A06;
            if (nzB != null) {
                nzB.A09(bundleA0G, WebViewToServiceMessageEnum.A0w);
            }
        }
    }

    @Override // p000X.EB9
    public void ByL() {
    }

    @Override // p000X.EB9
    public void CA6() {
    }

    @Override // p000X.EB9
    public void CFX() {
    }

    @Override // p000X.EB9
    public void CNl() {
    }

    @Override // p000X.EB9
    public void CNm() {
    }

    @Override // p000X.EB9
    public void CNn() {
        QuicksilverWebViewActivity quicksilverWebViewActivity = this.A00;
        NzB nzB = quicksilverWebViewActivity.A06;
        if (nzB != null) {
            nzB.A09(null, WebViewToServiceMessageEnum.A0E);
        }
        String str = quicksilverWebViewActivity.A09;
        if (str == null) {
            C24750yX.A0O("confirmExitMessage");
            throw C0RU.createAndThrow();
        }
        QuicksilverWebViewActivity.A00(quicksilverWebViewActivity, str);
    }

    @Override // p000X.EB9
    public void CQp() {
    }

    @Override // p000X.EB9
    public void CRm(InterfaceC50472OUj interfaceC50472OUj) {
    }

    @Override // p000X.EB9
    public void CUC() {
        NzB nzB = this.A00.A06;
        if (nzB != null) {
            nzB.A09(null, WebViewToServiceMessageEnum.A0t);
        }
    }

    @Override // p000X.EB9
    public void CV7() {
    }

    @Override // p000X.EB9
    public void CZB() {
        QuicksilverWebViewActivity quicksilverWebViewActivity = this.A00;
        NzB nzB = quicksilverWebViewActivity.A06;
        if (nzB != null) {
            nzB.A09(null, WebViewToServiceMessageEnum.A0n);
            NzB nzB2 = quicksilverWebViewActivity.A06;
            if (nzB2 != null) {
                nzB2.A0A(MJD.A0K, "");
            }
        }
    }

    @Override // p000X.EB9
    public void Cal() {
        NzB nzB = this.A00.A06;
        if (nzB != null) {
            nzB.A09(null, WebViewToServiceMessageEnum.A0W);
        }
    }
}
