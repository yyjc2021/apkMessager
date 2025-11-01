package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;

/* loaded from: classes5.dex */
public final class AQK implements Runnable {
    public static final String __redex_internal_original_name = "CoplayImplementation$coplayPlayerSharedStateListener$1$onNonJoinerMinimized$1";
    public final /* synthetic */ CoplayImplementation A00;

    public AQK(CoplayImplementation coplayImplementation) {
        this.A00 = coplayImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoplayImplementation coplayImplementation = this.A00;
        C8KB c8kb = ((AbstractC199529br) coplayImplementation).A00;
        if (c8kb != null) {
            C8KB.A01(c8kb, C9Z8.A0B, coplayImplementation.A00.getString(2132021009));
        }
        ((C22539AnJ) C273418w.A0D(coplayImplementation.A02)).A02(CO6.A0M, coplayImplementation.A01).A01();
    }
}
