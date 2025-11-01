package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC10760Rg;
import redex.C$StoreFenceHelper;

@KeepName
/* loaded from: classes9.dex */
public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
    @NeverInline
    public GooglePlayServicesIncorrectManifestValueException(int i) {
        super(AbstractC10760Rg.A0q("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ", " but found ", ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />", 12451000, i));
        this.zza = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
