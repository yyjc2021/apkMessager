package com.facebook.blescan;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C18960nH;
import p000X.C52764Psz;
import p000X.C53564QOg;
import p000X.REG;

/* loaded from: classes10.dex */
public final class BleScanOperation extends REG {
    public Context A00;
    public C52764Psz A01;
    public C53564QOg A02;
    public ScheduledExecutorService A03;
    public boolean A04;

    public static void A00(BleScanOperation bleScanOperation) {
        boolean z;
        bleScanOperation.A04 = false;
        bleScanOperation.A01 = null;
        C53564QOg c53564QOg = bleScanOperation.A02;
        if (c53564QOg != null) {
            synchronized (c53564QOg) {
                z = c53564QOg.A0B;
            }
            if (z) {
                try {
                    bleScanOperation.A02.A01();
                } catch (Exception e) {
                    C18960nH.A0H("com.facebook.blescan.BleScanOperation", "Exception stopping BLE scanning", e);
                }
            }
            bleScanOperation.A02 = null;
        }
    }
}
