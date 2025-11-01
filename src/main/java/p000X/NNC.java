package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.common.gcmcompat.OneoffTask;
import com.facebook.location.platform.api.Location;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes9.dex */
public final class NNC {
    public static NNC A01;
    public static final Integer A02 = 4;
    public Context A00;

    public static Intent A00(ComponentName componentName, NNC nnc, String str) {
        C072409y c072409y = new C072409y();
        ((AnonymousClass103) c072409y).A03 = componentName;
        return AnonymousClass001.A08("com.google.android.gms.gcm.ACTION_SCHEDULE").setPackage(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE).putExtra("scheduler_action", str).putExtra("app", c072409y.A02(nnc.A00, 0, 0)).putExtra(Property.SYMBOL_Z_ORDER_SOURCE, A02).putExtra("source_version", 12451000);
    }

    @Deprecated
    public static synchronized NNC A01(Context context) {
        NNC nnc;
        nnc = A01;
        if (nnc == null) {
            Context applicationContext = context.getApplicationContext();
            nnc = new NNC();
            nnc.A00 = applicationContext;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A01 = nnc;
        }
        return nnc;
    }

    public static void A02(NNC nnc, String str) {
        if (str == null) {
            throw AnonymousClass001.A0R("GcmTaskService must not be null.");
        }
        Intent intentA08 = AnonymousClass001.A08("com.google.android.gms.gcm.ACTION_TASK_READY");
        Context context = nnc.A00;
        intentA08.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intentA08, 512);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            throw AnonymousClass001.A0L("There is no GcmTaskService component registered within this package. Have you extended GcmTaskService correctly?");
        }
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            if (((PackageItemInfo) it.next().serviceInfo).name.equals(str)) {
                return;
            }
        }
        throw AnonymousClass001.A0L("The GcmTaskService class you provided  does not seem to support receiving com.google.android.gms.gcm.ACTION_TASK_READY.");
    }

    @Deprecated
    public void A03(OneoffTask oneoffTask) {
        String str = oneoffTask.A04;
        A02(this, str);
        Context context = this.A00;
        Intent intentA00 = A00(new ComponentName(context, str), this, "SCHEDULE_TASK");
        if (intentA00 != null) {
            Bundle bundleA0G = C18N.A0G();
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putInt("retry_policy", 0);
            bundleA0G2.putInt("initial_backoff_seconds", 30);
            bundleA0G2.putInt("maximum_backoff_seconds", ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS);
            bundleA0G.putString(FalcoACSProvider.TAG, oneoffTask.A05);
            bundleA0G.putBoolean("update_current", oneoffTask.A08);
            bundleA0G.putBoolean("persisted", oneoffTask.A06);
            bundleA0G.putString("service", oneoffTask.A04);
            bundleA0G.putInt("requiredNetwork", oneoffTask.A00);
            bundleA0G.putBoolean("requiresCharging", oneoffTask.A07);
            bundleA0G.putBoolean("requiresIdle", false);
            bundleA0G.putBundle("retryStrategy", bundleA0G2);
            bundleA0G.putBundle(Location.EXTRAS, oneoffTask.A03);
            bundleA0G.putLong("window_start", oneoffTask.A02);
            bundleA0G.putLong("window_end", oneoffTask.A01);
            intentA00.putExtras(bundleA0G);
            context.sendBroadcast(intentA00);
        }
    }
}
