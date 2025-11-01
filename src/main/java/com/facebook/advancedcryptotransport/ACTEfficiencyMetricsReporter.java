package com.facebook.advancedcryptotransport;

import p000X.C0DO;
import p000X.C0DQ;

/* loaded from: classes2.dex */
public class ACTEfficiencyMetricsReporter {
    public static void addBytesReadCount(int i) {
        C0DO c0do = C0DO.A02;
        long j = i;
        synchronized (c0do) {
            C0DQ c0dq = c0do.A01;
            c0dq.receiveBytes += j;
            c0dq.receiveCount++;
            long jNow = C0DO.A04.now();
            C0DO.A03.A00(jNow - 5, jNow);
        }
    }

    public static void addBytesWrittenCount(int i) {
        C0DO c0do = C0DO.A02;
        long j = i;
        synchronized (c0do) {
            C0DQ c0dq = c0do.A01;
            c0dq.sendBytes += j;
            c0dq.sendCount++;
            long jNow = C0DO.A04.now();
            C0DO.A03.A00(jNow - 5, jNow);
        }
    }
}
