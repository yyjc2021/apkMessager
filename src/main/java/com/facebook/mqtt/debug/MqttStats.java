package com.facebook.mqtt.debug;

import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AnonymousClass001;
import p000X.C273418w;
import p000X.J4Q;
import p000X.JW3;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MqttStats {
    public long A00;
    public final C273418w A01;
    public final Map A02;

    public MqttStats() {
        C273418w c273418wA0P = AbstractC165607oQ.A0P();
        this.A01 = c273418wA0P;
        this.A02 = AnonymousClass001.A0w();
        this.A00 = C273418w.A01(c273418wA0P);
    }

    private final synchronized J4Q A00(String str) {
        J4Q j4q;
        Map map = this.A02;
        j4q = (J4Q) map.get(str);
        if (j4q == null) {
            j4q = new J4Q();
            j4q.topicName = str;
            j4q.data = new JW3();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(str, j4q);
        }
        return j4q;
    }

    public final synchronized void A01(long j, String str, boolean z) {
        if (str == null) {
            str = "<not-specified>";
        }
        J4Q j4qA00 = A00(str);
        if (z) {
            j4qA00.data.sent += j;
        } else {
            j4qA00.data.recvd += j;
        }
        j4qA00.count++;
    }
}
