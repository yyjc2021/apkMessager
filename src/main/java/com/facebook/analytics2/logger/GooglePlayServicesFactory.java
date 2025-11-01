package com.facebook.analytics2.logger;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC93744aC;
import p000X.AbstractC99064jz;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C4PT;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class GooglePlayServicesFactory {
    public static final String TAG = "GooglePlayServicesFactory";

    public static boolean canLoadUploaderService() throws ClassNotFoundException {
        try {
            Class.forName("com.facebook.analytics2.logger.GooglePlayUploadService");
            return true;
        } catch (ClassNotFoundException e) {
            C18960nH.A0M(TAG, "Can't class load GooglePlayUploadService %s, className: %s", e, "com.facebook.analytics2.logger.GooglePlayUploadService");
            return false;
        }
    }

    public static boolean canUseGooglePlayServices(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = ((PackageItemInfo) applicationInfo).metaData) == null) {
                return false;
            }
            return bundle.containsKey(C18M.A00(370));
        } catch (PackageManager.NameNotFoundException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public static AbstractC99064jz createUploadSchedulerImpl(Context context) {
        if (canLoadUploaderService() && canUseGooglePlayServices(context)) {
            if (AbstractC93744aC.A00(context) == 0) {
                GooglePlayUploadService.A01(context);
                C4PT c4pt = new C4PT();
                c4pt.A01 = context;
                c4pt.A00 = new ComponentName(context, (Class<?>) GooglePlayUploadService.class);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4pt;
            }
            AtomicBoolean atomicBoolean = GooglePlayServicesUtil.A02;
        }
        return null;
    }
}
