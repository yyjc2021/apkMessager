package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.facebook.oxygen.preloads.sdk.firstparty.managedappcache.IsManagedAppFlag;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NFG {
    public static NFG A05;
    public static final long A06;
    public static final long A07;
    public ComponentName A00;
    public Context A01;
    public SharedPreferences A02;
    public PackageManager A03;
    public C60002nv A04;

    static {
        TimeUnit timeUnit = TimeUnit.DAYS;
        A07 = timeUnit.toMillis(7L);
        A06 = timeUnit.toMillis(1L);
    }

    public static synchronized NFG A00(Context context) {
        NFG nfg;
        nfg = A05;
        if (nfg == null) {
            Context applicationContext = context.getApplicationContext();
            C60002nv c60002nv = new C60002nv(applicationContext, applicationContext.getPackageManager());
            nfg = new NFG();
            nfg.A01 = applicationContext;
            nfg.A04 = c60002nv;
            nfg.A02 = applicationContext.getSharedPreferences("oxygen_preloads_sdk", 0);
            nfg.A03 = applicationContext.getPackageManager();
            nfg.A00 = new ComponentName(applicationContext, (Class<?>) IsManagedAppFlag.class);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A05 = nfg;
        }
        return nfg;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01() {
        boolean z;
        boolean z2;
        if (AbstractC36437HSs.A15() == Thread.currentThread()) {
            throw AnonymousClass001.A0P("Cannot block UI thread when waiting for service call.");
        }
        C60002nv c60002nv = this.A04;
        if (c60002nv.A00().A05) {
            z = c60002nv.A01(1);
        }
        if (!z) {
            return false;
        }
        boolean z3 = C48183MvU.A00(this.A01).A04;
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.A03.setComponentEnabledSetting(this.A00, z3 ? 1 : 2, 1);
            this.A02.edit().putLong("/is_managed_app_cache/is_managed_app_last_check", jCurrentTimeMillis).apply();
            z2 = this.A03.getComponentEnabledSetting(this.A00) == 1;
        }
        return z2;
    }
}
