package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.browser.lite.chrome.container.defaultchrome.DefaultBrowserLiteChrome;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.LJm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC45006LJm extends RelativeLayout {
    public void A00(String str) {
        boolean zEquals;
        Bundle bundleExtra;
        String string;
        DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) this;
        String host = null;
        Uri uriA0D = str == null ? null : AbstractC44812L6r.A0D(str);
        boolean z = false;
        if (uriA0D != null && uriA0D.getHost() != null && (bundleExtra = defaultBrowserLiteChrome.A01.getBundleExtra("BrowserLiteIntent.EXTRA_ACTION_BUTTON")) != null && (string = bundleExtra.getString("KEY_BLOCKLIST_DOMAIN")) != null && NQ1.A09(uriA0D.getHost(), string)) {
            z = true;
        }
        TextView textView = defaultBrowserLiteChrome.A09;
        textView.setVisibility(z ? 8 : 0);
        if (uriA0D == null) {
            zEquals = false;
        } else {
            host = uriA0D.getHost();
            zEquals = uriA0D.getScheme().equals("https");
        }
        defaultBrowserLiteChrome.A02(host, zEquals);
        LVK lvkBKL = ((LLK) defaultBrowserLiteChrome.A0F).BKL();
        int i = 8;
        if (!(lvkBKL == null ? false : lvkBKL.A0a) && NQ1.A04(uriA0D)) {
            i = 0;
        }
        textView.setVisibility(i);
        TextUtils.isEmpty(str);
    }

    public void A01(String str) {
        DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) this;
        if ((!defaultBrowserLiteChrome.A0J || defaultBrowserLiteChrome.A0I == null) && !TextUtils.isEmpty(str) && defaultBrowserLiteChrome.A01.getBooleanExtra(ECE.A00(278), true)) {
            TextView textView = defaultBrowserLiteChrome.A0B;
            textView.setVisibility(0);
            textView.setText(str);
            AbstractC36437HSs.A1K(textView, defaultBrowserLiteChrome, 1);
        }
    }

    public void A02(String str, boolean z) {
        TextView textView;
        DefaultBrowserLiteChrome defaultBrowserLiteChrome = (DefaultBrowserLiteChrome) this;
        String strA00 = ECE.A00(277);
        if (str == null || !defaultBrowserLiteChrome.A01.getBooleanExtra(strA00, true)) {
            textView = defaultBrowserLiteChrome.A0A;
            textView.setVisibility(8);
        } else {
            textView = defaultBrowserLiteChrome.A0A;
            textView.setVisibility(0);
            textView.setText(str);
        }
        if (z && defaultBrowserLiteChrome.A01.getBooleanExtra(strA00, true)) {
            textView.setCompoundDrawablesWithIntrinsicBounds(defaultBrowserLiteChrome.A02, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (defaultBrowserLiteChrome.A0J) {
            Context context = defaultBrowserLiteChrome.A00;
            C24750yX.A0G(context, 0);
            textView.setTextColor(context.getResources().getColor(C01872._name_removed__res_0x7f1801dd, null));
        }
    }
}
