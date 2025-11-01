package com.facebook.advancedcryptotransport.plugins.androididprovider;

import android.content.Context;
import android.provider.Settings;
import com.meta.common.appcontext.AppContext;
import p000X.C18960nH;

/* loaded from: classes2.dex */
public final class AdvancedCryptoTransportAndroidIDProviderPluginSessionless extends Sessionless {
    public final String TAG = "ACTAndroidIDProviderPlugin";

    @Override // com.facebook.advancedcryptotransport.plugins.androididprovider.Sessionless
    public String MCCAndroidIDProviderImpl_MsysAndroidIDProviderCopyAndroidID() {
        try {
            Context contextA01 = AppContext.A01;
            if (contextA01 == null) {
                contextA01 = AppContext.A01();
            }
            return Settings.Secure.getString(contextA01.getContentResolver(), "android_id");
        } catch (SecurityException e) {
            C18960nH.A0Q(this.TAG, e, "Failed permission check - returning NULL for ANDROID_ID.");
            return null;
        }
    }
}
