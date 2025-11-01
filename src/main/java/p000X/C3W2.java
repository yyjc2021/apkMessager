package p000X;

import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.3W2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3W2 implements Runnable {
    public static final String __redex_internal_original_name = "MobileConfigScheduleFdidRefetchRunnable";
    public int A00;
    public C5K6 A01;
    public MobileConfigManagerHolderImpl A02;
    public ScheduledExecutorService A03;

    @Override // java.lang.Runnable
    public void run() {
        C272118f.A01(68926);
        String strA00 = AbstractC97224gs.A00();
        if (!strA00.equals("EMPTY_FAMILY_DEVICE_ID")) {
            this.A02.setFamilyDeviceId(strA00);
            return;
        }
        int i = this.A00;
        if (i <= 0) {
            C18960nH.A02(C3W2.class, "Used up all retries. Fail to update configs with non-empty fdid.");
            return;
        }
        ScheduledExecutorService scheduledExecutorService = this.A03;
        int i2 = i - 1;
        MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl = this.A02;
        C5K6 c5k6 = this.A01;
        C3W2 c3w2 = new C3W2();
        c3w2.A00 = i2;
        c3w2.A02 = mobileConfigManagerHolderImpl;
        c3w2.A01 = c5k6;
        c3w2.A03 = scheduledExecutorService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        scheduledExecutorService.schedule(c3w2, 100L, TimeUnit.MILLISECONDS);
    }
}
