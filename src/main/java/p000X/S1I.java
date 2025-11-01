package p000X;

import android.os.Handler;
import android.os.Message;
import android.util.SparseIntArray;
import com.facebook.stall.contframes.ContiguousFramesTracker;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class S1I extends Handler {
    public WeakReference A00;

    @Override // android.os.Handler
    public void handleMessage(Message message) throws NoSuchMethodException, SecurityException {
        int i;
        C24750yX.A0G(message, 0);
        C56326S0u c56326S0u = (C56326S0u) this.A00.get();
        if (c56326S0u != null) {
            int i2 = message.what;
            if (i2 == 0) {
                c56326S0u.A03(message.arg1);
                return;
            }
            if (i2 == 1) {
                i = message.arg1;
            } else {
                if (i2 != 2) {
                    throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Unexpected message for StallSessionHandler ", i2));
                }
                Object obj = message.obj;
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.stall.dataprovider.base.QuickEventStallSession");
                S1H s1h = (S1H) obj;
                Thread thread = C56326S0u.A0I;
                i = s1h.A00;
                if (c56326S0u.A06.get(i) == 0) {
                    return;
                }
                if (!((C1GO) c56326S0u.A09.get()).A0I()) {
                    sendMessageDelayed(obtainMessage(2, s1h), c56326S0u.A00);
                    return;
                }
            }
            SparseIntArray sparseIntArray = c56326S0u.A06;
            sparseIntArray.delete(i);
            if (sparseIntArray.size() == 0) {
                if (c56326S0u.A03) {
                    c56326S0u.A01().A01();
                    c56326S0u.A03 = false;
                }
                C57170Shs c57170Shs = c56326S0u.A02;
                if (c57170Shs == null) {
                    throw AnonymousClass001.A0O();
                }
                C56326S0u.A00(c57170Shs);
            }
            if (sparseIntArray.size() == 0) {
                if (c56326S0u.A0B) {
                    c56326S0u.A08.get();
                }
                if (c56326S0u.A0C) {
                    ContiguousFramesTracker contiguousFramesTracker = (ContiguousFramesTracker) c56326S0u.A0A.get();
                    ECF.A0M(contiguousFramesTracker.mAndroidThreadUtil).A04(new RunnableC59673Tv7(contiguousFramesTracker, C1BN.A01()));
                }
            }
        }
    }
}
