package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.403, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass403 {
    public C0M4 A00;
    public final Context A01;
    public final IntentFilter A02;
    public final InterfaceC161967hy A03;
    public final List A04 = AbstractC29301Ir.A01(3);
    public final boolean A05;

    public AnonymousClass403(Context context, IntentFilter intentFilter, InterfaceC161967hy interfaceC161967hy) {
        this.A03 = interfaceC161967hy;
        this.A02 = intentFilter;
        if (context == null) {
            Preconditions.checkNotNull(context);
            throw C0RU.createAndThrow();
        }
        this.A01 = context.getApplicationContext();
        this.A00 = new C271918d(82743);
        this.A05 = AbstractC56892gj.A00;
    }

    private synchronized C97104gg A00(Looper looper) {
        for (C97104gg c97104gg : this.A04) {
            if (c97104gg.A01 == looper) {
                return c97104gg;
            }
        }
        return null;
    }

    public synchronized List A01(Looper looper) {
        C97104gg c97104ggA00;
        if (looper == null) {
            looper = Looper.getMainLooper();
        }
        c97104ggA00 = A00(looper);
        return c97104ggA00 == null ? Collections.emptyList() : new ArrayList(c97104ggA00.A02);
    }

    public synchronized void A02(Handler handler, Object obj) {
        if (obj == null) {
            Preconditions.checkNotNull(obj);
            throw C0RU.createAndThrow();
        }
        final Looper mainLooper = handler == null ? Looper.getMainLooper() : handler.getLooper();
        C97104gg c97104ggA00 = A00(mainLooper);
        if (c97104ggA00 != null) {
            c97104ggA00.A02.add(obj);
        } else {
            final InterfaceC161967hy interfaceC161967hy = this.A03;
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver(mainLooper, interfaceC161967hy, this) { // from class: X.4gf
                public final Looper A00;
                public final InterfaceC161967hy A01;
                public final AnonymousClass403 A02;

                {
                    this.A01 = interfaceC161967hy;
                    this.A02 = this;
                    if (mainLooper != null) {
                        this.A00 = mainLooper;
                    } else {
                        Preconditions.checkNotNull(mainLooper);
                        throw C0RU.createAndThrow();
                    }
                }

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    int i;
                    int iA01 = C0DX.A01(368015069);
                    List listA01 = this.A02.A01(this.A00);
                    if (listA01 == null || listA01.isEmpty()) {
                        i = -596845534;
                    } else {
                        this.A01.COB(intent, listA01);
                        i = 1803864619;
                    }
                    C0DX.A0D(i, iA01, intent);
                }
            };
            this.A04.add(new C97104gg(broadcastReceiver, mainLooper, obj));
            IntentFilter intentFilter = this.A02;
            if (this.A05) {
                C97114gh c97114gh = (C97114gh) this.A00.get();
                c97114gh.A02(this.A01, intentFilter, null);
                c97114gh.A01(broadcastReceiver, handler);
            } else {
                C03Z.A01(broadcastReceiver, this.A01, intentFilter, handler, null, true);
            }
        }
    }

    public synchronized void A03(Object obj) {
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            C97104gg c97104gg = (C97104gg) it.next();
            List list = c97104gg.A02;
            if (list.remove(obj) && list.isEmpty()) {
                BroadcastReceiver broadcastReceiver = c97104gg.A00;
                if (this.A05) {
                    C97114gh c97114gh = (C97114gh) this.A00.get();
                    c97114gh.A00(broadcastReceiver);
                    if (c97114gh.A03()) {
                        Context context = this.A01;
                        C24750yX.A0G(context, 0);
                        context.unregisterReceiver(c97114gh);
                    }
                } else {
                    this.A01.unregisterReceiver(broadcastReceiver);
                }
                it.remove();
            }
        }
    }
}
