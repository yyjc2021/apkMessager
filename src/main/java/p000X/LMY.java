package p000X;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.webkit.WebView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class LMY extends AbstractC48915NdH {
    public final Pattern A00;

    public LMY() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.A00 = Pattern.compile("\\A\\d+");
    }

    @Override // p000X.AbstractC48915NdH
    public final boolean A00() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // p000X.AbstractC48915NdH
    public boolean A01() {
        boolean zA01 = super.A01();
        if (!zA01 || Build.VERSION.SDK_INT >= 29) {
            return zA01;
        }
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null) {
            return false;
        }
        Matcher matcher = this.A00.matcher(currentWebViewPackage.versionName);
        return matcher.find() && Integer.parseInt(currentWebViewPackage.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
