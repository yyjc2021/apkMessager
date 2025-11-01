package p000X;

import androidx.biometric.BiometricFragment;

/* renamed from: X.Tsr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59584Tsr implements Runnable {
    public static final String __redex_internal_original_name = "BiometricFragment$11";
    public final /* synthetic */ BiometricFragment A00;

    public RunnableC59584Tsr(BiometricFragment biometricFragment) {
        this.A00 = biometricFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        S8P s8p = this.A00.A01;
        AbstractC57294Skh lk3 = s8p.A04;
        if (lk3 == null) {
            lk3 = new LK3(s8p, 0);
            s8p.A04 = lk3;
        }
        lk3.A00();
    }
}
