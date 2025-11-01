package com.facebook.messenger.app.accountcustomdata;

import android.accounts.Account;
import android.content.Context;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C271818c;
import p000X.C4GU;
import p000X.Ny5;

/* loaded from: classes4.dex */
public final class MessengerAccountCustomDataListener {
    public ScheduledFuture A00;
    public boolean A01 = false;
    public final C0M4 A04 = AbstractC93744aC.A0F();
    public final C0M4 A03 = C271818c.A00(49722);
    public final Context A02 = FbInjector.A00();
    public final C0M4 A07 = C271818c.A00(16427);
    public final Runnable A08 = new Runnable() { // from class: X.5gX
        public static final String __redex_internal_original_name = "MessengerAccountCustomDataListener$2";

        /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[Catch: all -> 0x009d, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x002b, B:8:0x0032, B:9:0x003c, B:11:0x0042, B:17:0x005d, B:19:0x006d, B:20:0x0076, B:22:0x007c, B:24:0x008a, B:25:0x0095, B:15:0x0057, B:26:0x0098), top: B:32:0x0003 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            Account accountA00;
            MessengerAccountCustomDataListener messengerAccountCustomDataListener = this.A00;
            synchronized (messengerAccountCustomDataListener) {
                HashMap mapA00 = ((C118755iZ) messengerAccountCustomDataListener.A03.get()).A00();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(new SsoSource(1, "com.facebook.messenger"));
                Context context = messengerAccountCustomDataListener.A02;
                ArrayList arrayListA03 = C56X.A03(context, arrayListA0t);
                if (!arrayListA03.isEmpty() && arrayListA03.get(0) != null) {
                    FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) arrayListA03.get(0);
                    Iterator itA10 = AnonymousClass001.A10(mapA00);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        String strA0i = AnonymousClass001.A0i(entryA13);
                        String strA00 = firstPartySsoSessionInfo.A00(AnonymousClass001.A0j(entryA13));
                        if (strA0i == null) {
                            if (strA00 != null) {
                                C1BN.A0B();
                                messengerAccountCustomDataListener.A05.get();
                                C28051Cd c28051Cd = C1DI.A04;
                                accountA00 = AbstractC156027To.A00(context, "com.facebook.messenger");
                                if (accountA00 != null) {
                                    C48660NEz c48660NEz = new C48660NEz();
                                    Iterator itA102 = AnonymousClass001.A10(mapA00);
                                    while (itA102.hasNext()) {
                                        Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                        String strA0j = AnonymousClass001.A0j(entryA132);
                                        String strA0i2 = AnonymousClass001.A0i(entryA132);
                                        if (strA0i2 != null) {
                                            C48660NEz.A00(c48660NEz, AbstractC10760Rg.A0Z("customKey", strA0j), strA0i2);
                                        }
                                    }
                                    c48660NEz.A01(accountA00, context);
                                }
                            }
                        } else if (!strA0i.equals(strA00)) {
                            C1BN.A0B();
                            messengerAccountCustomDataListener.A05.get();
                            C28051Cd c28051Cd2 = C1DI.A04;
                            accountA00 = AbstractC156027To.A00(context, "com.facebook.messenger");
                            if (accountA00 != null) {
                            }
                        }
                    }
                }
                messengerAccountCustomDataListener.A00 = null;
            }
        }
    };
    public final C0M4 A05 = C271818c.A00(131484);
    public final C4GU A06 = new Ny5(this, 2);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener) */
    public static synchronized void A00(MessengerAccountCustomDataListener messengerAccountCustomDataListener) {
        synchronized (messengerAccountCustomDataListener) {
            ScheduledFuture scheduledFuture = messengerAccountCustomDataListener.A00;
            if (scheduledFuture != null && !scheduledFuture.isCancelled() && !messengerAccountCustomDataListener.A00.isDone()) {
                messengerAccountCustomDataListener.A00.cancel(false);
            }
            messengerAccountCustomDataListener.A00 = ((ScheduledExecutorService) messengerAccountCustomDataListener.A07.get()).schedule(messengerAccountCustomDataListener.A08, LocationComponentOptions.STALE_STATE_DELAY_MS, TimeUnit.MILLISECONDS);
        }
    }
}
