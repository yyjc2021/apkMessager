package com.facebook.messaging.banner.datafetch.connectivity.datasource;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p000X.AbstractC93734aB;
import p000X.C170997ya;
import p000X.C1W8;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C5OB;
import p000X.C5P7;

/* loaded from: classes4.dex */
public final class ConnectionStatusAppJob {
    public static final C5P7 A01 = new C5P7();
    public final Set A00;

    public ConnectionStatusAppJob() {
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        C24750yX.A0C(setNewSetFromMap);
        this.A00 = setNewSetFromMap;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r13v0 com.facebook.messaging.banner.datafetch.connectivity.datasource.ConnectionStatusAppJob) */
    public static final synchronized void A00(ConnectionStatusAppJob connectionStatusAppJob, boolean z) {
        synchronized (connectionStatusAppJob) {
            Iterator it = connectionStatusAppJob.A00.iterator();
            while (it.hasNext()) {
                C5OB c5ob = ((C170997ya) it.next()).A00;
                c5ob.A02 = !z;
                if (z) {
                    C5OB.A03(c5ob.A05, c5ob, "APP_FOREGROUNDED");
                } else {
                    ((C1W8) C273418w.A0D(c5ob.A06)).A04(c5ob.A05, AbstractC93734aB.A14(c5ob.A0D), "APP_BACKGROUNDED", C5OB.A01(c5ob).name(), C5OB.A00(c5ob).name(), "NA", "NA", -1);
                }
            }
        }
    }
}
