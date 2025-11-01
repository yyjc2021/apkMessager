package p000X;

import android.text.Html;
import android.text.TextUtils;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.zero.optin.activity.NativeTermsAndConditionsActivity;

/* loaded from: classes8.dex */
public final class KVV implements Runnable {
    public static final String __redex_internal_original_name = "NativeTermsAndConditionsActivity$2";
    public final /* synthetic */ NativeTermsAndConditionsActivity A00;
    public final /* synthetic */ JU3 A01;

    public KVV(NativeTermsAndConditionsActivity nativeTermsAndConditionsActivity, JU3 ju3) {
        this.A00 = nativeTermsAndConditionsActivity;
        this.A01 = ju3;
    }

    @Override // java.lang.Runnable
    public void run() {
        JU3 ju3 = this.A01;
        String str = ju3.A06;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        NativeTermsAndConditionsActivity nativeTermsAndConditionsActivity = this.A00;
        if (zIsEmpty) {
            nativeTermsAndConditionsActivity.A07.D5Y(2132033925);
        } else {
            nativeTermsAndConditionsActivity.A07.D5Z(str);
        }
        nativeTermsAndConditionsActivity.A01.setVisibility(8);
        FbTextView fbTextView = nativeTermsAndConditionsActivity.A06;
        String strReplaceAll = ju3.A05;
        if (!strReplaceAll.isEmpty()) {
            strReplaceAll = strReplaceAll.replaceAll("  ", "\n\n");
            if (zIsEmpty) {
                strReplaceAll = strReplaceAll.replaceFirst(" ", "");
            }
        }
        fbTextView.setText(strReplaceAll);
        nativeTermsAndConditionsActivity.A05.setText(Html.fromHtml(ju3.A03));
        K07.A01(nativeTermsAndConditionsActivity.A05, this, 90);
        if (!TextUtils.isEmpty(ju3.A02)) {
            nativeTermsAndConditionsActivity.A03.setText(ju3.A01);
            nativeTermsAndConditionsActivity.A04.setText(ju3.A00);
            K07.A01(nativeTermsAndConditionsActivity.A04, this, 91);
        }
        nativeTermsAndConditionsActivity.A00.setVisibility(0);
    }
}
