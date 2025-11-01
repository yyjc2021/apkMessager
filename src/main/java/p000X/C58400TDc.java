package p000X;

import android.content.Context;
import java.lang.Thread;
import java.util.List;

/* renamed from: X.TDc */
/* loaded from: classes11.dex */
public final class C58400TDc {
    public static volatile C58400TDc A06;
    public Context A00;
    public C59375TnF A01;
    public C55243RdF A02;
    public Thread.UncaughtExceptionHandler A03;
    public List A04;
    public volatile SRV A05;

    public static void A00() {
        if (!(Thread.currentThread() instanceof C55186Rc8)) {
            throw AnonymousClass001.A0P("Call expected from worker thread");
        }
    }
}
