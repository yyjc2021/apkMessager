package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.OFy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50190OFy implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebViewActivity$onLoadBanner$1";
    public final /* synthetic */ ViewGroup A00;
    public final /* synthetic */ QuicksilverWebViewActivity A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public RunnableC50190OFy(ViewGroup viewGroup, QuicksilverWebViewActivity quicksilverWebViewActivity, String str, String str2, String str3, String str4, String str5) {
        this.A00 = viewGroup;
        this.A01 = quicksilverWebViewActivity;
        this.A03 = str;
        this.A04 = str2;
        this.A06 = str3;
        this.A02 = str4;
        this.A05 = str5;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup = this.A00;
        if (viewGroup != null) {
            QuicksilverWebViewActivity quicksilverWebViewActivity = this.A01;
            View view = quicksilverWebViewActivity.A01;
            if (view != null) {
                viewGroup.removeView(view);
            }
            if (quicksilverWebViewActivity.A03 == null) {
                try {
                    Object objNewInstance = Class.forName("com.facebook.quicksilver.adscommon.QuicksilverBannerAdsHandlerImpl").getConstructor(null).newInstance(null);
                    if (objNewInstance instanceof InterfaceC50525OWv) {
                        quicksilverWebViewActivity.A03 = (InterfaceC50525OWv) objNewInstance;
                    }
                } catch (Exception e) {
                    C18960nH.A0J("QuicksilverWebViewActivity", "error while trying to load banner ad", e);
                }
            }
            InterfaceC50525OWv interfaceC50525OWv = quicksilverWebViewActivity.A03;
            if (interfaceC50525OWv != null) {
                FbUserSession fbUserSession = quicksilverWebViewActivity.A02;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C49776Nyf c49776Nyf = new C49776Nyf(quicksilverWebViewActivity, this.A05);
                String str = this.A03;
                String str2 = this.A04;
                String str3 = this.A06;
                String str4 = this.A02;
                quicksilverWebViewActivity.A01 = interfaceC50525OWv.createAndLoadBannerAd(fbUserSession, quicksilverWebViewActivity, c49776Nyf, str, str2, str3, str4);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = (C0RG.A00.intValue() != 0 ? "BOTTOM" : "TOP").equalsIgnoreCase(str4) ? 48 : 80;
                View view2 = quicksilverWebViewActivity.A01;
                if (view2 != null) {
                    view2.setLayoutParams(layoutParams);
                }
                View view3 = quicksilverWebViewActivity.A01;
                if (view3 == null || view3.getParent() == null) {
                    viewGroup.addView(quicksilverWebViewActivity.A01);
                }
            }
        }
    }
}
