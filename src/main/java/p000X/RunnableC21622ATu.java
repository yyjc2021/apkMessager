package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.raisehand.RaiseHandImplementation;

/* renamed from: X.ATu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21622ATu implements Runnable {
    public static final String __redex_internal_original_name = "RaiseHandImplementation$showRaiseHandTopNotification$1";
    public final /* synthetic */ RaiseHandImplementation A00;
    public final /* synthetic */ C8MC A01;
    public final /* synthetic */ String A02;

    public RunnableC21622ATu(RaiseHandImplementation raiseHandImplementation, C8MC c8mc, String str) {
        this.A00 = raiseHandImplementation;
        this.A01 = c8mc;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RaiseHandImplementation raiseHandImplementation = this.A00;
        C8MC c8mc = this.A01;
        ((EGE) raiseHandImplementation.A08.getValue()).A03(new RunnableC21621ATt(raiseHandImplementation, c8mc, this.A02), C24750yX.A07(c8mc));
    }
}
