package com.facebook.distribgw.client.msys;

import java.util.LinkedList;
import java.util.Map;
import p000X.C0RG;
import p000X.C1SO;
import p000X.C1SP;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class DgwNotificationCallback {
    public static final Companion Companion = new Companion();
    public static volatile C1SO gListener;

    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final void reportConnectionState(String str, final int i) {
            C1SO c1so = DgwNotificationCallback.gListener;
            if (c1so != null) {
                C24750yX.A0G(str, 0);
                Map map = c1so.A05;
                synchronized (map) {
                    map.put(str, Integer.valueOf(i));
                }
                LinkedList<C1SP> linkedList = c1so.A04;
                synchronized (linkedList) {
                    for (final C1SP c1sp : linkedList) {
                        c1sp.A01.execute(new Runnable() { // from class: X.1se
                            public static final String __redex_internal_original_name = "DgwConnectivityTracker$sendConnectionState$1$1$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i2 = i;
                                C46Z c46z = c1sp.A00;
                                if (i2 == 1) {
                                    c46z.BxR();
                                } else {
                                    c46z.BxU();
                                }
                            }
                        });
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void reportDisconnect(String str, int i, final String str2) {
            C1SO c1so = DgwNotificationCallback.gListener;
            if (c1so != null) {
                C24750yX.A0G(str, 0);
                C24750yX.A0G(str2, 2);
                final Integer num = C0RG.A00(6)[i];
                Map map = c1so.A05;
                synchronized (map) {
                    map.put(str, 2);
                }
                LinkedList<C1SP> linkedList = c1so.A04;
                synchronized (linkedList) {
                    for (final C1SP c1sp : linkedList) {
                        c1sp.A01.execute(new Runnable() { // from class: X.1sR
                            public static final String __redex_internal_original_name = "DgwConnectivityTracker$sendDisconnection$1$1$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1sp.A00.C0r(num, str2);
                            }
                        });
                    }
                }
            }
        }
    }

    public static final void reportConnectionState(String str, int i) {
        Companion.reportConnectionState(str, i);
    }

    public static final void reportDisconnect(String str, int i, String str2) {
        Companion.reportDisconnect(str, i, str2);
    }
}
