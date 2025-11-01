package p000X;

import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class JUI {
    public Connection A00;
    public LocalChannel A01;
    public Function0 A02;
    public C08Q A03;
    public C4D0 A04;
    public InterfaceC880948m A05;
    public boolean A06;
    public volatile String A07;

    @NeverInline
    public static void A00(JUI jui, String str) {
        WarpLog.Companion.m478d("WARP.SnamServiceLauncher", AbstractC10760Rg.A0Z("[DebugStats] ", str));
        jui.A07 = str;
    }
}
