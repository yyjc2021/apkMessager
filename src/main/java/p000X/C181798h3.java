package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threadview.threadviewtitleclick.UnjoinedBroadcastChannelThreadViewTitleClickImplementation;
import com.facebook.messaging.threadsettings.plugins.threadviewentrypoint.threadviewtitleclick.ThreadViewTitleClick;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8h3 */
/* loaded from: classes5.dex */
public final class C181798h3 {
    public UnjoinedBroadcastChannelThreadViewTitleClickImplementation A00;
    public ThreadViewTitleClick A01;
    public Object A02;
    public Object A03;
    public final Context A04;
    public final C0X0 A05;
    public final AbstractC90674Kz A06;
    public final ThreadKey A07;
    public final C60U A09;
    public final InterfaceC141096ir A0A;
    public final C134296Sd A0B;
    public final FbUserSession A0C;
    public final Capabilities A0E;
    public final C4H2 A0D = C1Y9.A02;
    public final C1YE A08 = C1YE.A01;

    public C181798h3(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C60U c60u, InterfaceC141096ir interfaceC141096ir, C134296Sd c134296Sd, Capabilities capabilities) {
        this.A0C = fbUserSession;
        this.A04 = context;
        this.A07 = threadKey;
        this.A09 = c60u;
        this.A0E = capabilities;
        this.A0B = c134296Sd;
        this.A0A = interfaceC141096ir;
        this.A06 = abstractC90674Kz;
        this.A05 = c0x0;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0034 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0037, B:53:0x0045, B:54:0x0054, B:50:0x0034, B:44:0x0020, B:46:0x0028, B:47:0x002d), top: B:68:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C181798h3 c181798h3) {
        boolean zBooleanValue;
        Object obj;
        if (c181798h3.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181798h3.A08;
            c1ye.A02("messaging.publicchats.threadview.threadviewtitleclick.UnjoinedBroadcastChannelThreadViewTitleClickImplementation");
            try {
                try {
                    Boolean boolBZU = c181798h3.A0D.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC135766Yc.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C60U c60u = c181798h3.A09;
                        C24750yX.A0G(c60u, 0);
                        if (C2TH.A09(c60u.A03)) {
                            c181798h3.A00 = new UnjoinedBroadcastChannelThreadViewTitleClickImplementation(c181798h3.A04, c181798h3.A0C, c181798h3.A07, c60u);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c181798h3.A02 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c181798h3.A02 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181798h3.A02 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0036 A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #1 {Exception -> 0x006a, blocks: (B:48:0x0013, B:50:0x001b, B:60:0x0039, B:62:0x004c, B:64:0x0050, B:66:0x0054, B:68:0x005c, B:69:0x0067, B:59:0x0036, B:51:0x0020, B:53:0x0026, B:55:0x002a, B:56:0x002f), top: B:83:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C181798h3 c181798h3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadSummary threadSummary;
        Capabilities capabilities;
        if (c181798h3.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181798h3.A08;
            c1ye.A02("messaging.threadsettings.threadviewentrypoint.threadviewtitleclick.ThreadViewTitleClick");
            try {
                try {
                    Boolean boolBZU = c181798h3.A0D.BZU("com.facebook.messaging.threadsettings.plugins.threadviewentrypoint.ThreadsettingsThreadviewentrypointKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182008hP.A00 != i || (bool = AbstractC182008hP.A01) == null) ? AbstractC182008hP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities2 = c181798h3.A0E;
                        C60U c60u = c181798h3.A09;
                        C24750yX.A0G(capabilities2, 0);
                        C24750yX.A0G(c60u, 1);
                        if (capabilities2.A00(23) || !((threadSummary = c60u.A03) == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(223))) {
                            c181798h3.A01 = new ThreadViewTitleClick(c181798h3.A0C);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c181798h3.A03 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c181798h3.A03 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181798h3.A03 != C1Y5.A03;
    }
}
