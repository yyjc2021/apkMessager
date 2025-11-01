package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class NG8 {
    public static final Map A0D = AnonymousClass001.A0w();
    public Context A00;
    public Intent A01;
    public ServiceConnection A02;
    public IBinder.DeathRecipient A03;
    public IInterface A04;
    public C48644NEd A05;
    public NBA A06;
    public Object A07;
    public WeakReference A08;
    public List A09;
    public Set A0A;
    public AtomicInteger A0B;
    public boolean A0C;

    public static final void A00(NG8 ng8) {
        Set set = ng8.A0A;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((AnonymousClass415) it.next()).A04(AbstractC44813L6s.A08("AppUpdateService"));
        }
        set.clear();
    }

    public final Handler A01() {
        Handler handler;
        Map map = A0D;
        synchronized (map) {
            if (!map.containsKey("AppUpdateService")) {
                map.put("AppUpdateService", AnonymousClass001.A0A(new HandlerThread("AppUpdateService", 10)));
            }
            handler = (Handler) map.get("AppUpdateService");
        }
        return handler;
    }

    public final void A02(AnonymousClass415 anonymousClass415) {
        synchronized (this.A07) {
            this.A0A.remove(anonymousClass415);
        }
        A01().post(new MDX(this));
    }
}
