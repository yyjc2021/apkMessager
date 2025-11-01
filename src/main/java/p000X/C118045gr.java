package p000X;

import android.content.SharedPreferences;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.storage.keystats.fbapps.FbSharedPreferencesCompat;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.5gr */
/* loaded from: classes4.dex */
public final class C118045gr extends C7RS {
    public final C273418w A00;

    public C118045gr() {
        C32411Zu c32411Zu = (C32411Zu) AbstractC272018e.A05(67165);
        AbstractC272018e.A05(148228);
        C4JC c4jcA06 = AbstractC28041Cc.A00.A06("stash/utilization");
        C24750yX.A0G(c4jcA06, 1);
        FbSharedPreferencesCompat fbSharedPreferencesCompat = new FbSharedPreferencesCompat();
        fbSharedPreferencesCompat.A00 = C18N.A0L();
        fbSharedPreferencesCompat.A01 = C18O.A0K(c4jcA06, "/");
        fbSharedPreferencesCompat.A02 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C118055gt c118055gt = (C118055gt) C272118f.A01(148227);
        C18O.A1L(c32411Zu, 1, c118055gt);
        this.A03 = c32411Zu;
        this.A01 = fbSharedPreferencesCompat;
        C24750yX.A0G(C0RG.A01, 0);
        Executor executor = (Executor) AbstractC272018e.A05(16419);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = C32411Zu.A00(c32411Zu);
        C24750yX.A0G(executor, 1);
        C118065gu c118065gu = new C118065gu();
        c118065gu.A04 = executor;
        c118065gu.A00 = fbSharedPreferencesCompat;
        c118065gu.A02 = c118055gt;
        c118065gu.A01 = lightweightQuickPerformanceLoggerA00;
        c118065gu.A03 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c118065gu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = C273518x.A00(16431);
    }

    public C59173Tjb A00(String str, long j, boolean z) {
        String str2;
        long j2;
        InterfaceC60200UDf c159227dI;
        C24750yX.A0G(str, 0);
        if (z) {
            str2 = this.A03.A02().A01;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() == 0) {
                c159227dI = new C159227dI();
            }
            ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(this.A00);
            C24750yX.A0G(scheduledExecutorServiceA0z, 1);
            C59173Tjb c59173Tjb = new C59173Tjb();
            c59173Tjb.A02 = scheduledExecutorServiceA0z;
            c59173Tjb.A00 = c159227dI;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c59173Tjb;
        }
        str2 = "sessionless";
        C118065gu c118065gu = this.A02;
        synchronized (this) {
            j2 = super.A00;
            if (j2 <= 0) {
                SharedPreferences sharedPreferences = this.A01;
                if (sharedPreferences.getLong("__tracking_salt_v2__", 0L) == 0) {
                    super.A00 = (long) (Math.abs(new Random().nextLong()) + 1.0d);
                    sharedPreferences.edit().putLong("__tracking_salt_v2__", super.A00).apply();
                }
                j2 = super.A00;
            }
        }
        C24750yX.A0G(c118065gu, 1);
        C159217dH c159217dH = new C159217dH();
        c159217dH.A02 = c118065gu;
        c159217dH.A01 = j2;
        c159217dH.A03 = str;
        c159217dH.A04 = str2;
        c159217dH.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c159227dI = c159217dH;
        ScheduledExecutorService scheduledExecutorServiceA0z2 = AbstractC93754aD.A0z(this.A00);
        C24750yX.A0G(scheduledExecutorServiceA0z2, 1);
        C59173Tjb c59173Tjb2 = new C59173Tjb();
        c59173Tjb2.A02 = scheduledExecutorServiceA0z2;
        c59173Tjb2.A00 = c159227dI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59173Tjb2;
    }
}
