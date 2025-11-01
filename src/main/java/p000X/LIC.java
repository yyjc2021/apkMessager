package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.facebook.wearlistener.DataLayerListenerService;

/* loaded from: classes9.dex */
public final class LIC extends Handler {
    public boolean A00;
    public final Looper A01;
    public final ServiceConnectionC48752NQy A02;
    public final /* synthetic */ DataLayerListenerService A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LIC(Looper looper, DataLayerListenerService dataLayerListenerService) {
        super(looper);
        this.A03 = dataLayerListenerService;
        this.A01 = Looper.getMainLooper();
        this.A02 = new ServiceConnectionC48752NQy();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.LIC) */
    public static final synchronized void A00(LIC lic) {
        synchronized (lic) {
            if (lic.A00) {
                if (Log.isLoggable("WearableLS", 2)) {
                    String.valueOf(lic.A03.A00);
                }
                try {
                    lic.A03.unbindService(lic.A02);
                } catch (RuntimeException e) {
                    Log.e("WearableLS", "Exception when unbinding from local service", e);
                }
                lic.A00 = false;
            }
        }
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        synchronized (this) {
            if (!this.A00) {
                if (Log.isLoggable("WearableLS", 2)) {
                    String.valueOf(String.valueOf(this.A03.A00));
                }
                DataLayerListenerService dataLayerListenerService = this.A03;
                dataLayerListenerService.bindService(dataLayerListenerService.A01, this.A02, 1);
                this.A00 = true;
            }
        }
        try {
            super.dispatchMessage(message);
        } finally {
            if (!hasMessages(0)) {
                A00(this);
            }
        }
    }
}
