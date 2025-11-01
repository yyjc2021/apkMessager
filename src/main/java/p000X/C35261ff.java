package p000X;

import com.facebook.analytics.counterlogger.CommunicationScheduler;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1ff */
/* loaded from: classes2.dex */
public final class C35261ff {
    public final Map A01 = new HashMap();
    public final CommunicationScheduler A00 = (CommunicationScheduler) C272118f.A01(16531);

    @NeverInline
    public void A00(String str) {
        A02(str, 1L, "core_counters");
    }

    public void A01(String str) {
        A02(str, 1L, "counters");
    }

    public void A02(String str, long j, String str2) {
        boolean z;
        Map map = this.A01;
        synchronized (map) {
            if (map.containsKey(str2)) {
                z = true;
            } else {
                map.put(str2, new HashMap());
                z = false;
            }
        }
        if (!z) {
            synchronized (this) {
                CommunicationScheduler communicationScheduler = this.A00;
                C43931wS c43931wS = new C43931wS(this, str2);
                synchronized (communicationScheduler.A06) {
                    Map map2 = communicationScheduler.A07;
                    Map map3 = (Map) map2.get(str2);
                    if (map3 == null) {
                        map3 = new HashMap();
                        map2.put(str2, map3);
                    }
                    Object obj = map3.get("data");
                    if (obj == null || obj == c43931wS) {
                        map3.put("data", c43931wS);
                    } else {
                        C18960nH.A0G("com.facebook.analytics.counterlogger.CommunicationScheduler", "Duplicate Logger Registration");
                    }
                }
            }
        }
        synchronized (map) {
            Map map4 = (Map) map.get(str2);
            if (!map4.containsKey(str)) {
                map4.put(str, new C43951wU());
            }
            C43951wU c43951wU = (C43951wU) map4.get(str);
            c43951wU.A00++;
            c43951wU.A02 += j;
            c43951wU.A01 += j * j;
        }
    }
}
