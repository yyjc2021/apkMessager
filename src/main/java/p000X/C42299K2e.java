package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.K2e */
/* loaded from: classes8.dex */
public final class C42299K2e implements LifecycleEventObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f2347$t;
    public final Object A00;

    @NeverInline
    public C42299K2e(Object obj, int i) {
        this.f2347$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.f2347$t) {
            case 0:
                C24750yX.A0G(event, 1);
                if (event == Lifecycle.Event.ON_RESUME) {
                    C40889JWs c40889JWs = (C40889JWs) this.A00;
                    if (AbstractC41084Jbt.A00(c40889JWs.A03, c40889JWs.A04) != 0) {
                        c40889JWs.A00();
                        break;
                    }
                }
                break;
            case 1:
                C24750yX.A0G(event, 1);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ((GoogleDriveViewData) this.A00).A0E();
                    break;
                }
                break;
            default:
                if (AbstractC36436HSr.A0D(event, 1) == 3) {
                    ((EAP) this.A00).AOl();
                    break;
                }
                break;
        }
    }
}
