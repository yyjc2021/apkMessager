package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.PowerManager;
import com.facebook.inject.FbInjector;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.4gd */
/* loaded from: classes4.dex */
public final class C97074gd {
    public final PowerManager A00;
    public final AnonymousClass403 A01;
    public volatile Boolean A02;

    public C97074gd() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = (PowerManager) C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131204);
        InterfaceC161967hy interfaceC161967hy = new InterfaceC161967hy() { // from class: X.4ge
            @Override // p000X.InterfaceC161967hy
            public void COB(Intent intent, Collection collection) {
                boolean zEquals = "android.intent.action.SCREEN_ON".equals(intent.getAction());
                C97074gd c97074gd = this.A00;
                synchronized (c97074gd) {
                    c97074gd.A02 = Boolean.valueOf(zEquals);
                }
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ((InterfaceC162027i4) it.next()).CRj(zEquals);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.setPriority(999);
        this.A01 = new AnonymousClass403(contextA00, intentFilter, interfaceC161967hy);
    }

    public synchronized void A00(Handler handler, InterfaceC162027i4 interfaceC162027i4) {
        this.A01.A02(handler, interfaceC162027i4);
    }

    public void A01(InterfaceC162027i4 interfaceC162027i4) {
        A00(null, interfaceC162027i4);
    }

    public synchronized void A02(InterfaceC162027i4 interfaceC162027i4) {
        boolean z;
        AnonymousClass403 anonymousClass403 = this.A01;
        anonymousClass403.A03(interfaceC162027i4);
        synchronized (anonymousClass403) {
            z = !anonymousClass403.A04.isEmpty();
        }
        if (z) {
            this.A02 = null;
        }
    }

    public boolean A03() {
        synchronized (this) {
            if (this.A02 == null) {
                return this.A00.isScreenOn();
            }
            return Boolean.TRUE.equals(this.A02);
        }
    }
}
