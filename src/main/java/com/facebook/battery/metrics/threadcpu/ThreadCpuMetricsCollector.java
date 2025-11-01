package com.facebook.battery.metrics.threadcpu;

import android.os.Process;
import android.util.Pair;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC09940Nm;
import p000X.AbstractC10120Oi;
import p000X.AbstractC10760Rg;
import p000X.AbstractC14600ds;
import p000X.AnonymousClass001;
import p000X.C0Io;
import p000X.C0Kd;
import p000X.C10060Oc;
import p000X.C10100Og;
import p000X.C10130Oj;
import p000X.C18960nH;

/* loaded from: classes.dex */
public final class ThreadCpuMetricsCollector extends C0Kd {
    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C10060Oc();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) throws Throwable {
        C10060Oc c10060Oc = (C10060Oc) abstractC14600ds;
        if (c10060Oc == null) {
            throw AnonymousClass001.A0L("Null value passed to getSnapshot!");
        }
        try {
            HashMap mapA00 = C10100Og.A00();
            if (mapA00 == null) {
                return false;
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA10 = AnonymousClass001.A10(mapA00);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                String strA0j = AnonymousClass001.A0j(entryA13);
                String strA0i = AnonymousClass001.A0i(entryA13);
                C10130Oj c10130OjA01 = AbstractC10120Oi.A01(AbstractC10120Oi.A02(StringFormatUtil.formatStrLocaleSafe("/proc/%d/task/%s/stat", Integer.valueOf(Process.myPid()), strA0j)));
                if (c10130OjA01 != null) {
                    mapA0w.put(strA0j, new Pair(strA0i, c10130OjA01));
                }
            }
            c10060Oc.threadCpuMap.keySet().retainAll(mapA0w.keySet());
            Iterator itA102 = AnonymousClass001.A10(mapA0w);
            while (itA102.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                try {
                    int i = Integer.parseInt(AnonymousClass001.A0j(entryA132));
                    Object obj = ((Pair) entryA132.getValue()).first;
                    C10130Oj c10130Oj = (C10130Oj) ((Pair) entryA132.getValue()).second;
                    C0Io c0Io = new C0Io();
                    c0Io.userTimeS = c10130Oj.A03;
                    c0Io.systemTimeS = c10130Oj.A02;
                    HashMap map = c10060Oc.threadCpuMap;
                    Integer numValueOf = Integer.valueOf(i);
                    if (map.containsKey(numValueOf)) {
                        ((C0Io) ((Pair) c10060Oc.threadCpuMap.get(numValueOf)).second).A0A(c0Io);
                    } else {
                        c10060Oc.threadCpuMap.put(numValueOf, new Pair(obj, c0Io));
                    }
                } catch (NumberFormatException e) {
                    AbstractC09940Nm.A00("com.facebook.battery.metrics.threadcpu.ThreadCpuMetricsCollector", AbstractC10760Rg.A0Z("Thread Id is not an integer: ", AnonymousClass001.A0j(entryA132)), e);
                }
            }
            return true;
        } catch (Exception e2) {
            C18960nH.A05(C10100Og.class, "Error getting thread level CPU Usage data", e2);
            return false;
        }
    }
}
