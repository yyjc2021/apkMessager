package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rtc.plugins.calllifecycle.afterhours.AfterHoursCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.callaudio.CallAudioCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.callprefs.CallPrefsCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.callsurfacelogger.CallSurfaceLoggingLifecycyle;
import com.facebook.rtc.plugins.calllifecycle.cowatchad.CowatchAdControllerManager;
import com.facebook.rtc.plugins.calllifecycle.criticalpath.CriticalPathCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.crossprofile.CrossProfileAutoConnectCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.expression.RtcExpressionCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.fetchthreadmodel.FetchThreadModelCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.logging.LoggingCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.missedcall.MissedCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.moderatorcontrols.ModeratorControlsCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.multicall.MultiCallCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.ondatamessage.OnDataMessageCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.preinflation.PreinflationCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.rsys.RsysCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.voicemail.VoicemailCallLifecycle;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8Le */
/* loaded from: classes5.dex */
public final class C8Le {
    public AfterHoursCallLifecycle A00;
    public CallAudioCallLifecycle A01;
    public CallPrefsCallLifecycle A02;
    public CallSurfaceLoggingLifecycyle A03;
    public CowatchAdControllerManager A04;
    public CriticalPathCallLifecycle A05;
    public CrossProfileAutoConnectCallLifecycle A06;
    public RtcExpressionCallLifecycle A07;
    public FetchThreadModelCallLifecycle A08;
    public LoggingCallLifecycle A09;
    public MissedCallLifecycle A0A;
    public ModeratorControlsCallLifecycle A0B;
    public MultiCallCallLifecycle A0C;
    public OnDataMessageCallLifecycle A0D;
    public PreinflationCallLifecycle A0E;
    public RsysCallLifecycle A0F;
    public VoicemailCallLifecycle A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public final Context A0Z;
    public final FbUserSession A0a;
    public final C4H2 A0b = C1Y9.A02;
    public final C1YE A0c = C1YE.A01;

    public C8Le(FbUserSession fbUserSession, Context context) {
        this.A0Z = context;
        this.A0a = fbUserSession;
    }

    public static boolean A00(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0P == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.callaudio.CallAudioCallLifecycle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c8Le.A01 = new CallAudioCallLifecycle(c8Le.A0a, c8Le.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8Le.A0P = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c8Le.A0P = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0P != C1Y5.A03;
    }

    public static boolean A01(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0Q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.callsurfacelogger.CallSurfaceLoggingLifecycyle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c8Le.A03 = new CallSurfaceLoggingLifecycyle(c8Le.A0a);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8Le.A0Q = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c8Le.A0Q = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x005b A[Catch: Exception -> 0x0060, all -> 0x0066, TryCatch #0 {Exception -> 0x0060, blocks: (B:42:0x0013, B:44:0x001b, B:52:0x0035, B:54:0x0051, B:56:0x005d, B:55:0x005b, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:70:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0R == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.cowatchad.CowatchAdControllerManager");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C24750yX.A0G(c8Le.A0a, 1);
                        C272118f.A01(66855);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314575554093626L)) {
                            c8Le.A04 = new CowatchAdControllerManager();
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c8Le.A0R = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c8Le.A0R = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0R != C1Y5.A03;
    }

    public static boolean A03(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.criticalpath.CriticalPathCallLifecycle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c8Le.A05 = new CriticalPathCallLifecycle(c8Le.A0a);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8Le.A0S = obj;
                } catch (Exception e) {
                    c8Le.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c8Le.A0S != C1Y5.A03;
    }

    public static boolean A04(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0T == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.fetchthreadmodel.FetchThreadModelCallLifecycle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c8Le.A08 = new FetchThreadModelCallLifecycle(c8Le.A0a, c8Le.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8Le.A0T = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c8Le.A0T = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0T != C1Y5.A03;
    }

    public static boolean A05(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0U == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.logging.LoggingCallLifecycle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c8Le.A09 = new LoggingCallLifecycle(c8Le.A0a, c8Le.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8Le.A0U = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c8Le.A0U = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0U != C1Y5.A03;
    }

    public static boolean A06(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        if (c8Le.A0V == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.mediastream.SUPVideoCallingCallLifecycle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c8Le.A0a;
                        C24750yX.A0G(fbUserSession, 0);
                        AbstractC95744e2.A01.A00("SUPVideoCallingCallLifecycle", AbstractC10760Rg.A1D("isNeeded: ", C95364dN.A00(fbUserSession).A01()));
                    }
                    c8Le.A0V = C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c8Le.A0V = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0V != C1Y5.A03;
    }

    public static boolean A07(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0W == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.preinflation.PreinflationCallLifecycle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c8Le.A0E = new PreinflationCallLifecycle(c8Le.A0a, c8Le.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8Le.A0W = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c8Le.A0W = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0W != C1Y5.A03;
    }

    public static boolean A08(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0X == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.rsys.RsysCallLifecycle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c8Le.A0F = new RsysCallLifecycle(c8Le.A0a, c8Le.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8Le.A0X = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c8Le.A0X = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0X != C1Y5.A03;
    }

    public static boolean A09(C8Le c8Le) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c8Le.A0Y == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c8Le.A0c;
            c1ye.A02("rtc.calllifecycle.voicemail.VoicemailCallLifecycle");
            try {
                try {
                    Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Lg.A00 != i || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c8Le.A0G = new VoicemailCallLifecycle(c8Le.A0a, c8Le.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c8Le.A0Y = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c8Le.A0Y = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c8Le.A0Y != C1Y5.A03;
    }
}
