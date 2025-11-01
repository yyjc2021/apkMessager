package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.audioevents.AudioEventsImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.audiooutput.AudioOutputImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.avatar.AvatarImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.connectionquality.ConnectionQualityImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.EffectImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive.InteractiveEffectNotificationFeature;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.groupescalation.GroupEscalationImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.localmediashare.LocalMediaShareImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols.ModeratorControlsImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.raisehand.RaiseHandImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.screensharing.ScreenSharingImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.userstateupdate.UserStateUpdateImplementation;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.voiceactivity.VoiceActivityImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.92g */
/* loaded from: classes5.dex */
public final class C1918992g {
    public AudioEventsImplementation A00;
    public AudioOutputImplementation A01;
    public AvatarImplementation A02;
    public ConnectionQualityImplementation A03;
    public CoplayImplementation A04;
    public EffectImplementation A05;
    public InteractiveEffectNotificationFeature A06;
    public GroupEscalationImplementation A07;
    public LocalMediaShareImplementation A08;
    public LowBatteryNotificationImplementation A09;
    public ModeratorControlsImplementation A0A;
    public RaiseHandImplementation A0B;
    public ScreenSharingImplementation A0C;
    public UserStateUpdateImplementation A0D;
    public VoiceActivityImplementation A0E;
    public Object A0F;
    public Object A0G;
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
    public final C8KB A0V;
    public final Context A0W;
    public final FbUserSession A0X;
    public final String A0Z;
    public final C4H2 A0Y = C1Y9.A02;
    public final C1YE A0U = C1YE.A01;

    public C1918992g(Context context, FbUserSession fbUserSession, C8KB c8kb, String str) {
        this.A0W = context;
        this.A0V = c8kb;
        this.A0X = fbUserSession;
        this.A0Z = str;
    }

    public static ConnectionQualityImplementation A00(Context context, FbUserSession fbUserSession, String str) {
        C18P.A1J(context, str);
        ConnectionQualityImplementation connectionQualityImplementation = new ConnectionQualityImplementation();
        connectionQualityImplementation.A00 = context;
        connectionQualityImplementation.A01 = fbUserSession;
        connectionQualityImplementation.A02 = C273318u.A01(context, 66204);
        connectionQualityImplementation.A04 = AbstractC29061Hl.A02(fbUserSession, 67478);
        connectionQualityImplementation.A05 = AbstractC79973nY.A02(str);
        connectionQualityImplementation.A03 = AbstractC29061Hl.A02(fbUserSession, 66860);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return connectionQualityImplementation;
    }

    public static boolean A01(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.audioevents.AudioEventsImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A00 = new AudioEventsImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0F = obj;
                } catch (Exception e) {
                    c1918992g.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0F != C1Y5.A03;
    }

    public static boolean A02(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.audiooutput.AudioOutputImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A01 = new AudioOutputImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0G = obj;
                } catch (Exception e) {
                    c1918992g.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0G != C1Y5.A03;
    }

    public static boolean A03(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.avatar.AvatarImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A02 = new AvatarImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0H = obj;
                } catch (Exception e) {
                    c1918992g.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0035 A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:41:0x0012, B:43:0x001a, B:53:0x0038, B:55:0x004f, B:56:0x005b, B:52:0x0035, B:44:0x001f, B:46:0x0025, B:48:0x0029, B:49:0x002e), top: B:68:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.connectionquality.ConnectionQualityImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c1918992g.A0X;
                        C24750yX.A0G(fbUserSession, 0);
                        if (C18P.A1Z(((C1918291z) C1C7.A05(fbUserSession, 66860)).A02)) {
                            c1918992g.A03 = A00(c1918992g.A0W, fbUserSession, c1918992g.A0Z);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c1918992g.A0I = obj;
                    }
                } catch (Exception e) {
                    c1918992g.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0I != C1Y5.A03;
    }

    public static boolean A05(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.coplay.CoplayImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A04 = new CoplayImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0J = obj;
                } catch (Exception e) {
                    c1918992g.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0J != C1Y5.A03;
    }

    public static boolean A06(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.effect.EffectImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A05 = new EffectImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0K = obj;
                } catch (Exception e) {
                    c1918992g.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0K != C1Y5.A03;
    }

    public static boolean A07(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.effect.interactive.InteractiveEffectNotificationFeature");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A06 = new InteractiveEffectNotificationFeature(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0L = obj;
                } catch (Exception e) {
                    c1918992g.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0L != C1Y5.A03;
    }

    public static boolean A08(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.groupescalation.GroupEscalationImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A07 = new GroupEscalationImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0M = obj;
                } catch (Exception e) {
                    c1918992g.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0M != C1Y5.A03;
    }

    public static boolean A09(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.localmediashare.LocalMediaShareImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A08 = new LocalMediaShareImplementation(c1918992g.A0W, c1918992g.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0N = obj;
                } catch (Exception e) {
                    c1918992g.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0N != C1Y5.A03;
    }

    public static boolean A0A(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A09 = new LowBatteryNotificationImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0O = obj;
                } catch (Exception e) {
                    c1918992g.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0O != C1Y5.A03;
    }

    public static boolean A0B(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.moderatorcontrols.ModeratorControlsImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A0A = new ModeratorControlsImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0P = obj;
                } catch (Exception e) {
                    c1918992g.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0P != C1Y5.A03;
    }

    public static boolean A0C(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.raisehand.RaiseHandImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A0B = new RaiseHandImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0Q = obj;
                } catch (Exception e) {
                    c1918992g.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0Q != C1Y5.A03;
    }

    public static boolean A0D(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.screensharing.ScreenSharingImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A0C = new ScreenSharingImplementation(c1918992g.A0W, c1918992g.A0X, c1918992g.A0Z);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0R = obj;
                } catch (Exception e) {
                    c1918992g.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0R != C1Y5.A03;
    }

    public static boolean A0E(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.userstateupdate.UserStateUpdateImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A0D = new UserStateUpdateImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0S = obj;
                } catch (Exception e) {
                    c1918992g.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0S != C1Y5.A03;
    }

    public static boolean A0F(C1918992g c1918992g) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1918992g.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1918992g.A0U;
            c1ye.A02("messaging.rtc.incall.notification.feature.voiceactivity.VoiceActivityImplementation");
            try {
                try {
                    Boolean boolBZU = c1918992g.A0Y.BZU("com.facebook.messaging.rtc.incall.plugins.notification.feature.RtcIncallNotificationFeatureKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C93Z.A00 != i || (bool = C93Z.A01) == null) ? C93Z.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1918992g.A0E = new VoiceActivityImplementation(c1918992g.A0X, c1918992g.A0W);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1918992g.A0T = obj;
                } catch (Exception e) {
                    c1918992g.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c1918992g.A0T != C1Y5.A03;
    }
}
