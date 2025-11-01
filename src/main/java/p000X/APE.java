package p000X;

import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public final class APE implements Runnable {
    public static final String __redex_internal_original_name = "DialtoneComponentSpec$SharedPreferenceChangeListener$callback$1";
    public final /* synthetic */ C21278AFh A00;

    public APE(C21278AFh c21278AFh) {
        this.A00 = c21278AFh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C41681s6 c41681s6;
        WeakReference weakReference = this.A00.A01.A00;
        if (weakReference == null || (c41681s6 = (C41681s6) weakReference.get()) == null || c41681s6.A02 == null) {
            return;
        }
        c41681s6.A0T(new C52122Sr(new Object[0], 0), "updateState:DialtoneComponent.onSharedPreferenceChange");
    }
}
