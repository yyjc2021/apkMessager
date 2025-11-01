package p000X;

import com.facebook.zero.internal.ZeroE2ETestActivity;

/* loaded from: classes8.dex */
public final class KTW implements Runnable {
    public static final String __redex_internal_original_name = "ZeroE2ETestActivity$1";
    public final /* synthetic */ ZeroE2ETestActivity A00;

    public KTW(ZeroE2ETestActivity zeroE2ETestActivity) {
        this.A00 = zeroE2ETestActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        ZeroE2ETestActivity zeroE2ETestActivity = this.A00;
        ZeroE2ETestActivity.A1A(zeroE2ETestActivity);
        if (zeroE2ETestActivity.A0G) {
            zeroE2ETestActivity.A00.postDelayed(this, 500L);
        }
    }
}
