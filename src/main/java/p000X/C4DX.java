package p000X;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.google.common.base.Preconditions;

/* renamed from: X.4DX */
/* loaded from: classes3.dex */
public abstract class C4DX implements C49Y {
    public final Handler A00;

    public C4DX(Handler handler) {
        this.A00 = handler;
    }

    public abstract void A00(BroadcastReceiver broadcastReceiver);

    public abstract void A01(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler);

    @Override // p000X.C49Y
    public C1Dq Bn0() {
        return new C1Dq(this);
    }

    @Override // p000X.C49Y
    public void Cus(String str) {
        if (str != null) {
            Cur(new Intent(str));
        } else {
            Preconditions.checkNotNull(str);
            throw C0RU.createAndThrow();
        }
    }
}
