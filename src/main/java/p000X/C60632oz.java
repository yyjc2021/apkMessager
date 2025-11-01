package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60632oz {
    public static final Map A0D = new HashMap();
    public ServiceConnection A00;
    public IInterface A01;
    public boolean A02;
    public final Context A03;
    public final Intent A04;
    public final C60612ox A06;
    public final C60622oy A0C;
    public final List A09 = new ArrayList();
    public final Set A0A = new HashSet();
    public final Object A07 = new Object();
    public final IBinder.DeathRecipient A05 = new IBinder.DeathRecipient() { // from class: X.2p0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C60632oz c60632oz = this.A00;
            C60612ox c60612ox = c60632oz.A06;
            c60612ox.A03(AbstractC44809L6o.A00(534), C18N.A1Z());
            c60632oz.A08.get();
            c60612ox.A03(AbstractC44809L6o.A00(168), "SplitInstallService");
            List<AbstractRunnableC59741Twc> list = c60632oz.A09;
            for (AbstractRunnableC59741Twc abstractRunnableC59741Twc : list) {
                RemoteException remoteException = new RemoteException(String.valueOf("SplitInstallService").concat(" : Binder has died."));
                AnonymousClass415 anonymousClass415 = abstractRunnableC59741Twc.A00;
                if (anonymousClass415 != null) {
                    anonymousClass415.A04(remoteException);
                }
            }
            list.clear();
            synchronized (c60632oz.A07) {
                C60632oz.A00(c60632oz);
            }
        }
    };
    public final AtomicInteger A0B = new AtomicInteger(0);
    public final WeakReference A08 = new WeakReference(null);

    public C60632oz(Context context, Intent intent, C60612ox c60612ox, C60622oy c60622oy) {
        this.A03 = context;
        this.A06 = c60612ox;
        this.A04 = intent;
        this.A0C = c60622oy;
    }

    public static final void A00(C60632oz c60632oz) {
        Set set = c60632oz.A0A;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((AnonymousClass415) it.next()).A04(new RemoteException(String.valueOf("SplitInstallService").concat(" : Binder has died.")));
        }
        set.clear();
    }

    public final Handler A01() {
        Handler handler;
        Map map = A0D;
        synchronized (map) {
            if (!map.containsKey("SplitInstallService")) {
                map.put("SplitInstallService", AnonymousClass001.A0A(new HandlerThread("SplitInstallService", 10)));
            }
            handler = (Handler) map.get("SplitInstallService");
        }
        return handler;
    }

    public final void A02(AnonymousClass415 anonymousClass415) {
        synchronized (this.A07) {
            this.A0A.remove(anonymousClass415);
        }
        A01().post(new AbstractRunnableC59741Twc() { // from class: X.37I
            public static final String __redex_internal_original_name = "zzz";

            @Override // p000X.AbstractRunnableC59741Twc
            public final void A01() {
                C60632oz c60632oz = this.A00;
                synchronized (c60632oz.A07) {
                    AtomicInteger atomicInteger = c60632oz.A0B;
                    if (atomicInteger.get() <= 0 || atomicInteger.decrementAndGet() <= 0) {
                        if (c60632oz.A01 != null) {
                            c60632oz.A06.A03(AbstractC44809L6o.A00(281), new Object[0]);
                            c60632oz.A03.unbindService(c60632oz.A00);
                            c60632oz.A02 = false;
                            c60632oz.A01 = null;
                            c60632oz.A00 = null;
                        }
                        C60632oz.A00(c60632oz);
                    } else {
                        c60632oz.A06.A03(AbstractC44809L6o.A00(242), new Object[0]);
                    }
                }
            }
        });
    }

    public final void A03(AnonymousClass415 anonymousClass415, AbstractRunnableC59741Twc abstractRunnableC59741Twc) {
        A01().post(new SSK(abstractRunnableC59741Twc.A00, anonymousClass415, this, abstractRunnableC59741Twc));
    }
}
