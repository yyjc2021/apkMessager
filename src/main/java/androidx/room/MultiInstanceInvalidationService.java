package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import java.util.Map;
import p000X.C18N;
import p000X.LIE;

/* loaded from: classes9.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int A00;
    public final Map A02 = C18N.A10();
    public final RemoteCallbackList A01 = new LIE(this);
    public final MultiInstanceInvalidationService$binder$1 A03 = new MultiInstanceInvalidationService$binder$1(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.A03;
    }
}
