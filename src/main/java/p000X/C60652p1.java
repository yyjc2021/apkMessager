package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.2p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60652p1 {
    public static C60652p1 A08;
    public C60702p6 A00;
    public final Context A01;
    public final IntentFilter A02;
    public final C60612ox A03;
    public final Set A04;
    public final Handler A05;
    public final InterfaceC75463d6 A06;
    public final Set A07;

    public C60652p1(Context context, InterfaceC75463d6 interfaceC75463d6) {
        C60612ox c60612ox = new C60612ox("SplitInstallListenerRegistry");
        IntentFilter intentFilter = new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService");
        this.A04 = new HashSet();
        this.A00 = null;
        this.A03 = c60612ox;
        this.A02 = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.A01 = applicationContext != null ? applicationContext : context;
        this.A05 = new Handler(Looper.getMainLooper());
        this.A07 = new LinkedHashSet();
        this.A06 = interfaceC75463d6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.2p6, android.content.BroadcastReceiver] */
    public final synchronized void A00(InterfaceC76053eQ interfaceC76053eQ) {
        C60702p6 c60702p6;
        this.A03.A03("registerListener", new Object[0]);
        Set set = this.A04;
        set.add(interfaceC76053eQ);
        if (!set.isEmpty() && this.A00 == null) {
            ?? r4 = new BroadcastReceiver() { // from class: X.2p6
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    int iA01 = C0DX.A01(-603892414);
                    C60652p1 c60652p1 = this.A00;
                    Bundle bundleExtra = intent.getBundleExtra("session_state");
                    if (bundleExtra != null) {
                        C37H c37hA00 = C3LD.A00(bundleExtra);
                        c60652p1.A03.A01("ListenerRegistryBroadcastReceiver.onReceive: %s", c37hA00);
                        c60652p1.A01(c37hA00);
                    }
                    C0DX.A0D(1890028192, iA01, intent);
                }
            };
            this.A00 = r4;
            int i = Build.VERSION.SDK_INT;
            Context context = this.A01;
            IntentFilter intentFilter = this.A02;
            if (i >= 33) {
                context.registerReceiver(r4, intentFilter, 2);
            } else {
                context.registerReceiver(r4, intentFilter);
            }
        }
        if (set.isEmpty() && (c60702p6 = this.A00) != null) {
            this.A01.unregisterReceiver(c60702p6);
            this.A00 = null;
        }
    }

    public final synchronized void A01(C3LD c3ld) {
        Iterator it = new LinkedHashSet(this.A07).iterator();
        while (it.hasNext()) {
            ((InterfaceC76733fw) it.next()).CWN(c3ld);
        }
        Iterator it2 = C18N.A0y(this.A04).iterator();
        while (it2.hasNext()) {
            ((InterfaceC76053eQ) it2.next()).CWN(c3ld);
        }
    }
}
