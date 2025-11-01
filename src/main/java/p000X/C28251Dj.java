package p000X;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Dj */
/* loaded from: classes2.dex */
public final class C28251Dj extends C4DX {
    public final C28291Dn A00;

    public C28251Dj() {
        super((Handler) C272118f.A01(65617));
        this.A00 = (C28291Dn) C272118f.A01(131200);
    }

    @Override // p000X.C4DX
    public void A00(BroadcastReceiver broadcastReceiver) {
        this.A00.A01(broadcastReceiver);
    }

    @Override // p000X.C4DX
    public void A01(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler) {
        Looper looper;
        C28291Dn c28291Dn = this.A00;
        if (handler == null || (looper = handler.getLooper()) == null) {
            c28291Dn.A01.A01(broadcastReceiver, intentFilter);
            return;
        }
        Map map = c28291Dn.A05;
        synchronized (map) {
            long id = looper.getThread().getId();
            Map map2 = c28291Dn.A04;
            Long lValueOf = Long.valueOf(id);
            C1TB c1tb = (C1TB) map2.get(lValueOf);
            if (c1tb == null) {
                c1tb = new C1TB(looper, c28291Dn, id);
                map2.put(lValueOf, c1tb);
            }
            c1tb.A01.getAndIncrement();
            C1TC c1tc = new C1TC(broadcastReceiver, intentFilter, c1tb, id);
            List listA01 = (List) map.get(broadcastReceiver);
            if (listA01 == null) {
                listA01 = AbstractC29301Ir.A01(1);
                map.put(broadcastReceiver, listA01);
            }
            listA01.add(intentFilter);
            for (int i = 0; i < intentFilter.countActions(); i++) {
                String action = intentFilter.getAction(i);
                Map map3 = c28291Dn.A03;
                List listA012 = (List) map3.get(action);
                if (listA012 == null) {
                    listA012 = AbstractC29301Ir.A01(1);
                    map3.put(action, listA012);
                }
                listA012.add(c1tc);
            }
        }
    }

    @Override // p000X.C49Y
    public void Cur(Intent intent) {
        this.A00.A02(intent);
    }
}
