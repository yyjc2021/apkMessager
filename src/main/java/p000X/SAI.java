package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SAI extends MYR {
    public static long A01;
    public static final C57670Ssw A02 = new C57670Ssw();
    public static final SAI A03 = new SAI();
    public final C57142Sgu A00;

    public SAI() {
        HandlerThread handlerThread = new HandlerThread("PushTokenRefresherJobLogic");
        AbstractC11190Tg.A00(handlerThread);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        if (looper == null) {
            throw AnonymousClass001.A0O();
        }
        TK2 tk2 = TK2.A00;
        C24750yX.A0G(tk2, 2);
        C57142Sgu c57142Sgu = new C57142Sgu();
        c57142Sgu.A01 = tk2;
        c57142Sgu.A00 = new Handler(looper);
        c57142Sgu.A02 = new AtomicReference();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c57142Sgu;
    }

    @Override // p000X.MYR
    public boolean A01(int i) {
        C57142Sgu c57142Sgu = this.A00;
        AtomicReference atomicReference = c57142Sgu.A02;
        TwE twE = (TwE) atomicReference.get();
        if (twE == null) {
            return false;
        }
        twE.A02 = true;
        c57142Sgu.A00.removeCallbacks(twE);
        C1GT.A00(atomicReference, twE, null);
        return true;
    }

    @Override // p000X.MYR
    public boolean A02(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
        C57142Sgu c57142Sgu = this.A00;
        TwE twE = new TwE(interfaceC50450OTf, c57142Sgu.A01, c57142Sgu);
        c57142Sgu.A02.set(twE);
        c57142Sgu.A00.post(twE);
        return true;
    }
}
