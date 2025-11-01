package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.2u2 */
/* loaded from: classes2.dex */
public abstract class AbstractC63452u2 {
    public final ConcurrentMap A00 = new ConcurrentHashMap();
    public final C2EJ A01;

    public AbstractC63452u2(C2EJ c2ej) {
        this.A01 = c2ej;
    }

    private synchronized void A01() {
        C2EJ c2ej = this.A01;
        if (c2ej != null) {
            String strA03 = A03();
            InterfaceC17960lN interfaceC17960lN = c2ej.A00;
            long jNow = interfaceC17960lN.now();
            FbSharedPreferences fbSharedPreferences = c2ej.A02;
            C0M4 c0m4 = c2ej.A01;
            c0m4.get();
            String str = c2ej.A03;
            C28051Cd c28051CdA00 = C70553Ls.A00(str, strA03);
            String strA00 = AbstractC50862Ofx.A00(17);
            if (jNow - C18O.A06(fbSharedPreferences, C18N.A0S(c28051CdA00, strA00)) > ((Long) c2ej.A04.get()).longValue()) {
                c0m4.get();
                if (!fbSharedPreferences.BRj(C18N.A0S(C70553Ls.A00(str, strA03), "data"))) {
                    String string = A02().toString();
                    C48c c48cEdit = fbSharedPreferences.edit();
                    c0m4.get();
                    C18O.A11(C70553Ls.A00(str, strA03), c48cEdit, "data", string);
                    c0m4.get();
                    c48cEdit.CkB(C18N.A0S(C70553Ls.A00(str, strA03), strA00), interfaceC17960lN.now());
                    c48cEdit.commit();
                    A04();
                }
            }
        }
    }

    public C2L6 A02() {
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        Iterator itA12 = AnonymousClass001.A12(this.A00);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            if (((Number) entry.getValue()).longValue() != 0) {
                c2l6.A0o((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
        }
        return c2l6;
    }

    public String A03() {
        return this instanceof C60212oG ? "web_request_counters" : this instanceof C2EI ? "image_cache_stats_counter" : this instanceof C66152z5 ? "generic_analytic_counters" : this instanceof C66162z6 ? "cache_counters" : "memory_analytic_counters";
    }

    public synchronized void A04() {
        this.A00.clear();
    }

    public synchronized void A05(C2R7 c2r7) {
        C2L6 c2l6A02 = A02();
        if (c2l6A02._children.size() > 0) {
            c2r7.A09(c2l6A02, A03());
        }
        A04();
    }

    public void A06(String str, long j) {
        while (true) {
            ConcurrentMap concurrentMap = this.A00;
            Number number = (Number) concurrentMap.get(str);
            if (number == null) {
                if (concurrentMap.putIfAbsent(str, Long.valueOf(j)) == null) {
                    break;
                }
            } else if (concurrentMap.replace(str, number, Long.valueOf(number.longValue() + j))) {
                break;
            }
        }
        A01();
    }

    public void A07(String str, long j) {
        while (true) {
            ConcurrentMap concurrentMap = this.A00;
            Object obj = concurrentMap.get(str);
            Long lValueOf = Long.valueOf(j);
            if (obj == null) {
                if (concurrentMap.putIfAbsent(str, lValueOf) == null) {
                    break;
                }
            } else if (concurrentMap.replace(str, obj, lValueOf)) {
                break;
            }
        }
        A01();
    }
}
