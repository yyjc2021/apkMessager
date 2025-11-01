package p000X;

import android.os.RemoteException;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Nce, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48882Nce implements Observer {
    public LiveData A00;
    public Function1 A01;

    @Override // androidx.lifecycle.Observer
    public void onChanged(Object obj) {
        try {
            this.A01.invoke(obj);
        } catch (RemoteException e) {
            Log.wtf("com.facebook.fbpay.w3c.FBPayObservable", "Callback invocation failed", e);
            this.A00.removeObserver(this);
        }
    }
}
