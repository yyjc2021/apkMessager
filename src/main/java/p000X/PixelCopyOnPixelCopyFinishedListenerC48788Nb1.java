package p000X;

import android.os.ConditionVariable;
import android.view.PixelCopy;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Nb1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class PixelCopyOnPixelCopyFinishedListenerC48788Nb1 implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: $t */
    public final int f2823$t;
    public final Object A00;

    public PixelCopyOnPixelCopyFinishedListenerC48788Nb1(Object obj, int i) {
        this.f2823$t = i;
        this.A00 = obj;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        if (this.f2823$t != 0) {
            ((Function1) this.A00).invoke(Integer.valueOf(i));
        } else {
            ((ConditionVariable) this.A00).open();
        }
    }
}
