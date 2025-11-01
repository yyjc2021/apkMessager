package p000X;

import com.facebook.profilo.ipc.TraceConfigExtras;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.0OP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0OP {
    public static C0OP A02;
    public volatile C24790yb A00;
    public volatile List A01;

    public synchronized void A01() {
        this.A00 = null;
        List list = this.A01;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C0JU) it.next()).Bwz(null);
            }
        }
    }

    public static synchronized C0OP A00() {
        C0OP c0op;
        c0op = A02;
        if (c0op == null) {
            c0op = new C0OP();
            A02 = c0op;
        }
        return c0op;
    }

    public synchronized void A02(TraceConfigExtras traceConfigExtras, List list) {
        List list2 = list;
        synchronized (this) {
            C24790yb c24790yb = new C24790yb();
            if (list == null) {
                list2 = C24790yb.A02;
            }
            c24790yb.A01 = list2;
            TreeMap treeMap = new TreeMap();
            AnonymousClass001.A1E("trace_config.logger_priority", treeMap, 0);
            TreeMap treeMap2 = new TreeMap();
            treeMap2.put("trace_config.buffer_sizes", new int[]{HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS});
            TraceConfigExtras traceConfigExtras2 = new TraceConfigExtras(treeMap, null, treeMap2, null, null);
            if (traceConfigExtras != null) {
                if (traceConfigExtras2.A01 != null || traceConfigExtras.A01 != null) {
                    throw AnonymousClass001.A0P("One or both extras are configuration backed");
                }
                TreeMap treeMap3 = traceConfigExtras2.A04;
                TreeMap treeMap4 = (treeMap3 == null && traceConfigExtras.A04 == null) ? null : new TreeMap();
                TreeMap treeMap5 = traceConfigExtras2.A02;
                TreeMap treeMap6 = (treeMap5 == null && traceConfigExtras.A02 == null) ? null : new TreeMap();
                TreeMap treeMap7 = traceConfigExtras2.A03;
                TreeMap treeMap8 = (treeMap7 == null && traceConfigExtras.A03 == null) ? null : new TreeMap();
                TreeMap treeMap9 = traceConfigExtras2.A05;
                TreeMap treeMap10 = (treeMap9 == null && traceConfigExtras.A05 == null) ? null : new TreeMap();
                TreeMap treeMap11 = traceConfigExtras2.A06;
                TreeMap treeMap12 = (treeMap11 == null && traceConfigExtras.A05 == null) ? null : new TreeMap();
                if (treeMap3 != null) {
                    treeMap4.putAll(treeMap3);
                }
                TreeMap treeMap13 = traceConfigExtras.A04;
                if (treeMap13 != null) {
                    treeMap4.putAll(treeMap13);
                }
                if (treeMap5 != null) {
                    treeMap6.putAll(treeMap5);
                }
                TreeMap treeMap14 = traceConfigExtras.A02;
                if (treeMap14 != null) {
                    treeMap6.putAll(treeMap14);
                }
                if (treeMap7 != null) {
                    treeMap8.putAll(treeMap7);
                }
                TreeMap treeMap15 = traceConfigExtras.A03;
                if (treeMap15 != null) {
                    treeMap8.putAll(treeMap15);
                }
                if (treeMap9 != null) {
                    treeMap10.putAll(treeMap9);
                }
                TreeMap treeMap16 = traceConfigExtras.A05;
                if (treeMap16 != null) {
                    treeMap10.putAll(treeMap16);
                }
                if (treeMap11 != null) {
                    treeMap12.putAll(treeMap11);
                }
                TreeMap treeMap17 = traceConfigExtras.A06;
                if (treeMap17 != null) {
                    treeMap12.putAll(treeMap17);
                }
                traceConfigExtras2 = new TraceConfigExtras(treeMap4, treeMap6, treeMap8, treeMap10, treeMap12);
            }
            c24790yb.A00 = traceConfigExtras2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = c24790yb;
            C24790yb c24790yb2 = this.A00;
            List list3 = this.A01;
            if (list3 != null) {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    ((C0JU) it.next()).Bwz(c24790yb2);
                }
            }
        }
    }
}
