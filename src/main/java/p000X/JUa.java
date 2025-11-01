package p000X;

import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class JUa {
    public int A00;
    public int A01;
    public Connection A02;
    public LocalChannel A03;
    public IManagedBufferPool A04;
    public InterfaceC44402Kw5 A05;
    public Integer A06;
    public Function0 A07;
    public Function1 A08;
    public C08Q A09;
    public volatile String A0A;

    @NeverInline
    public static final void A00(JUa jUa, String str) {
        WarpLog.Companion.m478d("WARP.ACDCConnection", AbstractC10760Rg.A0Z("[DebugStats] ", str));
        jUa.A0A = str;
    }
}
