package p000X;

import androidx.biometric.BiometricFragment;

/* loaded from: classes11.dex */
public final class TvP implements Runnable {
    public static final String __redex_internal_original_name = "BiometricFragment$10";
    public final /* synthetic */ int A00;
    public final /* synthetic */ BiometricFragment A01;
    public final /* synthetic */ CharSequence A02;

    public TvP(BiometricFragment biometricFragment, CharSequence charSequence, int i) {
        this.A01 = biometricFragment;
        this.A00 = i;
        this.A02 = charSequence;
    }

    @Override // java.lang.Runnable
    public void run() {
        S8P s8p = this.A01.A01;
        AbstractC57294Skh lk3 = s8p.A04;
        if (lk3 == null) {
            lk3 = new LK3(s8p, 0);
            s8p.A04 = lk3;
        }
        lk3.A01(this.A00, this.A02);
    }
}
