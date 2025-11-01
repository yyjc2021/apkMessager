package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.stats.ClassLoadingStats;
import com.facebook.common.perftest.PerfTestConfig;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Qq */
/* loaded from: classes2.dex */
public final class C30971Qq implements InterfaceC30961Qp {
    public int A00;
    public Set A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C0M4 A05;
    public final C0LI A06;
    public final String A07;
    public final List A08;
    public final ReadWriteLock A09;
    public final PerfTestConfig A0A;

    public C30971Qq() {
        C0LI c0li = (C0LI) C272118f.A01(16499);
        this.A08 = new ArrayList();
        this.A02 = false;
        this.A00 = 9000;
        this.A04 = false;
        this.A01 = null;
        this.A03 = false;
        this.A09 = new ReentrantReadWriteLock(true);
        this.A06 = c0li;
        String str = C17890lF.A00().A00;
        this.A07 = str == null ? XplatRemoteAsset.UNKNOWN : str;
        this.A0A = (PerfTestConfig) C272118f.A01(16474);
        this.A05 = new C271818c(16414);
    }

    @Override // p000X.InterfaceC30961Qp
    public int B7X() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02dc  */
    @Override // p000X.InterfaceC30961Qp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DKy(InterfaceC09780Mr interfaceC09780Mr) throws Throwable {
        Lock lock;
        Runnable runnable;
        Map mapEmptyMap;
        long j;
        Object objValueOf;
        ReadWriteLock readWriteLock = this.A09;
        readWriteLock.readLock().lock();
        try {
            if (!this.A03) {
                readWriteLock.writeLock().lock();
                try {
                    if (!this.A03) {
                        boolean zEquals = ConstantsKt.CAMERA_ID_BACK.equals(AbstractC12590aM.A02("facebook.PerfSocketEnabled"));
                        this.A02 = zEquals;
                        if (zEquals) {
                            int i = Integer.parseInt(AbstractC12590aM.A02("facebook.PerfSocketNumEvents"));
                            this.A01 = AnonymousClass001.A0x();
                            for (int i2 = 0; i2 < i; i2++) {
                                this.A01.add(AbstractC12590aM.A02(AbstractC10760Rg.A0V("facebook.PerfSocketEvent", i2)));
                            }
                            this.A00 = Integer.parseInt(AbstractC12590aM.A02("facebook.PerfSocketPort"));
                            this.A04 = ConstantsKt.CAMERA_ID_BACK.equals(AbstractC12590aM.A02("facebook.PerfSocketReqConfirm"));
                        }
                        if (!this.A02) {
                            boolean z = AbstractC28351Dx.A00;
                            this.A02 = z;
                            this.A03 = true;
                        }
                    }
                    readWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    th = th;
                    lock = readWriteLock.writeLock();
                    lock.unlock();
                    throw th;
                }
            }
            if (this.A02) {
                int markerId = interfaceC09780Mr.getMarkerId();
                String strA00 = AbstractC105524xO.A00(interfaceC09780Mr.getMarkerId());
                String strA002 = AbstractC065906w.A00(interfaceC09780Mr.AXC());
                long timestamp = interfaceC09780Mr.getTimestamp();
                int iAkm = interfaceC09780Mr.Akm();
                HashMap mapA0w = AnonymousClass001.A0w();
                C18960nH.A0O("MobileLabQPLSocketPublishListener", "QuickEvent %s(%d)'s enabled metadata categories: %d", AbstractC105524xO.A00(interfaceC09780Mr.getMarkerId()), Integer.valueOf(interfaceC09780Mr.getMarkerId()), Long.valueOf(interfaceC09780Mr.Alz()));
                C18960nH.A0O("MobileLabQPLSocketPublishListener", "Is perf_event_info enabled: %b", Boolean.valueOf(interfaceC09780Mr.BZG(4294967296L)));
                if (interfaceC09780Mr.BRB()) {
                    C0EF c0efB04 = interfaceC09780Mr.B04();
                    String str = null;
                    C0EF.A00(c0efB04);
                    ArrayList arrayList = c0efB04.A01;
                    int size = arrayList.size();
                    int i3 = 0;
                    for (int i4 = 0; i4 < size; i4++) {
                        String str2 = (String) arrayList.get(i4);
                        if (str2 != null) {
                            str = str2;
                        } else {
                            ArrayList arrayList2 = c0efB04.A00;
                            int i5 = i3 + 1;
                            String strA0k = (String) arrayList2.get(i3);
                            i3 = i5 + 1;
                            Object obj = arrayList2.get(i5);
                            if (obj instanceof String) {
                                if (str != null) {
                                    strA0k = AbstractC10760Rg.A0k(str, ".", strA0k);
                                }
                                mapA0w.put(strA0k, obj);
                            } else {
                                if (obj instanceof Integer) {
                                    int iA01 = AnonymousClass001.A01(obj);
                                    if (str != null) {
                                        strA0k = AbstractC10760Rg.A0k(str, ".", strA0k);
                                    }
                                    objValueOf = Integer.valueOf(iA01);
                                } else if (obj instanceof Long) {
                                    long jA07 = AnonymousClass001.A07(obj);
                                    if (str != null) {
                                        strA0k = AbstractC10760Rg.A0k(str, ".", strA0k);
                                    }
                                    objValueOf = Long.valueOf(jA07);
                                }
                                mapA0w.put(strA0k, objValueOf);
                            }
                        }
                    }
                    InterfaceC14350dS interfaceC14350dSB5C = interfaceC09780Mr.B5C();
                    if (interfaceC14350dSB5C != null) {
                        AbstractC14360dT abstractC14360dT = (AbstractC14360dT) interfaceC14350dSB5C;
                        if (abstractC14360dT.A0H) {
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            mapA0w2.put("ps_cpu_ms", Long.valueOf(abstractC14360dT.A07));
                            mapA0w2.put("ps_flt", Long.valueOf(abstractC14360dT.A08));
                            if (abstractC14360dT.A0H && abstractC14360dT.A02 != -1) {
                                mapA0w2.put("th_cpu_ms", Long.valueOf(abstractC14360dT.A0A));
                                mapA0w2.put("th_flt", Long.valueOf(abstractC14360dT.A0B));
                            }
                            mapA0w2.put("allocstall", Long.valueOf(abstractC14360dT.A03));
                            mapA0w2.put("pages_in", Long.valueOf(abstractC14360dT.A04));
                            mapA0w2.put("pages_out", Long.valueOf(abstractC14360dT.A05));
                            if (abstractC14360dT.A0E != null) {
                                C06o c06o = AbstractC065306n.A00;
                                c06o.A00.block();
                                j = c06o.A03.get();
                            } else {
                                j = -1;
                            }
                            mapA0w2.put("avail_disk_spc_kb", Long.valueOf(j));
                            C14370dU c14370dU = (C14370dU) interfaceC14350dSB5C;
                            ClassLoadingStats.SnapshotStats snapshotStats = c14370dU.A0A;
                            if (snapshotStats != null) {
                                mapA0w2.put("class_load_attempts", C18N.A0l(snapshotStats.A00));
                                ClassLoadingStats.SnapshotStats snapshotStats2 = c14370dU.A0A;
                                if (snapshotStats2 != null) {
                                    mapA0w2.put("class_loads_failed", C18N.A0l(snapshotStats2.A01));
                                    ClassLoadingStats.SnapshotStats snapshotStats3 = c14370dU.A0A;
                                    if (snapshotStats3 != null) {
                                        mapA0w2.put("dex_queries", C18N.A0l(snapshotStats3.A02));
                                        ClassLoadingStats.SnapshotStats snapshotStats4 = c14370dU.A0A;
                                        if (snapshotStats4 != null) {
                                            mapA0w2.put("locator_assists", C18N.A0l(snapshotStats4.A04));
                                            ClassLoadingStats.SnapshotStats snapshotStats5 = c14370dU.A0A;
                                            if (snapshotStats5 != null) {
                                                mapA0w2.put("wrong_dfa_guesses", C18N.A0l(snapshotStats5.A03));
                                                mapEmptyMap = mapA0w2;
                                            }
                                        }
                                    }
                                }
                            }
                            C24750yX.A08();
                            throw C0RU.createAndThrow();
                        }
                        mapEmptyMap = Collections.emptyMap();
                        mapA0w.putAll(mapEmptyMap);
                    }
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(interfaceC09780Mr.AnV());
                ArrayList arrayListA0v2 = AnonymousClass001.A0v(interfaceC09780Mr.BHq());
                String str3 = this.A07;
                C70083Jc c70083Jc = new C70083Jc(strA00, strA002, str3, arrayListA0v, arrayListA0v2, mapA0w, markerId, iAkm, timestamp);
                if (interfaceC09780Mr.B6V() != null) {
                    String strA003 = AbstractC105524xO.A00(interfaceC09780Mr.getMarkerId());
                    C06R c06rB6V = interfaceC09780Mr.B6V();
                    for (int i6 = 0; i6 < c06rB6V.A01; i6++) {
                        long millis = TimeUnit.NANOSECONDS.toMillis(c06rB6V.A03[i6]);
                        String str4 = c06rB6V.A06[i6];
                        C06S c06s = c06rB6V.A04[i6];
                        c70083Jc.A09.put(str4, Long.valueOf(millis));
                        int markerId2 = interfaceC09780Mr.getMarkerId();
                        String strA0k2 = AbstractC10760Rg.A0k(strA003, ":", str4);
                        long timestamp2 = interfaceC09780Mr.getTimestamp() + millis;
                        int i7 = (int) millis;
                        Map mapEmptyMap2 = Collections.emptyMap();
                        List listAsList = Arrays.asList("markerPointData", c06s == null ? null : c06s.toString());
                        List listEmptyList = Collections.emptyList();
                        C70083Jc c70083Jc2 = new C70083Jc();
                        c70083Jc2.A01 = markerId2;
                        c70083Jc2.A04 = strA0k2;
                        c70083Jc2.A03 = "";
                        c70083Jc2.A02 = timestamp2;
                        c70083Jc2.A00 = i7;
                        c70083Jc2.A08 = mapEmptyMap2;
                        c70083Jc2.A06 = listAsList;
                        c70083Jc2.A07 = listEmptyList;
                        c70083Jc2.A09 = Collections.synchronizedMap(AnonymousClass001.A0w());
                        c70083Jc2.A05 = str3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        List list = this.A08;
                        synchronized (list) {
                            list.add(c70083Jc2);
                        }
                    }
                }
                List list2 = this.A08;
                synchronized (list2) {
                    list2.add(c70083Jc);
                    readWriteLock.readLock().lock();
                    try {
                        Set set = this.A01;
                        runnable = (set == null || !(set.contains("*") || this.A01.contains(c70083Jc.A04))) ? null : new Runnable() { // from class: X.3YV
                            public static final String __redex_internal_original_name = "MobileLabQPLSocketPublishListener$SendToSocketRunnable";
                            public final List A00;

                            {
                                List list3 = this.A01.A08;
                                synchronized (list3) {
                                    this.A00 = AnonymousClass001.A0v(list3);
                                    list3.clear();
                                }
                            }

                            @Override // java.lang.Runnable
                            public void run() throws IOException {
                                String str5;
                                List list3 = this.A00;
                                if (list3.isEmpty()) {
                                    return;
                                }
                                try {
                                    JSONArray jSONArray = new JSONArray();
                                    Iterator it = list3.iterator();
                                    while (it.hasNext()) {
                                        jSONArray.put(((C70083Jc) it.next()).A00());
                                    }
                                    C30971Qq c30971Qq = this.A01;
                                    Socket socket = new Socket("localhost", c30971Qq.A00);
                                    try {
                                        new PrintWriter(socket.getOutputStream(), true).println(jSONArray.toString());
                                        C18960nH.A0C(C3YV.class, "Sent %d events.", Integer.valueOf(list3.size()));
                                        if (c30971Qq.A04) {
                                            String line = new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine();
                                            String strTrim = line == null ? "" : line.trim();
                                            if ("OK".equals(strTrim)) {
                                                C18960nH.A03(C3YV.class, "Recieved confirmation.");
                                            } else {
                                                C18960nH.A0B(C3YV.class, "Recieving QPL event were not confirmed. Response: `%s`", strTrim);
                                            }
                                        }
                                    } finally {
                                        socket.close();
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    str5 = "Unable to write record to socket.";
                                    C18960nH.A08(C3YV.class, str5, e, new Object[0]);
                                } catch (JSONException e2) {
                                    e = e2;
                                    str5 = "Unable to construct JSON record.";
                                    C18960nH.A08(C3YV.class, str5, e, new Object[0]);
                                }
                            }
                        };
                    } finally {
                        readWriteLock.readLock().unlock();
                    }
                }
                if (runnable != null) {
                    C18N.A14(this.A05).execute(runnable);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            lock = readWriteLock.readLock();
        }
    }
}
