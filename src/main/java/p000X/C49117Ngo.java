package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.chrome.container.ChromeUrlBar;
import com.facebook.browser.lite.chrome.container.DefaultBrowserLiteChrome;
import com.facebook.browser.lite.chrome.widgets.progressbar.BrowserLiteLEProgressBar;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.FbImageView;
import java.util.ArrayList;

/* renamed from: X.Ngo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49117Ngo implements OZ4 {
    public ViewStub A00;
    public ViewStub A01;
    public OTD A02;
    public InterfaceC50561OYr A03;
    public InterfaceC50550OYb A04;

    @Override // p000X.OZ4
    public int ArS() {
        View view = (View) this.A02;
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    @Override // p000X.OZ4
    public void BTl() {
        OTD otd = this.A02;
        if (otd != null) {
            DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) otd;
            BrowserLiteLEProgressBar browserLiteLEProgressBar = defaultBrowserLiteChrome.A05;
            if (browserLiteLEProgressBar != null) {
                browserLiteLEProgressBar.setProgress(0);
                return;
            }
            BrowserLiteLEProgressBar browserLiteLEProgressBar2 = (BrowserLiteLEProgressBar) defaultBrowserLiteChrome.requireViewById(R.id._name_removed__res_0x7f0b0c5e);
            defaultBrowserLiteChrome.A05 = browserLiteLEProgressBar2;
            browserLiteLEProgressBar2.setVisibility(0);
            defaultBrowserLiteChrome.A05.A00(0);
            if (AbstractC47077Mbv.A00(defaultBrowserLiteChrome.A00)) {
                LayerDrawable layerDrawable = (LayerDrawable) defaultBrowserLiteChrome.A05.getProgressDrawable();
                if (layerDrawable.getNumberOfLayers() > 1) {
                    layerDrawable.getDrawable(1).setColorFilter(new PorterDuffColorFilter(436207615, PorterDuff.Mode.DST_OVER));
                }
            }
        }
    }

    @Override // p000X.OZ4
    public void BmZ() {
    }

    @Override // p000X.OZ4
    public void CHZ(LVK lvk) {
        OTD otd = this.A02;
        if (otd != null) {
            ((DefaultBrowserLiteChrome) otd).A03.A03(lvk.A0H(), lvk.A0N);
        }
    }

    @Override // p000X.OZ4
    public void CRI(String str) {
        BrowserLiteLEProgressBar browserLiteLEProgressBar;
        OTD otd = this.A02;
        if (otd == null || (browserLiteLEProgressBar = ((DefaultBrowserLiteChrome) otd).A05) == null) {
            return;
        }
        browserLiteLEProgressBar.A01.cancel();
        browserLiteLEProgressBar.setProgress(0);
        browserLiteLEProgressBar.setAlpha(0.0f);
        browserLiteLEProgressBar.A00 = 0;
        browserLiteLEProgressBar.A02 = false;
    }

    @Override // p000X.OZ4
    public void Ccp(String str) {
        OTD otd = this.A02;
        if (otd != null) {
            ChromeUrlBar chromeUrlBar = ((DefaultBrowserLiteChrome) otd).A03;
            if (str != null && !str.equals(chromeUrlBar.A0E)) {
                chromeUrlBar.A03(str, C0RG.A00);
            }
            chromeUrlBar.A0E = str;
        }
    }

    @Override // p000X.OZ4
    public void Clt() {
    }

    @Override // p000X.OZ4
    public void CwC(boolean z, int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OZ4
    public void D3X(int i) throws Resources.NotFoundException {
        KeyEvent.Callback callbackA04 = AbstractC44811L6q.A04(this.A00, C01932._name_removed__res_0x7f1e018b);
        C24750yX.A0K(callbackA04, "null cannot be cast to non-null type com.facebook.browser.lite.chrome.container.base.IBrowserLiteChrome");
        OTD otd = (OTD) callbackA04;
        this.A02 = otd;
        if (otd != 0) {
            InterfaceC50561OYr interfaceC50561OYr = this.A03;
            InterfaceC50550OYb interfaceC50550OYb = this.A04;
            DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) otd;
            defaultBrowserLiteChrome.A06 = interfaceC50561OYr;
            defaultBrowserLiteChrome.A07 = interfaceC50550OYb;
            Context context = defaultBrowserLiteChrome.getContext();
            LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0383, defaultBrowserLiteChrome);
            ChromeUrlBar chromeUrlBar = (ChromeUrlBar) defaultBrowserLiteChrome.requireViewById(R.id._name_removed__res_0x7f0b0461);
            defaultBrowserLiteChrome.A03 = chromeUrlBar;
            InterfaceC50561OYr interfaceC50561OYr2 = defaultBrowserLiteChrome.A06;
            chromeUrlBar.A0D = defaultBrowserLiteChrome.A07;
            chromeUrlBar.A0C = interfaceC50561OYr2;
            ViewOnClickListenerC48797NbA viewOnClickListenerC48797NbA = new ViewOnClickListenerC48797NbA(defaultBrowserLiteChrome, chromeUrlBar);
            chromeUrlBar.A04 = (LinearLayout) chromeUrlBar.findViewById(R.id._name_removed__res_0x7f0b045c);
            chromeUrlBar.A08 = ECF.A0D(chromeUrlBar, R.id._name_removed__res_0x7f0b0460);
            chromeUrlBar.A03 = (LinearLayout) chromeUrlBar.findViewById(R.id._name_removed__res_0x7f0b045b);
            chromeUrlBar.A07 = AbstractC165607oQ.A0B(chromeUrlBar, R.id._name_removed__res_0x7f0b045f);
            ImageView imageViewA0Q = AbstractC36436HSr.A0Q(chromeUrlBar, R.id._name_removed__res_0x7f0b045e);
            chromeUrlBar.A01 = imageViewA0Q;
            imageViewA0Q.setOnClickListener(viewOnClickListenerC48797NbA);
            ViewOnClickListenerC48818NbV.A01(chromeUrlBar.A07, chromeUrlBar, 25);
            chromeUrlBar.A05 = (LinearLayout) chromeUrlBar.requireViewById(R.id._name_removed__res_0x7f0b045d);
            chromeUrlBar.A0A = ECF.A0D(chromeUrlBar, R.id._name_removed__res_0x7f0b0464);
            chromeUrlBar.A0B = ECF.A0D(chromeUrlBar, R.id._name_removed__res_0x7f0b0465);
            chromeUrlBar.A09 = AbstractC165607oQ.A0B(chromeUrlBar, R.id._name_removed__res_0x7f0b0462);
            chromeUrlBar.A02 = AbstractC36436HSr.A0Q(chromeUrlBar, R.id._name_removed__res_0x7f0b0463);
            ViewOnClickListenerC48818NbV.A01(chromeUrlBar.A05, chromeUrlBar, 26);
            chromeUrlBar.A09.setOnClickListener(viewOnClickListenerC48797NbA);
            chromeUrlBar.A02.setOnClickListener(viewOnClickListenerC48797NbA);
            chromeUrlBar.A03(((LLK) chromeUrlBar.A0D).A09.toString(), C0RG.A00);
            FbImageView fbImageView = (FbImageView) defaultBrowserLiteChrome.requireViewById(R.id._name_removed__res_0x7f0b0480);
            defaultBrowserLiteChrome.A08 = fbImageView;
            Context context2 = defaultBrowserLiteChrome.A00;
            AbstractC165607oQ.A1E(context2, fbImageView, R.string._name_removed__res_0x7f140056);
            defaultBrowserLiteChrome.A08.setClickable(true);
            FbImageView fbImageView2 = defaultBrowserLiteChrome.A08;
            Drawable drawable = defaultBrowserLiteChrome.getResources().getDrawable(C01903.clickable_item_bg);
            C24750yX.A0G(fbImageView2, 0);
            fbImageView2.setBackground(drawable);
            FbImageView fbImageView3 = defaultBrowserLiteChrome.A08;
            Intent intent = defaultBrowserLiteChrome.A01;
            int intExtra = intent.getIntExtra("BrowserLiteIntent.EXTRA_LE_DESIGN_EXPERIMENT_STYLE", 0);
            int i2 = C01892.fb_ic_cross_outline_24;
            if (intExtra == 2) {
                i2 = C01892.fb_ic_arrow_left_filled_24;
            }
            fbImageView3.setImageDrawable(context2.getResources().getDrawable(i2, null));
            defaultBrowserLiteChrome.A08.setOnClickListener(new ViewOnClickListenerC48796Nb9(defaultBrowserLiteChrome));
            FbImageView fbImageView4 = (FbImageView) defaultBrowserLiteChrome.requireViewById(R.id._name_removed__res_0x7f0b030a);
            defaultBrowserLiteChrome.A09 = fbImageView4;
            AbstractC165607oQ.A1E(context2, fbImageView4, R.string._name_removed__res_0x7f1400ba);
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context2);
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("BrowserLiteIntent.EXTRA_MENU_ITEMS");
            if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                AbstractC165607oQ.A1E(context, defaultBrowserLiteChrome.A09, R.string._name_removed__res_0x7f1400ba);
                defaultBrowserLiteChrome.A09.setImageDrawable(context2.getResources().getDrawable(intent.getIntExtra("extra_menu_button_icon", C01892.fb_ic_dots_3_horizontal_filled_24), null));
                ViewOnClickListenerC48817NbU.A00(defaultBrowserLiteChrome.A09, parcelableArrayListExtra, defaultBrowserLiteChrome, fbUserSessionA0N, 1);
            }
            if (intent.getBooleanExtra("BrowserLiteIntent.EXTRA_ROUNDED_CORNER_BACKGROUND", false)) {
                defaultBrowserLiteChrome.requireViewById(R.id._name_removed__res_0x7f0b0459).setBackgroundDrawable(context2.getResources().getDrawable(C01903.chrome_container_round_corner_bg));
            }
            DefaultBrowserLiteChrome.A00(defaultBrowserLiteChrome);
            ((View) otd).bringToFront();
        }
    }

    @Override // p000X.OZ4
    public void D3d(int i) {
        BrowserLiteLEProgressBar browserLiteLEProgressBar;
        OTD otd = this.A02;
        if (otd == null || (browserLiteLEProgressBar = ((DefaultBrowserLiteChrome) otd).A05) == null) {
            return;
        }
        browserLiteLEProgressBar.setVisibility(i);
    }

    @Override // p000X.OZ4
    public void DJd(String str, Integer num) {
        OTD otd;
        if (str == null || (otd = this.A02) == null) {
            return;
        }
        ((DefaultBrowserLiteChrome) otd).A03.A03(str, num);
    }

    @Override // p000X.OZ4
    public void setProgress(int i) {
        OTD otd = this.A02;
        if (otd != null) {
            otd.setProgress(i);
        }
    }
}
