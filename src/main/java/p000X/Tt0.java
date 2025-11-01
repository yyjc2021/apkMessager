package p000X;

import androidx.preference.PreferenceGroup;

/* loaded from: classes11.dex */
public final class Tt0 implements Runnable {
    public static final String __redex_internal_original_name = "PreferenceGroup$1";
    public final /* synthetic */ PreferenceGroup A00;

    public Tt0(PreferenceGroup preferenceGroup) {
        this.A00 = preferenceGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            this.A00.A04.clear();
        }
    }
}
