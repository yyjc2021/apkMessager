package p000X;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/* renamed from: X.00S */
/* loaded from: classes.dex */
public final class C00S extends AbstractC09650Lw implements C00Q {
    public final ThreadLocal A01 = new ThreadLocal() { // from class: X.00U
        public C00U() {
        }

        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new Random();
        }
    };
    public final Map A00 = new TreeMap();

    @Override // p000X.C0KV
    public int A01(C0Mj c0Mj, long j) {
        Iterator it = ((C06L) A07(c0Mj)).A00.iterator();
        while (it.hasNext()) {
            C06M c06m = (C06M) it.next();
            if (A05(null, null, j, c06m.A02)) {
                if (((Random) this.A01.get()).nextInt(c06m.A00) == 0) {
                    return c06m.A01;
                }
                return -101;
            }
        }
        return -100;
    }

    @Override // p000X.C0KV
    public boolean A04() {
        return true;
    }

    @Override // p000X.C0KV
    public boolean A05(Object obj, Object obj2, long j, long j2) {
        if (((int) (j >> 32)) != ((int) (j2 >> 32))) {
            return false;
        }
        int i = (int) j;
        int i2 = (int) j2;
        return i == 0 || i2 == 0 || i == i2;
    }

    @Override // p000X.AbstractC09650Lw
    public /* bridge */ /* synthetic */ Object A06(C0Mj c0Mj) {
        int[] traceConfigIdxs = c0Mj.getTraceConfigIdxs("startup", "start");
        C06L c06l = new C06L();
        ArrayList arrayList = new ArrayList(traceConfigIdxs.length);
        for (int i : traceConfigIdxs) {
            C06M c06m = new C06M();
            if (!c0Mj.optTraceConfigParamBool(i, "trace_config.is_cold_start", false) && c0Mj.optTraceConfigParamBool(i, "trace_config.is_black_box", false)) {
                c06m.A01 = i;
                String strOptTraceConfigParamString = c0Mj.optTraceConfigParamString(i, "trace_config.blackbox_type", "");
                if (strOptTraceConfigParamString == null) {
                    strOptTraceConfigParamString = "";
                }
                c06m.A02 = c0Mj.optTraceConfigTriggerParamInt(i, "qpl", "stop", "trigger.qpl.marker", 0) | (strOptTraceConfigParamString.hashCode() << 32);
                c06m.A03 = strOptTraceConfigParamString;
                c06m.A00 = c0Mj.getTraceConfigParamInt(i, "trace_config.coinflip_sample_rate");
                arrayList.add(c06m);
            }
        }
        c06l.A00 = arrayList;
        Map map = this.A00;
        map.clear();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C06M c06m2 = (C06M) it.next();
            int i2 = (int) (c06m2.A02 >> 32);
            String str = c06m2.A03;
            Integer numValueOf = Integer.valueOf(i2);
            if (!map.containsKey(numValueOf)) {
                map.put(numValueOf, str);
            } else if (!str.equals(map.get(numValueOf))) {
                Log.w("Profilo", AbstractC10760Rg.A0x("Blackbox type collision: ", str, " and ", AnonymousClass001.A0c(numValueOf, map)));
            }
        }
        return c06l;
    }

    @Override // p000X.C00Q
    public String AA7(long j) {
        StringBuilder sb;
        String str;
        int i = (int) (j >> 32);
        if (i == 0) {
            sb = new StringBuilder();
            str = "";
        } else {
            sb = new StringBuilder();
            String str2 = (String) this.A00.get(Integer.valueOf(i));
            if (str2 == null) {
                str2 = "?";
            }
            sb.append(str2);
            str = ":";
        }
        sb.append(str);
        sb.append((int) j);
        return sb.toString();
    }

    @Override // p000X.C00Q
    public int BBd(C0Mj c0Mj, long j) {
        Iterator it = ((C06L) A07(c0Mj)).A00.iterator();
        while (it.hasNext()) {
            C06M c06m = (C06M) it.next();
            if (j == c06m.A02) {
                return c06m.A00;
            }
        }
        return 0;
    }
}
