package p000X;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
public final class H88 implements C4LW {
    public WeakReference A00;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        AtomicLong atomicLong;
        Number number = (Number) obj;
        if (number == null || (atomicLong = (AtomicLong) this.A00.get()) == null) {
            return;
        }
        atomicLong.set(number.longValue());
    }
}
