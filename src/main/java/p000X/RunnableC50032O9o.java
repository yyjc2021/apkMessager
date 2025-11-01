package p000X;

import android.os.Looper;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;

/* renamed from: X.O9o */
/* loaded from: classes9.dex */
public final class RunnableC50032O9o implements Runnable {
    public static final String __redex_internal_original_name = "ModernAsyncTask$3";
    public final /* synthetic */ OGJ A00;
    public final /* synthetic */ Object A01;

    public RunnableC50032O9o(OGJ ogj, Object obj) {
        this.A00 = ogj;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        OGJ ogj = this.A00;
        Object obj = this.A01;
        boolean z = ogj.A01.get();
        LLu lLu = ogj.A04;
        if (z || lLu.A04 != ogj) {
            if (lLu.A03 == ogj) {
                SystemClock.uptimeMillis();
                lLu.A03 = null;
                lLu.A04();
            }
        } else if (!((C0YU) lLu).A02) {
            SystemClock.uptimeMillis();
            lLu.A04 = null;
            Object obj2 = ((C0YU) lLu).A01;
            if (obj2 != null) {
                LiveData liveData = (LiveData) obj2;
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    liveData.setValue(obj);
                } else {
                    liveData.postValue(obj);
                }
            }
        }
        ogj.A03 = C0RG.A0C;
    }
}
