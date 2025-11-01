package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.tigon.TigonErrorException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.TimeoutException;

/* loaded from: classes7.dex */
public abstract class ELR {
    public C104164u0 A00;
    public C28051Cd A01;
    public Class A02 = null;
    public Map A03 = null;
    public final C35291fi A04;
    public final InterfaceC17960lN A05;
    public final FbSharedPreferences A06;
    public final C47P A07;

    public ELR() {
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        this.A05 = interfaceC17960lNA09;
        this.A06 = fbSharedPreferencesA0W;
        this.A04 = c35291fi;
        this.A07 = new C47P();
    }

    private synchronized void A00() {
        if (A01(this)) {
            try {
                int i = this.A00.A00;
                Map map = this.A03;
                if (map == null || map.size() > i) {
                    int i2 = this.A00.A01;
                    InterfaceC17960lN interfaceC17960lN = this.A05;
                    long jNow = (interfaceC17960lN == null ? Long.MAX_VALUE : interfaceC17960lN.now()) - (i2 * 3600000);
                    PriorityQueue priorityQueue = new PriorityQueue(i, new C36121HFl());
                    Iterator itA12 = AnonymousClass001.A12(this.A03);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        if (((C34102G5i) entryA13.getValue()).A07 >= jNow) {
                            priorityQueue.offer(entryA13);
                            if (priorityQueue.size() > i) {
                                priorityQueue.poll();
                            }
                        }
                    }
                    this.A03.clear();
                    Iterator it = priorityQueue.iterator();
                    while (it.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(it);
                        this.A03.put(entryA132.getKey(), entryA132.getValue());
                    }
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                Iterator itA122 = AnonymousClass001.A12(this.A03);
                while (itA122.hasNext()) {
                    Map.Entry entryA133 = AnonymousClass001.A13(itA122);
                    try {
                        mapA0w.put(AnonymousClass001.A0j(entryA133), this.A07.A0T(entryA133.getValue()));
                    } catch (Throwable th) {
                        C2R7 c2r7A0H = ECF.A0H("default_waterfall_logger");
                        c2r7A0H.A0E("exception", th.toString());
                        c2r7A0H.A0E("serialized_key", AnonymousClass001.A0j(entryA133));
                        C35291fi c35291fi = this.A04;
                        if (c35291fi != null) {
                            EQ2.A00(c35291fi).A03(c2r7A0H);
                        }
                    }
                }
                String strA0T = this.A07.A0T(mapA0w);
                C48c c48cEdit = this.A06.edit();
                c48cEdit.CkF(this.A01, strA0T);
                c48cEdit.commit();
            } catch (Throwable th2) {
                C2R7 c2r7A0H2 = ECF.A0H(this.A00.A02);
                c2r7A0H2.A0A(th2, "exception");
                C35291fi c35291fi2 = this.A04;
                if (c35291fi2 != null) {
                    EQ2.A00(c35291fi2).A03(c2r7A0H2);
                }
                C48c c48cEdit2 = this.A06.edit();
                c48cEdit2.Co4(this.A01);
                c48cEdit2.commit();
            }
        }
    }

    public static boolean A01(ELR elr) {
        FbSharedPreferences fbSharedPreferences;
        HashMap mapA0w;
        if (!elr.A00.A03 || (fbSharedPreferences = elr.A06) == null) {
            return false;
        }
        if (elr.A03 == null) {
            synchronized (elr) {
                String strBGI = fbSharedPreferences.BGI(elr.A01, null);
                if (strBGI == null || strBGI.equals("{}")) {
                    mapA0w = AnonymousClass001.A0w();
                } else {
                    try {
                        C47P c47p = elr.A07;
                        Map map = (Map) c47p.A0N(new FGU(elr), strBGI);
                        mapA0w = AnonymousClass001.A0w();
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            mapA0w.put(AnonymousClass001.A0j(entryA13), (C34102G5i) c47p.A0S(AnonymousClass001.A0i(entryA13), elr.A02));
                        }
                    } catch (IOException | ClassCastException e) {
                        C2R7 c2r7A0H = ECF.A0H(elr.A00.A02);
                        c2r7A0H.A0A(e, "exception");
                        C35291fi c35291fi = elr.A04;
                        if (c35291fi != null) {
                            EQ2.A00(c35291fi).A03(c2r7A0H);
                        }
                        C48c c48cEdit = fbSharedPreferences.edit();
                        c48cEdit.Co4(elr.A01);
                        c48cEdit.commit();
                        mapA0w = AnonymousClass001.A0w();
                    }
                }
            }
            elr.A03 = mapA0w;
        }
        return true;
    }

    public C34102G5i A02(String str) {
        if (!A01(this)) {
            return null;
        }
        C34102G5i c34102G5i = (C34102G5i) this.A03.remove(str);
        A00();
        return c34102G5i;
    }

    public C34102G5i A03(String str, String str2, int i, long j, boolean z) {
        C34102G5i c34102G5i;
        if (!A01(this) || (c34102G5i = (C34102G5i) this.A03.get(str)) == null) {
            return null;
        }
        c34102G5i.A06 = j;
        c34102G5i.A00 = i;
        c34102G5i.A08 = str2;
        if (z) {
            c34102G5i.A03++;
        } else {
            c34102G5i.A01++;
        }
        if (A06()) {
            c34102G5i.A04++;
        } else {
            c34102G5i.A05++;
        }
        A00();
        return c34102G5i;
    }

    public void A04(C2R7 c2r7, C34102G5i c34102G5i) {
        if (this.A00.A03) {
            if (c34102G5i != null) {
                c2r7.A0E("otd", c34102G5i.A0A);
                c2r7.A0D("start_ts", c34102G5i.A07);
                c2r7.A0C("is_failed", 0);
                c2r7.A0C("last_error_code", c34102G5i.A00);
                c2r7.A0E("last_error_message", c34102G5i.A08);
                c2r7.A0D("last_attempt_id", c34102G5i.A06);
                c2r7.A0C("network_error_count", c34102G5i.A04);
                c2r7.A0C("non_network_error_count", c34102G5i.A05);
                c2r7.A0C("mqtt_attempts", c34102G5i.A03);
                c2r7.A0C("graph_attempts", c34102G5i.A01);
            }
            C2R7.A01(c2r7);
            C35291fi c35291fi = this.A04;
            if (c35291fi != null) {
                EQ2.A00(c35291fi).A03(c2r7);
            }
        }
    }

    public void A05(C34102G5i c34102G5i, String str) {
        if (!A01(this) || this.A03.containsKey(str)) {
            return;
        }
        c34102G5i.A0A = str;
        InterfaceC17960lN interfaceC17960lN = this.A05;
        if (interfaceC17960lN != null) {
            c34102G5i.A07 = interfaceC17960lN.now();
        }
        this.A03.put(str, c34102G5i);
        A00();
    }

    public boolean A06() {
        if (this instanceof EUD) {
            String str = GPb.A02;
            if (str != null && str.equals(new TimeoutException().toString())) {
                return true;
            }
        } else {
            if (GQB.A04.contains(Integer.valueOf(GQB.A02))) {
                return true;
            }
            Throwable th = GQB.A03;
            if (th != null) {
                while (true) {
                    Throwable cause = th.getCause();
                    if (cause == null || th == cause) {
                        break;
                    }
                    if (cause instanceof TigonErrorException) {
                        return true;
                    }
                    th = cause;
                }
            }
        }
        return false;
    }
}
