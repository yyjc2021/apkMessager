package p000X;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;

/* renamed from: X.TnY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59391TnY implements C4LW {
    public Lifecycle A00;
    public U9U A01;

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        Looper mainLooper = Looper.getMainLooper();
        if (!AbstractC165637oT.A1W(mainLooper)) {
            new Handler(mainLooper).post(new RunnableC59657Tun(this, th));
            return;
        }
        U9U u9u = this.A01;
        if (u9u != null) {
            u9u.onFailure(th);
        }
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        Looper mainLooper = Looper.getMainLooper();
        if (!AbstractC165637oT.A1W(mainLooper)) {
            new Handler(mainLooper).post(new RunnableC59658Tuo(this, obj));
            return;
        }
        if (obj == null) {
            U9U u9u = this.A01;
            if (u9u != null) {
                u9u.onFailure(AnonymousClass001.A0T("Unexpected null"));
                return;
            }
            return;
        }
        U9U u9u2 = this.A01;
        if (u9u2 != null) {
            u9u2.onSuccess(obj);
        }
    }
}
