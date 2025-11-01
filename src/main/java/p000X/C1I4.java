package p000X;

import android.content.Context;
import com.facebook.device.DeviceConditionHelper;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1I4 */
/* loaded from: classes2.dex */
public final class C1I4 extends L79 implements C4IL {
    public final C273418w A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1I4(Context context, C4EH c4eh) {
        super(c4eh, new C1I5(context, c4eh));
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c4eh, 2);
        AbstractC272018e.A05(100914);
        this.A00 = C273518x.A00(16809);
    }

    @Override // p000X.C4IL
    public void Cer(DeviceConditionHelper deviceConditionHelper) {
        if (deviceConditionHelper.A02(false)) {
            AtomicReference atomicReference = this.A03;
            Future future = (Future) atomicReference.get();
            if (future == null || !future.isDone()) {
                return;
            }
            try {
                C54912ca c54912ca = (C54912ca) future.get();
                if ((c54912ca == null || c54912ca.A01) && C1GT.A00(atomicReference, future, null)) {
                    A00();
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }
}
