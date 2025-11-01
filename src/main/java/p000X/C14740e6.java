package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0e6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14740e6 extends AbstractC14600ds {
    public Map mDirectoryMetricsMap = AnonymousClass001.A0w();

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C14740e6 c14740e6 = (C14740e6) abstractC14600ds;
        C14740e6 c14740e62 = (C14740e6) abstractC14600ds2;
        if (c14740e62 == null) {
            c14740e62 = new C14740e6();
        }
        if (c14740e6 == null) {
            c14740e62.mDirectoryMetricsMap = A00(this.mDirectoryMetricsMap);
        } else {
            c14740e62.mDirectoryMetricsMap.clear();
            Iterator itA12 = AnonymousClass001.A12(this.mDirectoryMetricsMap);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                C14730e5 c14730e5 = (C14730e5) entryA13.getValue();
                C24750yX.A0G(c14730e5, 1);
                C14730e5 c14730e52 = new C14730e5();
                c14730e52.A00 = c14730e5.A00;
                c14730e52.A01 = c14730e5.A01;
                if (c14740e6.mDirectoryMetricsMap.containsKey(key)) {
                    long j = c14730e52.A00;
                    C14730e5 c14730e53 = (C14730e5) c14740e6.mDirectoryMetricsMap.get(key);
                    c14730e52.A00 = j - (c14730e53 != null ? c14730e53.A00 : 0L);
                    long j2 = c14730e52.A01;
                    C14730e5 c14730e54 = (C14730e5) c14740e6.mDirectoryMetricsMap.get(key);
                    c14730e52.A01 = j2 - (c14730e54 != null ? c14730e54.A01 : 0L);
                }
                if (c14730e52.A00 != 0 || c14730e52.A01 != 0) {
                    c14740e62.mDirectoryMetricsMap.put(key, c14730e52);
                }
            }
        }
        return c14740e62;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C14740e6 c14740e6 = (C14740e6) abstractC14600ds;
        C14740e6 c14740e62 = (C14740e6) abstractC14600ds2;
        if (c14740e62 == null) {
            c14740e62 = new C14740e6();
        }
        c14740e62.mDirectoryMetricsMap = A00(this.mDirectoryMetricsMap);
        if (c14740e6 != null) {
            Iterator itA12 = AnonymousClass001.A12(c14740e6.mDirectoryMetricsMap);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                C14730e5 c14730e5 = (C14730e5) entryA13.getValue();
                C24750yX.A0G(key, 0);
                if (!c14740e62.mDirectoryMetricsMap.containsKey(key)) {
                    c14740e62.mDirectoryMetricsMap.put(key, new C14730e5());
                }
                Object obj = c14740e62.mDirectoryMetricsMap.get(key);
                C24750yX.A0C(obj);
                ((C14730e5) obj).A00 += c14730e5.A00;
                if (!c14740e62.mDirectoryMetricsMap.containsKey(key)) {
                    c14740e62.mDirectoryMetricsMap.put(key, new C14730e5());
                }
                Object obj2 = c14740e62.mDirectoryMetricsMap.get(key);
                C24750yX.A0C(obj2);
                ((C14730e5) obj2).A01 += c14730e5.A01;
            }
        }
        return c14740e62;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        C14740e6 c14740e6 = (C14740e6) abstractC14600ds;
        C24750yX.A0G(c14740e6, 0);
        this.mDirectoryMetricsMap = A00(c14740e6.mDirectoryMetricsMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.mDirectoryMetricsMap, ((C14740e6) obj).mDirectoryMetricsMap);
    }

    public int hashCode() {
        return this.mDirectoryMetricsMap.hashCode();
    }

    public static final HashMap A00(Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            C14730e5 c14730e5 = (C14730e5) entryA13.getValue();
            C24750yX.A0G(c14730e5, 1);
            C14730e5 c14730e52 = new C14730e5();
            c14730e52.A00 = c14730e5.A00;
            c14730e52.A01 = c14730e5.A01;
            mapA0w.put(key, c14730e52);
        }
        return mapA0w;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DiskAttributionMetrics{");
        sbA0k.append(this.mDirectoryMetricsMap);
        return AnonymousClass001.A0f(sbA0k);
    }
}
