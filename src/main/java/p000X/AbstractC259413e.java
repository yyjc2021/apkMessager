package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.13e */
/* loaded from: classes.dex */
public abstract class AbstractC259413e {
    public BroadcastReceiver A00;
    public Map A01;
    public final Context A04;
    public final C072109v A05;
    public final C07900Ct A07;
    public final Integer A08;
    public final String A09;
    public boolean A02 = false;
    public Map A03 = AnonymousClass001.A0w();
    public final Object A06 = AnonymousClass001.A0S();

    public abstract void A05(Intent intent, C11L c11l, String str, String str2);

    public abstract void A06(C11E c11e, String str, String str2);

    public abstract void A07(String str, String str2);

    public abstract boolean A08(C259613g c259613g);

    public abstract boolean A09(String str, String str2);

    /* JADX WARN: Removed duplicated region for block: B:106:0x0102 A[Catch: all -> 0x015b, TryCatch #0 {, blocks: (B:71:0x0003, B:73:0x0015, B:75:0x001d, B:77:0x0025, B:78:0x002b, B:82:0x0030, B:85:0x0040, B:87:0x004c, B:89:0x0054, B:90:0x005a, B:92:0x0090, B:93:0x0094, B:95:0x00ac, B:96:0x00bc, B:98:0x00c2, B:100:0x00d2, B:102:0x00dc, B:104:0x00e6, B:105:0x00ef, B:109:0x011b, B:110:0x011e, B:111:0x012b, B:113:0x0131, B:116:0x0156, B:117:0x0159, B:114:0x013f, B:106:0x0102), top: B:122:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C259713h A02(String str) {
        C259813i c259813i;
        synchronized (this.A06) {
            C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
            Context context = this.A04;
            C07870Cq c07870CqA02 = c07890Cs.A02();
            if (TextUtils.isEmpty(str) || !this.A01.containsKey(str)) {
                str = "default";
            }
            Map map = this.A03;
            if (map.containsKey(str)) {
                return (C259713h) map.get(str);
            }
            ExecutorC253910z executorC253910z = C259713h.A09;
            String strA0b = AbstractC10760Rg.A0b(this.A09, this.A08.intValue() != 0 ? "FBNS" : "FBNS_LITE", '_');
            boolean z = this.A02;
            if (!TextUtils.isEmpty(str)) {
                Map map2 = this.A01;
                if (map2.containsKey(str)) {
                    c259813i = (C259813i) map2.get(str);
                } else {
                    TextUtils.isEmpty("default");
                    c259813i = new C259813i();
                    c259813i.A01 = "default";
                    c259813i.A00 = 100;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            }
            C07900Ct c07900Ct = this.A07;
            C259713h c259713h = new C259713h();
            c259713h.A03 = new LinkedHashSet();
            c259713h.A04 = new AtomicLong(C259713h.A07);
            c259713h.A05 = new AtomicLong(C259713h.A08);
            String strA0x = AbstractC10760Rg.A0x("rti.mqtt.", AbstractC07930Cw.A01(C0RG.A0C), "_", strA0b);
            String str2 = c259813i.A01;
            if (!"default".equals(str2)) {
                strA0x = AbstractC10760Rg.A0k(strA0x, "_", str2);
            }
            C11T c11tA00 = c07870CqA02.A00(context, strA0x);
            c259713h.A01 = c11tA00;
            c259713h.A02 = c07900Ct;
            c259713h.A06 = z;
            c259713h.A00 = c259813i.A00;
            boolean z2 = false;
            if (c11tA00.getBoolean("key_storage_size_limited_flag", false)) {
                Map all = c11tA00.getAll();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C11S c11sAQE = c11tA00.AQE();
                Iterator itA12 = AnonymousClass001.A12(all);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (!AnonymousClass001.A0j(entryA13).equals("key_next_min_retry_ts") && !AnonymousClass001.A0j(entryA13).equals("key_storage_size_limited_flag")) {
                        C259613g c259613gA01 = C259613g.A01(entryA13.getValue());
                        if (c259613gA01 == null) {
                            c11sAQE.Co5(AnonymousClass001.A0j(entryA13));
                            z2 = true;
                        } else {
                            arrayListA0t.add(new AbstractMap.SimpleEntry(entryA13.getKey(), Long.valueOf(c259613gA01.A01)));
                        }
                    }
                }
                if (z2) {
                    C259713h.A01(c11sAQE, c259713h);
                }
                Collections.sort(arrayListA0t, new C270617p(3));
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    c259713h.A03.add(AnonymousClass001.A13(it).getKey());
                }
            } else {
                C11S c11sAQE2 = c11tA00.AQE();
                c11sAQE2.AFF();
                C259713h.A01(c11sAQE2, c259713h);
                C11S c11sAQE3 = c11tA00.AQE();
                c11sAQE3.Cjz("key_storage_size_limited_flag", true);
                C259713h.A01(c11sAQE3, c259713h);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(str, c259713h);
            return c259713h;
        }
    }

    public void A03(Handler handler) {
        if (this.A00 == null) {
            C17N c17n = new C17N(this, 10);
            this.A00 = c17n;
            C071709r.A02.A08(c17n, this.A04, new IntentFilter("com.facebook.rti.intent.ACTION_NOTIFICATION_ACK"), handler, AnonymousClass001.A0K());
        }
    }

    public void A04(TimeUnit timeUnit, int i) {
        synchronized (this.A06) {
            Iterator it = this.A03.values().iterator();
            while (it.hasNext()) {
                ((C259713h) it.next()).A05.set(timeUnit.toMillis(i));
            }
        }
    }

    public AbstractC259413e(Context context, C072109v c072109v, C07900Ct c07900Ct, Integer num, String str, Map map) {
        this.A04 = context;
        this.A05 = c072109v;
        this.A07 = c07900Ct;
        this.A09 = str;
        this.A08 = num;
        this.A01 = map;
    }

    public int A01() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        synchronized (this.A06) {
            for (C259713h c259713h : this.A03.values()) {
                synchronized (c259713h) {
                    arrayListA0t.clear();
                    arrayListA0t2.clear();
                    C11T c11t = c259713h.A01;
                    Map all = c11t.getAll();
                    C11S c11sAQE = c11t.AQE();
                    if (System.currentTimeMillis() >= c11t.getLong("key_next_min_retry_ts", 0L)) {
                        Iterator itA12 = AnonymousClass001.A12(all);
                        boolean z = false;
                        Long lValueOf = null;
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            if (!AnonymousClass001.A0j(entryA13).equals("key_next_min_retry_ts") && !AnonymousClass001.A0j(entryA13).equals("key_storage_size_limited_flag")) {
                                C259613g c259613gA01 = C259613g.A01(entryA13.getValue());
                                if (c259613gA01 != null) {
                                    if (c259613gA01.A01 + c259713h.A04.get() < System.currentTimeMillis() || c259613gA01.A01 > System.currentTimeMillis()) {
                                        String strA0j = AnonymousClass001.A0j(entryA13);
                                        String str = c259613gA01.A09;
                                        c259613gA01.A02.getPackage();
                                        if (strA0j.equals(str)) {
                                            arrayListA0t2.add(c259613gA01);
                                        }
                                    } else {
                                        long j = c259613gA01.A00;
                                        AtomicLong atomicLong = c259713h.A05;
                                        long j2 = j + atomicLong.get();
                                        if (j2 <= System.currentTimeMillis()) {
                                            C11L c11l = c259613gA01.A07;
                                            if (!c11l.A04() || !AnonymousClass001.A1U(c11l.A03())) {
                                                String str2 = c259613gA01.A09;
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                c259613gA01.A00 = jCurrentTimeMillis;
                                                j2 = jCurrentTimeMillis + atomicLong.get();
                                                arrayListA0t.add(c259613gA01);
                                                c259613gA01.A02.getPackage();
                                                String strA02 = c259613gA01.A02();
                                                if (!TextUtils.isEmpty(strA02)) {
                                                    c11sAQE.CkG(str2, strA02);
                                                    z = true;
                                                }
                                            }
                                        }
                                        lValueOf = lValueOf == null ? Long.valueOf(j2) : Long.valueOf(Math.min(lValueOf.longValue(), j2));
                                    }
                                }
                                c259713h.A03.remove(entryA13.getKey());
                                c11sAQE.Co5(AnonymousClass001.A0j(entryA13));
                                z = true;
                            }
                        }
                        if (lValueOf != null) {
                            c11sAQE.CkC("key_next_min_retry_ts", lValueOf.longValue());
                        } else if (z) {
                        }
                        C259713h.A01(c11sAQE, c259713h);
                    }
                }
            }
        }
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            C259613g c259613g = (C259613g) it.next();
            if (c259613g != null) {
                String str3 = c259613g.A09;
                Intent intent = c259613g.A02;
                if (intent != null) {
                    A06(new C11E(C0Cy.DATA_EXPIRED, C072009u.A00), str3, intent.getPackage());
                }
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        int i = 0;
        while (it2.hasNext()) {
            C259613g c259613g2 = (C259613g) it2.next();
            A05(c259613g2.A02, c259613g2.A04, c259613g2.A09, c259613g2.A0A);
            if (A08(c259613g2)) {
                i++;
            }
        }
        return i;
    }
}
