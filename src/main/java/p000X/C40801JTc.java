package p000X;

import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.JTc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40801JTc {
    public C46119Lqo A00;
    public Connection A01;
    public LocalChannel A02;
    public Function1 A03;
    public Function2 A04;

    @NeverInline
    public static final void A00(C40801JTc c40801JTc, String str, String str2) {
        WarpLog.Companion.m481e("WARP.ACDCPeerBuildInfo", AbstractC10760Rg.A0x("Error: ", str, " - ", str2), new String[0]);
        Function2 function2 = c40801JTc.A04;
        if (function2 != null) {
            function2.invoke(str, str2);
        }
    }
}
