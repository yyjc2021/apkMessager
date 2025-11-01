package p000X;

import java.util.Comparator;
import java.util.concurrent.FutureTask;

/* renamed from: X.0gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16090gT implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Runnable runnable = (Runnable) obj;
        Runnable runnable2 = (Runnable) obj2;
        C24750yX.A0G(runnable, 0);
        C24750yX.A0G(runnable2, 1);
        boolean z = runnable instanceof FutureTask;
        if (!z && !(runnable2 instanceof FutureTask)) {
            if (runnable instanceof AbstractRunnableC08330Et) {
                runnable = ((AbstractRunnableC08330Et) runnable).A00;
            }
            AbstractRunnableC16000gK abstractRunnableC16000gK = (AbstractRunnableC16000gK) runnable;
            if (runnable2 instanceof AbstractRunnableC08330Et) {
                runnable2 = ((AbstractRunnableC08330Et) runnable2).A00;
            }
            int i = abstractRunnableC16000gK.A00;
            int i2 = ((AbstractRunnableC16000gK) runnable2).A00;
            if (i < i2) {
                return -1;
            }
            if (i == i2) {
                return 0;
            }
        } else if (!(runnable2 instanceof FutureTask) || z) {
            return -1;
        }
        return 1;
    }
}
