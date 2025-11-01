package p000X;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NEi {
    public ActivityOptions A00;
    public final Intent A01 = AbstractC93734aB.A0C();

    private void A00() {
        ActivityOptions activityOptionsMakeBasic = this.A00;
        if (activityOptionsMakeBasic == null) {
            activityOptionsMakeBasic = ActivityOptions.makeBasic();
            this.A00 = activityOptionsMakeBasic;
        }
        AbstractC46996MZs.A00(activityOptionsMakeBasic);
    }

    public MWi A01() {
        Intent intent = this.A01;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundleA0G);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        intent.putExtras(C18N.A0G());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        int i = Build.VERSION.SDK_INT;
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : C18N.A0G();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (i >= 34) {
            A00();
        }
        ActivityOptions activityOptions = this.A00;
        Bundle bundle = activityOptions != null ? activityOptions.toBundle() : null;
        MWi mWi = new MWi();
        mWi.A00 = intent;
        mWi.A01 = bundle;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mWi;
    }
}
