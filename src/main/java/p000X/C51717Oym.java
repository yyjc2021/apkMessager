package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.Oym */
/* loaded from: classes10.dex */
public final class C51717Oym extends REG {
    public BroadcastReceiver A00;
    public Context A01;
    public InterfaceC17960lN A02;
    public C0Js A03;
    public C42F A04;
    public C42A A05;
    public C52757Pss A06;
    public C42D A07;
    public ScheduledExecutorService A08;
    public ScheduledFuture A09;
    public boolean A0A;

    public static void A00(C51717Oym c51717Oym) {
        c51717Oym.A0A = false;
        c51717Oym.A06 = null;
        BroadcastReceiver broadcastReceiver = c51717Oym.A00;
        if (broadcastReceiver != null) {
            c51717Oym.A01.unregisterReceiver(broadcastReceiver);
            c51717Oym.A00 = null;
        }
        ScheduledFuture scheduledFuture = c51717Oym.A09;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c51717Oym.A09 = null;
        }
    }
}
