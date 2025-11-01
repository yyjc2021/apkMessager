package com.facebook.payments.chromecustomtabs;

import android.content.Context;
import android.content.Intent;
import p000X.C4T5;

/* loaded from: classes9.dex */
public final class CustomTabMainActivityComponentHelper extends C4T5 {
    @Override // p000X.C4T5
    public Intent A00(Context context, Intent intent) {
        intent.addFlags(603979776);
        intent.setAction("action_custom_tab_redirect");
        return intent;
    }
}
