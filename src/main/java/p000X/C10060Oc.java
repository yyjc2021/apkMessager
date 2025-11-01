package p000X;

import android.util.Pair;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0Oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10060Oc extends AbstractC14600ds {
    public static final long serialVersionUID = 0;
    public HashMap threadCpuMap = AnonymousClass001.A0w();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            HashMap map = this.threadCpuMap;
            HashMap map2 = ((C10060Oc) obj).threadCpuMap;
            if (map != null) {
                return map.equals(map2);
            }
            if (map2 != null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A08(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C10060Oc c10060Oc = (C10060Oc) abstractC14600ds;
        C10060Oc c10060Oc2 = (C10060Oc) abstractC14600ds2;
        if (c10060Oc2 == null) {
            c10060Oc2 = new C10060Oc();
        }
        if (c10060Oc == null) {
            c10060Oc2.threadCpuMap = this.threadCpuMap;
        } else {
            c10060Oc2.threadCpuMap.keySet().retainAll(this.threadCpuMap.keySet());
            Iterator itA10 = AnonymousClass001.A10(this.threadCpuMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                Object key = entryA13.getKey();
                Object obj = ((Pair) entryA13.getValue()).first;
                C0Io c0Io = (C0Io) ((Pair) entryA13.getValue()).second;
                if (!c10060Oc2.threadCpuMap.containsKey(key)) {
                    c10060Oc2.threadCpuMap.put(key, new Pair(obj, new C0Io()));
                }
                Object obj2 = c10060Oc2.threadCpuMap.get(key);
                AnonymousClass066.A00(obj2);
                C0Io c0Io2 = (C0Io) ((Pair) obj2).second;
                if (c10060Oc.threadCpuMap.containsKey(key)) {
                    c0Io.A08((C0Io) ((Pair) c10060Oc.threadCpuMap.get(key)).second, c0Io2);
                } else {
                    c0Io2.A0A(c0Io);
                }
            }
        }
        return c10060Oc2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ AbstractC14600ds A09(AbstractC14600ds abstractC14600ds, AbstractC14600ds abstractC14600ds2) {
        C10060Oc c10060Oc = (C10060Oc) abstractC14600ds;
        C10060Oc c10060Oc2 = (C10060Oc) abstractC14600ds2;
        AnonymousClass066.A00(c10060Oc2);
        c10060Oc2.threadCpuMap.keySet().retainAll(this.threadCpuMap.keySet());
        Iterator itA10 = AnonymousClass001.A10(this.threadCpuMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (c10060Oc2.threadCpuMap.containsKey(entryA13.getKey())) {
                Object obj = c10060Oc2.threadCpuMap.get(entryA13.getKey());
                AnonymousClass066.A00(obj);
                ((C0Io) ((Pair) obj).second).A0A((C0Io) ((Pair) entryA13.getValue()).second);
            } else {
                c10060Oc2.threadCpuMap.put(entryA13.getKey(), entryA13.getValue());
            }
        }
        AnonymousClass066.A00(c10060Oc);
        Iterator itA102 = AnonymousClass001.A10(c10060Oc.threadCpuMap);
        while (itA102.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA102);
            Object key = entryA132.getKey();
            if (c10060Oc2.threadCpuMap.containsKey(key)) {
                C0Io c0Io = (C0Io) ((Pair) c10060Oc2.threadCpuMap.get(key)).second;
                c0Io.A09((C0Io) ((Pair) entryA132.getValue()).second, c0Io);
            } else {
                c10060Oc2.threadCpuMap.put(entryA132.getKey(), entryA132.getValue());
            }
        }
        return c10060Oc2;
    }

    @Override // p000X.AbstractC14600ds
    public /* bridge */ /* synthetic */ void A0A(AbstractC14600ds abstractC14600ds) {
        this.threadCpuMap = ((C10060Oc) abstractC14600ds).threadCpuMap;
    }

    public int hashCode() {
        HashMap map = this.threadCpuMap;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    public String toString() {
        return AbstractC10760Rg.A0k("ThreadCpuMetrics{ ", this.threadCpuMap.toString(), " }");
    }
}
