package p000X;

import android.content.res.Resources;
import androidx.biometric.BiometricFragment;
import java.lang.ref.WeakReference;

/* renamed from: X.Tsd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59570Tsd implements Runnable {
    public static final String __redex_internal_original_name = "BiometricFragment$ShowPromptForAuthenticationRunnable";
    public WeakReference A00;

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        WeakReference weakReference = this.A00;
        if (weakReference.get() != null) {
            ((BiometricFragment) weakReference.get()).A08();
        }
    }
}
