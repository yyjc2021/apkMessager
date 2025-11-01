package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8RS */
/* loaded from: classes5.dex */
public final class C8RS {
    public final Handler A00;
    public final HandlerThread A01;

    public C8RS() {
        C78353kW c78353kW;
        String str;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312917695928445L)) {
            HandlerThread handlerThreadA02 = ((C1BC) C272118f.A01(16458)).A02("rtc_bg", EnumC275419y.A05.androidThreadPriority);
            this.A01 = handlerThreadA02;
            handlerThreadA02.start();
            Looper looper = handlerThreadA02.getLooper();
            if (looper == null) {
                throw AnonymousClass001.A0O();
            }
            this.A00 = new Handler(looper);
            c78353kW = C78343kV.A03;
            str = "Using background handler for rsys";
        } else {
            this.A00 = (Handler) AbstractC272018e.A05(16396);
            c78353kW = C78343kV.A03;
            str = "Using main thread handler for rsys";
        }
        c78353kW.A05("RsysHandlerWrapper", str, new Object[0]);
    }
}
