package p000X;

import android.view.View;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;

/* renamed from: X.TcG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58762TcG implements LifecycleEventObserver {
    public final /* synthetic */ View A00;
    public final /* synthetic */ PausableMonotonicFrameClock A01;
    public final /* synthetic */ Recomposer A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ C4D0 A04;

    public C58762TcG(View view, PausableMonotonicFrameClock pausableMonotonicFrameClock, Recomposer recomposer, C03G c03g, C4D0 c4d0) {
        this.A04 = c4d0;
        this.A01 = pausableMonotonicFrameClock;
        this.A02 = recomposer;
        this.A03 = c03g;
        this.A00 = view;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        InterfaceC89104Dm interfaceC89104DmA01;
        boolean z;
        switch (event.ordinal()) {
            case 0:
                C4D0 c4d0 = this.A04;
                Integer num = C0RG.A0N;
                C03G c03g = this.A03;
                AbstractC42681u7.A02(num, null, new C22715AqH(this.A00, lifecycleOwner, this, this.A02, c03g, null, 2), c4d0, 1);
                return;
            case 1:
                PausableMonotonicFrameClock pausableMonotonicFrameClock = this.A01;
                if (pausableMonotonicFrameClock != null) {
                    C58390TCq c58390TCq = pausableMonotonicFrameClock.A00;
                    synchronized (c58390TCq.A03) {
                        synchronized (c58390TCq.A03) {
                            z = c58390TCq.A02;
                        }
                        if (!z) {
                            List list = c58390TCq.A00;
                            c58390TCq.A00 = c58390TCq.A01;
                            c58390TCq.A01 = list;
                            c58390TCq.A02 = true;
                            int size = list.size();
                            for (int i = 0; i < size; i++) {
                                ((InterfaceC09350Kg) list.get(i)).resumeWith(C0Es.A00);
                            }
                            list.clear();
                        }
                    }
                }
                Recomposer recomposer = this.A02;
                synchronized (recomposer.A0A) {
                    if (recomposer.A0M) {
                        recomposer.A0M = false;
                        interfaceC89104DmA01 = Recomposer.A01(recomposer);
                    } else {
                        interfaceC89104DmA01 = null;
                    }
                }
                if (interfaceC89104DmA01 != null) {
                    interfaceC89104DmA01.resumeWith(C0Es.A00);
                    return;
                }
                return;
            case 2:
            case 3:
            case 6:
                return;
            case 4:
                Recomposer recomposer2 = this.A02;
                synchronized (recomposer2.A0A) {
                    recomposer2.A0M = true;
                }
                return;
            case 5:
                this.A02.A0O();
                return;
            default:
                throw C18N.A16();
        }
    }
}
