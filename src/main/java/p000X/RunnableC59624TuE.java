package p000X;

import androidx.biometric.BiometricFragment;

/* renamed from: X.TuE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59624TuE implements Runnable {
    public static final String __redex_internal_original_name = "BiometricFragment$9";
    public final /* synthetic */ BiometricFragment A00;
    public final /* synthetic */ C57118Sel A01;

    public RunnableC59624TuE(BiometricFragment biometricFragment, C57118Sel c57118Sel) {
        this.A00 = biometricFragment;
        this.A01 = c57118Sel;
    }

    @Override // java.lang.Runnable
    public void run() {
        S8P s8p = this.A00.A01;
        AbstractC57294Skh lk3 = s8p.A04;
        if (lk3 == null) {
            lk3 = new LK3(s8p, 0);
            s8p.A04 = lk3;
        }
        lk3.A02(this.A01);
    }
}
