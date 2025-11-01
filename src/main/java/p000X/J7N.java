package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;

/* loaded from: classes8.dex */
public final class J7N {
    public C273418w A00;
    public C273418w A01;
    public C118825ig A02;
    public Boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(boolean z) {
        Handler handler;
        Runnable runnableC43041KVp;
        if (Build.VERSION.SDK_INT >= 34) {
            C273418w.A0G(this.A00);
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36318724494932089L)) {
                JPU jpu = (JPU) C273418w.A0D(this.A01);
                Context context = this.A02.A00;
                C24750yX.A0C(context);
                Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
                if (activity == null) {
                    return;
                }
                handler = new Handler(activity.getMainLooper());
                runnableC43041KVp = new RunnableC43047KVv(activity, jpu, z);
            } else {
                Boolean bool = this.A03;
                if (bool != null && bool.equals(Boolean.valueOf(z))) {
                    return;
                }
                this.A03 = Boolean.valueOf(z);
                Activity activity2 = (Activity) AnonymousClass039.A00(this.A02.A00, Activity.class);
                if (activity2 == null) {
                    return;
                }
                handler = new Handler(activity2.getMainLooper());
                runnableC43041KVp = new RunnableC43041KVp(activity2, this, z);
            }
        }
        handler.post(runnableC43041KVp);
    }
}
