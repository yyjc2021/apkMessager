package p000X;

import android.app.ActivityManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.4us */
/* loaded from: classes4.dex */
public final class C104434us implements C45X {
    public Intent A00;
    public Handler A01;
    public Messenger A02;
    public C4EB A03;
    public final C49Y A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C104454uu A07;
    public final String A09;
    public final InterfaceC12750aj A0D;
    public final C1BZ A0F;
    public final C0M4 A0G;
    public final InterfaceC12750aj A0H;
    public final ConcurrentMap A0B = new ConcurrentHashMap();
    public final ConcurrentMap A0C = new ConcurrentHashMap();
    public final ConcurrentMap A0A = new ConcurrentHashMap();
    public final Runnable A08 = new Runnable() { // from class: X.4ut
        public static final String __redex_internal_original_name = "PeerProcessManagerImpl$1";
        public int A00 = 0;

        @Override // java.lang.Runnable
        public void run() throws Exception {
            C104434us c104434us = this.A01;
            Intent intent = c104434us.A00;
            if (intent != null) {
                Handler handler = c104434us.A01;
                if (handler != null) {
                    int i = this.A00 + 1;
                    this.A00 = i;
                    if (i < 5) {
                        C104434us.A03(c104434us);
                        long j = (1 << this.A00) * 1000;
                        if (j > 60000) {
                            j = 60000;
                        }
                        c104434us.A01.postDelayed(c104434us.A08, j);
                        return;
                    }
                    try {
                        c104434us.A04.Cur(intent);
                        return;
                    } catch (Exception e) {
                        if (!(e.getCause() instanceof DeadObjectException)) {
                            throw e;
                        }
                        ((C35261ff) c104434us.A05.get()).A01("multiprocess_broadcast_failed_dead_object");
                        return;
                    }
                }
                Preconditions.checkNotNull(handler);
            } else {
                Preconditions.checkNotNull(intent);
            }
            throw C0RU.createAndThrow();
        }
    };
    public final boolean A0E = true;

    public C104434us(C49Y c49y, C1BZ c1bz, C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, String str, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2) {
        this.A09 = str;
        this.A04 = c49y;
        this.A0H = interfaceC12750aj;
        this.A0F = c1bz;
        this.A06 = c0m4;
        this.A0G = c0m42;
        this.A0D = interfaceC12750aj2;
        this.A05 = c0m43;
        int iIntValue = ((Number) interfaceC12750aj.get()).intValue();
        C17890lF c17890lFA00 = C17890lF.A00();
        C24750yX.A0C(c17890lFA00);
        this.A07 = new C104454uu(null, c17890lFA00, iIntValue);
    }

    public static C104454uu A00(Message message, C104434us c104434us) {
        ActivityManager.RunningAppProcessInfo next;
        C17890lF c17890lF;
        String str;
        int i = message.arg1;
        ConcurrentMap concurrentMap = c104434us.A0B;
        C104454uu c104454uu = (C104454uu) AbstractC93744aC.A0h(concurrentMap, i);
        if (c104454uu == null && c104434us.A0E) {
            Integer numValueOf = Integer.valueOf(i);
            String str2 = c104434us.A09;
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) C273418w.A0D(c104434us.A0F.A00)).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                runningAppProcesses = C18N.A0c();
            }
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.pid == i) {
                    break;
                }
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = next;
            if (runningAppProcessInfo == null || (str = runningAppProcessInfo.processName) == null || str.length() == 0) {
                c17890lF = new C17890lF();
            } else {
                c17890lF = C17890lF.A01(str);
                C24750yX.A0F(c17890lF);
            }
            C18960nH.A0O("PeerProcessManagerImpl", "Message from unknown process: %d, probably the message's arg1 is not set to the pid of source process. Message details: %s, peer infos: %s, ActionName: %s, ProcessName: %s", numValueOf, message, concurrentMap, str2, c17890lF.toString());
        }
        return c104454uu;
    }

    public static void A01(final C104454uu c104454uu, C104434us c104434us) throws RemoteException {
        final Message messageObtain;
        c104434us.A0B.put(Integer.valueOf(c104454uu.A01), c104454uu);
        Iterator itA0v = C18O.A0v(c104434us.A0C);
        while (itA0v.hasNext()) {
            C4uf c4uf = ((C104324uh) itA0v.next()).A00;
            ImmutableSet immutableSet = c4uf.A03;
            if (!immutableSet.isEmpty()) {
                synchronized (c4uf) {
                    messageObtain = Message.obtain((Handler) null, 1000000000);
                    Bundle data = messageObtain.getData();
                    ArrayList<? extends Parcelable> arrayListA0t = AnonymousClass001.A0t();
                    ArrayList<? extends Parcelable> arrayListA0t2 = AnonymousClass001.A0t();
                    ArrayList<Integer> arrayListA0t3 = AnonymousClass001.A0t();
                    C4GG it = immutableSet.iterator();
                    while (it.hasNext()) {
                        C79S c79s = (C79S) it.next();
                        arrayListA0t2.add(c79s.A01);
                        AnonymousClass001.A1J(arrayListA0t3, c79s.A00);
                        Bundle bundleA0G = C18N.A0G();
                        c79s.A02(bundleA0G);
                        arrayListA0t.add(bundleA0G);
                    }
                    data.putParcelableArrayList("__BASE_URIS__", arrayListA0t2);
                    data.putIntegerArrayList("__PRIORITIES__", arrayListA0t3);
                    data.putParcelableArrayList("__ROLES_DATA__", arrayListA0t);
                }
                final C104434us c104434us2 = c4uf.A02;
                messageObtain.arg1 = c104434us2.A07.A01;
                c104434us2.A01.post(new Runnable() { // from class: X.5J6
                    public static final String __redex_internal_original_name = "PeerProcessManagerImpl$6";

                    @Override // java.lang.Runnable
                    public void run() throws RemoteException {
                        try {
                            c104454uu.A00.send(messageObtain);
                        } catch (RemoteException e) {
                            if (e instanceof DeadObjectException) {
                                C104434us.A02(c104454uu, c104434us2);
                            } else {
                                C0NH c0nhA0I = C18N.A0I(c104434us2.A06);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("RemoteException occurred when sending the message to peer ");
                                c0nhA0I.softReport("PeerProcessManager", AnonymousClass001.A0b(c104454uu.A02, sbA0k), e);
                            }
                        }
                    }
                });
            }
        }
        try {
            c104454uu.A00.getBinder().linkToDeath(new C5J7(c104454uu, c104434us), 0);
        } catch (RemoteException unused) {
            A02(c104454uu, c104434us);
        }
    }

    public static void A02(C104454uu c104454uu, C104434us c104434us) {
        Set<C79S> set;
        if (c104434us.A0B.remove(Integer.valueOf(c104454uu.A01)) != null) {
            Iterator itA0v = C18O.A0v(c104434us.A0C);
            while (itA0v.hasNext()) {
                C4uf c4uf = ((C104324uh) itA0v.next()).A00;
                Class cls = c4uf.A04;
                C17890lF c17890lF = c104454uu.A02;
                synchronized (c4uf) {
                    Map map = c4uf.A07;
                    set = (Set) map.get(c104454uu);
                    if (set != null && !set.isEmpty()) {
                        for (C79S c79s : set) {
                            c79s.A00();
                            Map map2 = c4uf.A06;
                            Uri uri = c79s.A01;
                            SortedSet sortedSet = (SortedSet) map2.get(uri);
                            if (sortedSet == null) {
                                C18960nH.A0B(cls, "Invalid state: there should be roles for base uri %s when %s disconnected.", uri, c17890lF);
                                C0NH c0nhA0I = C18N.A0I(c4uf.A00);
                                String simpleName = cls.getSimpleName();
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Invalid state: there should be roles for base uri ");
                                sbA0k.append(uri);
                                sbA0k.append(" when ");
                                sbA0k.append(c17890lF);
                                c0nhA0I.DBI(simpleName, AnonymousClass001.A0e(" disconnected.", sbA0k));
                            } else {
                                sortedSet.remove(c79s);
                                if (sortedSet.isEmpty()) {
                                    map2.remove(uri);
                                }
                            }
                        }
                    }
                    map.remove(c104454uu);
                }
                if (set != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        C4uf.A00(Uri.withAppendedPath(((C79S) it.next()).A01, "disconnected"), c4uf, false);
                    }
                }
            }
        }
    }

    public static void A03(C104434us c104434us) {
        try {
            c104434us.A04.Cur(c104434us.A00);
        } catch (Exception e) {
            C0NH c0nhA0I = C18N.A0I(c104434us.A06);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Exception occurred when sending peer init intent; peer info: ");
            sbA0k.append(c104434us.A07);
            sbA0k.append("; intent: ");
            c0nhA0I.softReport("PeerProcessManager", AnonymousClass001.A0b(c104434us.A00, sbA0k), e);
        }
    }

    @Override // p000X.C45X
    public String BEC() {
        return "PeerProcessManagerImpl";
    }

    @Override // p000X.C45X
    public void init() {
        int iA03 = C0DX.A03(-883894635);
        final Looper looper = ((HandlerThread) this.A0G.get()).getLooper();
        C0OO.A00(looper);
        this.A02 = new Messenger(new Handler(looper) { // from class: X.4uv
            @Override // android.os.Handler
            public void handleMessage(Message message) throws RemoteException {
                C104324uh c104324uh;
                C104454uu c104454uuA00;
                boolean z;
                int i = message.what;
                if (i == 0) {
                    C104454uu c104454uuA002 = C104454uu.A00(message.getData());
                    C104434us c104434us = this;
                    if (c104434us.A0B.containsKey(Integer.valueOf(c104454uuA002.A01))) {
                        return;
                    }
                    C104434us.A01(c104454uuA002, c104434us);
                    return;
                }
                C104434us c104434us2 = this;
                if (i == 1) {
                    C104454uu c104454uuA003 = C104434us.A00(message, c104434us2);
                    if (c104454uuA003 != null) {
                        C104434us.A02(c104454uuA003, c104434us2);
                        return;
                    }
                    return;
                }
                ConcurrentMap concurrentMap = c104434us2.A0A;
                synchronized (concurrentMap) {
                    c104324uh = (C104324uh) AbstractC93744aC.A0h(concurrentMap, message.what);
                }
                if (c104324uh == null || (c104454uuA00 = C104434us.A00(message, c104434us2)) == null) {
                    return;
                }
                Bundle data = message.getData();
                C4uf c4uf = c104324uh.A00;
                ClassLoader classLoader = c4uf.A05;
                if (classLoader != null) {
                    data.setClassLoader(classLoader);
                }
                switch (message.what) {
                    case 1000000000:
                        synchronized (c4uf) {
                            ArrayList parcelableArrayList = data.getParcelableArrayList("__BASE_URIS__");
                            ArrayList<Integer> integerArrayList = data.getIntegerArrayList("__PRIORITIES__");
                            ArrayList parcelableArrayList2 = data.getParcelableArrayList("__ROLES_DATA__");
                            Preconditions.checkNotNull(parcelableArrayList);
                            Preconditions.checkNotNull(integerArrayList);
                            Preconditions.checkNotNull(parcelableArrayList2);
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                                C79S c79sA00 = c4uf.A01.A00((Uri) parcelableArrayList.get(i2), integerArrayList.get(i2).intValue());
                                if (c79sA00 != null) {
                                    c79sA00.A01((Bundle) parcelableArrayList2.get(i2));
                                    hashSetA0x.add(c79sA00);
                                }
                            }
                            C4uf.A01(c4uf, c104454uuA00, hashSetA0x);
                        }
                        return;
                    case 1000000001:
                        Uri uri = (Uri) data.getParcelable("__STATE_URI__");
                        Preconditions.checkNotNull(uri);
                        synchronized (c4uf) {
                            Set set = (Set) c4uf.A07.get(c104454uuA00);
                            if (set == null) {
                                return;
                            }
                            Iterator it = set.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    C79S c79s = (C79S) it.next();
                                    if (C4uf.A02(uri, c79s.A01)) {
                                        c79s.A01(data);
                                        z = true;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                C4uf.A00(uri, c4uf, false);
                                return;
                            }
                            return;
                        }
                    default:
                        return;
                }
            }
        });
        this.A01 = new Handler(looper);
        C104454uu c104454uu = this.A07;
        c104454uu.A00 = this.A02;
        C1Dq c1Dq = new C1Dq((C4DX) this.A04);
        String str = this.A09;
        c1Dq.A05(new C44854L8q(this, 5), str);
        c1Dq.A04(this.A01);
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A03 = c28301DrA02;
        c28301DrA02.Cm1();
        Intent intent = new Intent(str);
        this.A00 = intent;
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_messenger", c104454uu.A00);
        bundle.putInt("key_pid", c104454uu.A01);
        bundle.putString("key_process_name", c104454uu.A02.A00);
        intent.putExtra("peer_info", bundle);
        this.A01.post(new RunnableC104474uw(this));
        C0DX.A09(1868955547, iA03);
    }
}
