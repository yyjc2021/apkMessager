package p000X;

import android.content.Context;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountNotification;

/* loaded from: classes7.dex */
public final class HCX implements Runnable {
    public static final String __redex_internal_original_name = "BackgroundAccountPushDataHandlerImpl$generateNotification$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ BackgroundAccountNotification A01;

    public HCX(Context context, BackgroundAccountNotification backgroundAccountNotification) {
        this.A00 = context;
        this.A01 = backgroundAccountNotification;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C45E) C273318u.A05(this.A00, 66317)).BmB(this.A01);
    }
}
