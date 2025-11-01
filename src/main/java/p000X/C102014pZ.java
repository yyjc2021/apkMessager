package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.4pZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C102014pZ implements InterfaceC163427kR {
    public final Handler A00 = Handler.createAsync(Looper.getMainLooper());

    @Override // p000X.InterfaceC163427kR
    public void ADt(Runnable runnable) {
        this.A00.removeCallbacks(runnable);
    }

    @Override // p000X.InterfaceC163427kR
    public void Cu5(Runnable delayInMillis, long runnable) {
        this.A00.postDelayed(delayInMillis, runnable);
    }
}
