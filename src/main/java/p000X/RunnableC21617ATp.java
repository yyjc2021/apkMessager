package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ATp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21617ATp implements Runnable {
    public static final String __redex_internal_original_name = "CoplayImplementation$showCoplayGameStartedNotification$1";
    public final /* synthetic */ CoplayImplementation A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    @NeverInline
    public RunnableC21617ATp(CoplayImplementation coplayImplementation, String str, String str2) {
        this.A00 = coplayImplementation;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoplayImplementation coplayImplementation = this.A00;
        C8KB c8kb = ((AbstractC199529br) coplayImplementation).A00;
        if (c8kb != null) {
            C8KB.A01(c8kb, C9Z8.A0C, AbstractC165617oR.A0s(coplayImplementation.A00, this.A02, this.A01, 2132021043));
        }
    }
}
