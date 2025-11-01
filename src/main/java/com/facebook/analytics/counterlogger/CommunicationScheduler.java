package com.facebook.analytics.counterlogger;

import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC62122ri;
import p000X.C0Js;
import p000X.C2L6;
import p000X.C35261ff;
import p000X.C35291fi;
import p000X.C38941mF;
import p000X.C43931wS;
import p000X.C43951wU;
import p000X.C4GG;
import p000X.C96374fJ;

/* loaded from: classes2.dex */
public final class CommunicationScheduler {
    public long A01;
    public long A02;
    public final C35291fi A03;
    public final C0Js A04;
    public final C0Js A05;
    public final Object A06 = new Object();
    public final Map A07 = new HashMap();
    public int A00 = 0;

    public CommunicationScheduler(C35291fi c35291fi, C0Js c0Js, C0Js c0Js2) {
        this.A03 = c35291fi;
        this.A04 = c0Js;
        this.A05 = c0Js2;
        this.A02 = c0Js2.now();
        this.A01 = c0Js.now();
    }

    public static void A00(CommunicationScheduler communicationScheduler, boolean z) {
        synchronized (communicationScheduler.A06) {
            long jNow = communicationScheduler.A05.now();
            long j = communicationScheduler.A02;
            communicationScheduler.A02 = jNow;
            long jNow2 = communicationScheduler.A04.now();
            long j2 = communicationScheduler.A01;
            communicationScheduler.A01 = jNow2;
            int i = communicationScheduler.A00;
            communicationScheduler.A00 = i + 1;
            for (Map.Entry entry : communicationScheduler.A07.entrySet()) {
                String str = (String) entry.getKey();
                Map map = (Map) entry.getValue();
                C35291fi c35291fi = communicationScheduler.A03;
                if (C96374fJ.A00 == null) {
                    synchronized (C96374fJ.class) {
                        try {
                            if (C96374fJ.A00 == null) {
                                C96374fJ.A00 = new C96374fJ(c35291fi);
                            }
                        } finally {
                        }
                    }
                }
                AbstractC62122ri abstractC62122riA3q = C96374fJ.A00.A00.A3q(str);
                boolean z2 = false;
                for (Map.Entry entry2 : map.entrySet()) {
                    if (abstractC62122riA3q.A0C()) {
                        C43931wS c43931wS = (C43931wS) entry2.getValue();
                        C35261ff c35261ff = c43931wS.A00;
                        String str2 = c43931wS.A01;
                        Map map2 = c35261ff.A01;
                        synchronized (map2) {
                            try {
                                Map map3 = (Map) map2.get(str2);
                                if (map3 != null) {
                                    ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map3);
                                    map3.clear();
                                    if (!immutableMapCopyOf.isEmpty()) {
                                        C38941mF c38941mF = C38941mF.A00;
                                        C2L6 c2l6 = new C2L6(c38941mF);
                                        C4GG it = immutableMapCopyOf.entrySet().iterator();
                                        while (it.hasNext()) {
                                            Map.Entry entry3 = (Map.Entry) it.next();
                                            String str3 = (String) entry3.getKey();
                                            C43951wU c43951wU = (C43951wU) entry3.getValue();
                                            C2L6 c2l62 = new C2L6(c38941mF);
                                            c2l62.A0n("count", c43951wU.A00);
                                            c2l62.A0o("sum", c43951wU.A02);
                                            c2l62.A0o("s_sum", c43951wU.A01);
                                            c2l6.A0i(c2l62, str3);
                                        }
                                        abstractC62122riA3q.A04(c2l6, (String) entry2.getKey());
                                        z2 = true;
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        C43931wS c43931wS2 = (C43931wS) entry2.getValue();
                        C35261ff c35261ff2 = c43931wS2.A00;
                        String str4 = c43931wS2.A01;
                        Map map4 = c35261ff2.A01;
                        synchronized (map4) {
                            try {
                                if (map4.containsKey(str4)) {
                                    ((Map) map4.get(str4)).clear();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                if (z2) {
                    abstractC62122riA3q.A08("period_start", j2);
                    abstractC62122riA3q.A08("period_end", jNow2);
                    abstractC62122riA3q.A08("real_start", j);
                    abstractC62122riA3q.A08("real_end", jNow);
                    abstractC62122riA3q.A0A("is_background", z);
                    abstractC62122riA3q.A07("session_count", i);
                    abstractC62122riA3q.A07("sample_rate", abstractC62122riA3q.A01());
                    abstractC62122riA3q.A03();
                }
            }
        }
    }
}
