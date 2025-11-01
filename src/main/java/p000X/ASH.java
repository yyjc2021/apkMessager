package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;

/* loaded from: classes5.dex */
public final class ASH implements Runnable {
    public static final String __redex_internal_original_name = "CoplayImplementation$coplayPlayerSharedStateListener$1$onClosePlayerFromDrawer$1";
    public final /* synthetic */ CoplayImplementation A00;
    public final /* synthetic */ String A01;

    public ASH(CoplayImplementation coplayImplementation, String str) {
        this.A00 = coplayImplementation;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoplayImplementation coplayImplementation = this.A00;
        C8KB c8kb = ((AbstractC199529br) coplayImplementation).A00;
        if (c8kb != null) {
            C8KB.A00(c8kb, C9Z8.A0B, AbstractC165627oS.A14(coplayImplementation.A00, this.A01, 2132020975));
        }
        C27792D4l c27792D4lA03 = ((C22539AnJ) C273418w.A0D(coplayImplementation.A02)).A03(coplayImplementation.A01);
        c27792D4lA03.A00 = CO3.A05;
        c27792D4lA03.A01();
    }
}
