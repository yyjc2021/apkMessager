package p000X;

import android.view.View;
import com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.informationalmessagebottomsheet.P2mInformationalMessageBottomSheetXmaHandler;

/* loaded from: classes5.dex */
public final class AU9 implements Runnable {
    public static final String __redex_internal_original_name = "P2mInformationalMessageBottomSheetXmaHandler$invoke$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C31742Erh A01;
    public final /* synthetic */ P2mInformationalMessageBottomSheetXmaHandler A02;

    public AU9(View view, C31742Erh c31742Erh, P2mInformationalMessageBottomSheetXmaHandler p2mInformationalMessageBottomSheetXmaHandler) {
        this.A02 = p2mInformationalMessageBottomSheetXmaHandler;
        this.A00 = view;
        this.A01 = c31742Erh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P2mInformationalMessageBottomSheetXmaHandler p2mInformationalMessageBottomSheetXmaHandler = this.A02;
        P2mInformationalMessageBottomSheetXmaHandler.A00(this.A00, p2mInformationalMessageBottomSheetXmaHandler.A01, this.A01, p2mInformationalMessageBottomSheetXmaHandler);
    }
}
