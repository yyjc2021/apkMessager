package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.12f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C256912f {
    public static final IntentFilter A07;
    public BroadcastReceiver A00;
    public Context A01;
    public Handler A02;
    public C254711j A03;
    public InterfaceC257012g A04;
    public AtomicLong A05;
    public AtomicReference A06;

    static {
        IntentFilter intentFilter = new IntentFilter();
        A07 = intentFilter;
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.setPriority(999);
    }

    public boolean A00() {
        Boolean bool = (Boolean) this.A06.get();
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            C11L c11lA00 = this.A03.A00(PowerManager.class, "power");
            if (c11lA00.A04()) {
                return ((PowerManager) c11lA00.A03()).isInteractive();
            }
        } catch (RuntimeException unused) {
        }
        return false;
    }
}
