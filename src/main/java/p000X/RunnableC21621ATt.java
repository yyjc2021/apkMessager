package p000X;

import android.content.res.Resources;
import android.text.Spanned;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.raisehand.RaiseHandImplementation;

/* renamed from: X.ATt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21621ATt implements Runnable {
    public static final String __redex_internal_original_name = "RaiseHandImplementation$showRaiseHandTopNotification$1$1";
    public final /* synthetic */ RaiseHandImplementation A00;
    public final /* synthetic */ C8MC A01;
    public final /* synthetic */ String A02;

    public RunnableC21621ATt(RaiseHandImplementation raiseHandImplementation, C8MC c8mc, String str) {
        this.A00 = raiseHandImplementation;
        this.A01 = c8mc;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        RaiseHandImplementation raiseHandImplementation = this.A00;
        C8KB c8kb = ((AbstractC199529br) raiseHandImplementation).A00;
        if (c8kb != null) {
            C9Z8 c9z8 = C9Z8.A10;
            Spanned spannedA00 = C0WA.A00(raiseHandImplementation.A00.getResources(), new String[]{C8MF.A00(this.A01)}, 2132032202);
            C24750yX.A0C(spannedA00);
            C8KB.A02(c8kb, c9z8, spannedA00, this.A02);
        }
    }
}
