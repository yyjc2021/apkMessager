package com.facebook.pages.app.activity.helper;

import android.content.Context;
import android.content.Intent;
import p000X.AbstractC44809L6o;
import p000X.C24750yX;
import p000X.C4T5;

/* loaded from: classes8.dex */
public final class BizAppHideTitleBarComponentHelper extends C4T5 {
    @Override // p000X.C4T5
    public Intent A00(Context context, Intent intent) {
        C24750yX.A0G(intent, 1);
        Intent intentPutExtra = intent.putExtra(AbstractC44809L6o.A00(155), true);
        C24750yX.A0C(intentPutExtra);
        return intentPutExtra;
    }
}
