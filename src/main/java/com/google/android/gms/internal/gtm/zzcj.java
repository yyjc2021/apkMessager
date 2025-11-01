package com.google.android.gms.internal.gtm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C56675SRe;
import p000X.C56681SRk;
import p000X.C56685SRo;
import p000X.RunnableC59679TvM;
import p000X.TMD;
import p000X.TRf;
import p000X.TRs;
import p000X.TVA;
import p000X.Tu9;

/* loaded from: classes11.dex */
public final class zzcj extends BroadcastReceiver {
    public TRs A00;
    public boolean A01;
    public boolean A02;

    public static void A00(C56685SRo c56685SRo) {
        Context context = c56685SRo.A05.A00.A00;
        Intent intent = new Intent("com.google.analytics.RADIO_POWERED");
        intent.addCategory(context.getPackageName());
        intent.putExtra("com.google.android.gms.internal.gtm.zzcj", true);
        context.sendOrderedBroadcast(intent, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0048  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context context, Intent intent) {
        int i;
        NetworkInfo activeNetworkInfo;
        int iA01 = C0DX.A01(1213994756);
        TRs tRs = this.A00;
        TRs.A01(tRs.A0C);
        TRs.A01(tRs.A06);
        String action = intent.getAction();
        TRs tRs2 = this.A00;
        C56681SRk c56681SRk = tRs2.A0C;
        TRs.A01(c56681SRk);
        c56681SRk.A0H("NetworkBroadcastReceiver received action", action);
        if (AnonymousClass000.A00(24).equals(action)) {
            try {
                activeNetworkInfo = ((ConnectivityManager) this.A00.A00.getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
            if (activeNetworkInfo != null) {
                boolean z = activeNetworkInfo.isConnected();
                if (this.A02 != z) {
                    this.A02 = z;
                    C56675SRe c56675SRe = tRs2.A06;
                    TRs.A01(c56675SRe);
                    c56675SRe.A0H("Network connectivity status changed", Boolean.valueOf(z));
                    TVA.A0A(c56675SRe).A02.submit(new Tu9(c56675SRe));
                }
                i = -1491236826;
            }
        } else if ("com.google.analytics.RADIO_POWERED".equals(action)) {
            if (!intent.hasExtra("com.google.android.gms.internal.gtm.zzcj")) {
                C56675SRe c56675SRe2 = tRs2.A06;
                TRs.A01(c56675SRe2);
                TVA.A0F(c56675SRe2, "Radio powered up", 2);
                c56675SRe2.A0N();
                Context context2 = ((TVA) c56675SRe2).A00.A00;
                if (TRf.A00(context2) && TMD.A01(context2)) {
                    Intent intentA08 = AnonymousClass001.A08("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
                    intentA08.setComponent(new ComponentName(context2, "com.google.android.gms.analytics.AnalyticsService"));
                    context2.startService(intentA08);
                } else {
                    c56675SRe2.A0N();
                    TVA.A0A(c56675SRe2).A02.submit(new RunnableC59679TvM(c56675SRe2, null));
                }
            }
            i = -1058384818;
        } else {
            C56681SRk c56681SRk2 = tRs2.A0C;
            TRs.A01(c56681SRk2);
            c56681SRk2.A0J("NetworkBroadcastReceiver received unknown action", action);
            i = 372240905;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
