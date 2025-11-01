package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mediaplatform.lifecycle.plugins.messenger.MessengerMediaPlatformLifecycleListener;
import com.facebook.messaging.communitymessaging.mobileconfig.plugins.mcinfra.lifecycleinit.GroupMobileConfigLifecycleInit;
import com.facebook.messaging.media.mediasendmonitor.plugins.lifecycle.MediaSendMonitorMsysLifecyclePluginImpl;
import com.facebook.messaging.media.upload.act.plugins.lifecycle.MediaUploadProgressMsysLifecyclePluginImpl;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.communitymessaging.communitycapabilities.CommunityCapabilitiesCheckerPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.encryptedbackups.EncryptedBackupsTraceConfigPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.errorhandling.ErrorHandlingImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.scheduledbreaks.ScheduledBreaksMailboxLifecycleListener;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.screentime.ScreenTimeMailboxLifecycleListener;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.supervision.SupervisionEdgeMailboxLifecycleListener;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.inboxtray.closeconnections.CloseConnectionsLoaderPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.notifications.MsysNotificationHandlerPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.pageadminnotifications.MsysPageAdminNotificationHandlerPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.syncstate.MsysLifecycleSyncStateTrackerPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.transports.TransportTaskDispatcherPluginImplementation;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.userprefs.UserPrefsMsysLifecyclePluginImplementation;
import com.facebook.messaging.msys.pushnotifications.plugins.notifications.lifecycle.MsysPushNotificationHandlerPluginImplementation;
import com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.cmcdperiodicdataloading.CMCDPeriodicDataUpdateImplementation;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.clearnotification.msysnotificationinboxlifecycle.MsysNotificationInboxLifecycleImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2VR */
/* loaded from: classes2.dex */
public final class C2VR {
    public MessengerMediaPlatformLifecycleListener A00;
    public GroupMobileConfigLifecycleInit A01;
    public MediaSendMonitorMsysLifecyclePluginImpl A02;
    public MediaUploadProgressMsysLifecyclePluginImpl A03;
    public CommunityCapabilitiesCheckerPluginImplementation A04;
    public EncryptedBackupsTraceConfigPluginImplementation A05;
    public ErrorHandlingImplementation A06;
    public ScheduledBreaksMailboxLifecycleListener A07;
    public ScreenTimeMailboxLifecycleListener A08;
    public SupervisionEdgeMailboxLifecycleListener A09;
    public CloseConnectionsLoaderPluginImplementation A0A;
    public MsysNotificationHandlerPluginImplementation A0B;
    public MsysPageAdminNotificationHandlerPluginImplementation A0C;
    public MsysLifecycleSyncStateTrackerPluginImplementation A0D;
    public TransportTaskDispatcherPluginImplementation A0E;
    public UserPrefsMsysLifecyclePluginImplementation A0F;
    public MsysPushNotificationHandlerPluginImplementation A0G;
    public CMCDPeriodicDataUpdateImplementation A0H;
    public MsysNotificationInboxLifecycleImplementation A0I;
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
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public final Context A0e;
    public final FbUserSession A0f;
    public final C4H2 A0g = C1Y9.A02;
    public int A0J = -1;
    public final C1YE A0d = C1YE.A01;

    public C2VR(FbUserSession fbUserSession, Context context) {
        this.A0e = context;
        this.A0f = fbUserSession;
    }

    public static int A00(C2VR c2vr) {
        int i = c2vr.A0J;
        if (i == -1) {
            i = A0B(c2vr) ? 1 : 0;
            if (A0J(c2vr)) {
                i++;
            }
            if (A0E(c2vr)) {
                i++;
            }
            if (A0F(c2vr)) {
                i++;
            }
            if (A0H(c2vr)) {
                i++;
            }
            if (A0C(c2vr)) {
                i++;
            }
            if (A0G(c2vr)) {
                i++;
            }
            if (A07(c2vr)) {
                i++;
            }
            if (A05(c2vr)) {
                i++;
            }
            if (A0I(c2vr)) {
                i++;
            }
            if (A06(c2vr)) {
                i++;
            }
            if (A02(c2vr)) {
                i++;
            }
            if (A09(c2vr)) {
                i++;
            }
            if (A08(c2vr)) {
                i++;
            }
            if (A0D(c2vr)) {
                i++;
            }
            if (A0A(c2vr)) {
                i++;
            }
            if (A01(c2vr)) {
                i++;
            }
            if (A04(c2vr)) {
                i++;
            }
            if (A03(c2vr)) {
                i++;
            }
            c2vr.A0J = i;
        }
        return i;
    }

    public static boolean A01(C2VR c2vr) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c2vr.A0K == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("mediaplatform.lifecycle.messenger.MessengerMediaPlatformLifecycleListener");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.mediaplatform.lifecycle.plugins.LifecycleKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC52542Vm.A00;
                        if (i2 != i || (bool = AbstractC52542Vm.A01) == null) {
                            if (AbstractC52542Vm.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("mediaplatform.lifecycle.LifecycleKillSwitch");
                                try {
                                    try {
                                        AbstractC52542Vm.A01 = true;
                                        AbstractC52542Vm.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC52542Vm.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c2vr.A00 = new MessengerMediaPlatformLifecycleListener(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0K = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c2vr.A0K = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0K != C1Y5.A03;
    }

    public static boolean A02(C2VR c2vr) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c2vr.A0L == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.communitymessaging.mobileconfig.mcinfra.lifecycleinit.GroupMobileConfigLifecycleInit");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.communitymessaging.mobileconfig.plugins.mcinfra.CommunitymessagingMobileconfigMcinfraKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C2Vh.A00;
                        if (i2 != i || (bool = C2Vh.A01) == null) {
                            if (C2Vh.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.mobileconfig.mcinfra.CommunitymessagingMobileconfigMcinfraKillSwitch");
                                try {
                                    try {
                                        C2Vh.A01 = true;
                                        C2Vh.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C2Vh.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c2vr.A01 = new GroupMobileConfigLifecycleInit(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0L = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c2vr.A0L = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0076 A[Catch: Exception -> 0x0082, all -> 0x0088, TryCatch #3 {Exception -> 0x0082, blocks: (B:54:0x0013, B:56:0x001b, B:70:0x0050, B:72:0x006c, B:74:0x0078, B:73:0x0076, B:57:0x0020, B:59:0x0026, B:61:0x002a, B:62:0x002f, B:68:0x0048, B:65:0x0035, B:67:0x0045, B:78:0x007e, B:79:0x0081), top: B:95:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C2VR c2vr) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c2vr.A0M == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.media.mediasendmonitor.lifecycle.MediaSendMonitorMsysLifecyclePluginImpl");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.media.mediasendmonitor.plugins.MediaMediasendmonitorKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC52562Vq.A00;
                        if (i2 != i || (bool = AbstractC52562Vq.A01) == null) {
                            if (AbstractC52562Vq.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.media.mediasendmonitor.MediaMediasendmonitorKillSwitch");
                                try {
                                    try {
                                        AbstractC52562Vq.A01 = true;
                                        AbstractC52562Vq.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC52562Vq.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c2vr.A0f;
                        C24750yX.A0G(fbUserSession, 1);
                        C272118f.A01(132724);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326223504497659L)) {
                            c2vr.A02 = new MediaSendMonitorMsysLifecyclePluginImpl(fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c2vr.A0M = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c2vr.A0M = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0M != C1Y5.A03;
    }

    public static boolean A04(C2VR c2vr) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c2vr.A0N == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.media.upload.act.lifecycle.MediaUploadProgressMsysLifecyclePluginImpl");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.media.upload.act.plugins.MediaUploadActKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC52552Vo.A00;
                        if (i2 != i || (bool = AbstractC52552Vo.A01) == null) {
                            if (AbstractC52552Vo.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.media.upload.act.MediaUploadActKillSwitch");
                                try {
                                    try {
                                        AbstractC52552Vo.A01 = true;
                                        AbstractC52552Vo.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC52552Vo.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c2vr.A03 = new MediaUploadProgressMsysLifecyclePluginImpl(c2vr.A0f);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0N = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c2vr.A0N = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0N != C1Y5.A03;
    }

    public static boolean A05(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0O == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.communitymessaging.communitycapabilities.CommunityCapabilitiesCheckerPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c2vr.A04 = new CommunityCapabilitiesCheckerPluginImplementation(c2vr.A0f);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0O = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0O = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0O != C1Y5.A03;
    }

    public static boolean A06(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0P == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.encryptedbackups.EncryptedBackupsTraceConfigPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c2vr.A05 = new EncryptedBackupsTraceConfigPluginImplementation(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0P = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0P = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0P != C1Y5.A03;
    }

    public static boolean A07(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0Q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.errorhandling.ErrorHandlingImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c2vr.A06 = new ErrorHandlingImplementation(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0Q = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0Q = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0036 A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:42:0x0013, B:44:0x001b, B:54:0x0039, B:56:0x0059, B:57:0x0062, B:53:0x0036, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:71:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0R == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.familycenter.scheduledbreaks.ScheduledBreaksMailboxLifecycleListener");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c2vr.A0e;
                        FbUserSession fbUserSession = c2vr.A0f;
                        C24750yX.A0G(fbUserSession, 1);
                        if (!((Boolean) AnonymousClass016.A01(new C22387Akn(fbUserSession, 36)).getValue()).booleanValue()) {
                            c2vr.A07 = new ScheduledBreaksMailboxLifecycleListener(fbUserSession, context);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c2vr.A0R = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c2vr.A0R = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0R != C1Y5.A03;
    }

    public static boolean A09(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0S == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.familycenter.screentime.ScreenTimeMailboxLifecycleListener");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c2vr.A08 = new ScreenTimeMailboxLifecycleListener(c2vr.A0f);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0S = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0S = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0059 A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:42:0x0013, B:44:0x001b, B:52:0x0035, B:54:0x004f, B:56:0x005b, B:55:0x0059, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:70:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0T == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.familycenter.supervision.SupervisionEdgeMailboxLifecycleListener");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c2vr.A0e;
                        FbUserSession fbUserSession = c2vr.A0f;
                        C24750yX.A0G(fbUserSession, 1);
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325690928421606L)) {
                            c2vr.A09 = new SupervisionEdgeMailboxLifecycleListener(fbUserSession, context);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c2vr.A0T = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c2vr.A0T = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x006d A[Catch: Exception -> 0x0072, all -> 0x0078, TryCatch #1 {Exception -> 0x0072, blocks: (B:43:0x0013, B:45:0x001b, B:53:0x0035, B:55:0x0052, B:57:0x0063, B:59:0x006f, B:58:0x006d, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:73:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0B(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0U == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.inboxtray.closeconnections.CloseConnectionsLoaderPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c2vr.A0f;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(66958);
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340009620017027L) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340009619951490L)) {
                            c2vr.A0A = new CloseConnectionsLoaderPluginImplementation(fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c2vr.A0U = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c2vr.A0U = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0U != C1Y5.A03;
    }

    public static boolean A0C(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0V == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.notifications.MsysNotificationHandlerPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c2vr.A0B = new MsysNotificationHandlerPluginImplementation(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0V = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0V = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0V != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0056 A[Catch: Exception -> 0x005b, all -> 0x0061, TryCatch #1 {Exception -> 0x005b, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0035, B:53:0x0048, B:55:0x0058, B:54:0x0056, B:44:0x0020, B:46:0x0026, B:48:0x002a, B:49:0x002f), top: B:69:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0D(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0W == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.pageadminnotifications.MsysPageAdminNotificationHandlerPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36323122537910164L)) {
                            c2vr.A0C = new MsysPageAdminNotificationHandlerPluginImplementation(c2vr.A0f, c2vr.A0e);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c2vr.A0W = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c2vr.A0W = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0W != C1Y5.A03;
    }

    public static boolean A0E(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0X == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.syncstate.MsysLifecycleSyncStateTrackerPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c2vr.A0D = new MsysLifecycleSyncStateTrackerPluginImplementation(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0X = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0X = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0X != C1Y5.A03;
    }

    public static boolean A0F(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0Y == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.transports.TransportTaskDispatcherPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c2vr.A0E = new TransportTaskDispatcherPluginImplementation(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0Y = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0Y = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0Y != C1Y5.A03;
    }

    public static boolean A0G(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0Z == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.lifecycle.lifecycle.userprefs.UserPrefsMsysLifecyclePluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.lifecycle.plugins.lifecycle.MsysLifecycleLifecycleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2VT.A00 != i || (bool = C2VT.A01) == null) ? C2VT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c2vr.A0F = new UserPrefsMsysLifecyclePluginImplementation(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0Z = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0Z = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0Z != C1Y5.A03;
    }

    public static boolean A0H(C2VR c2vr) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c2vr.A0a == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.msys.pushnotifications.notifications.lifecycle.MsysPushNotificationHandlerPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.msys.pushnotifications.plugins.notifications.MsysPushnotificationsNotificationsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C2VY.A00;
                        if (i2 != i || (bool = C2VY.A01) == null) {
                            if (C2VY.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.msys.pushnotifications.notifications.MsysPushnotificationsNotificationsKillSwitch");
                                try {
                                    try {
                                        C2VY.A01 = true;
                                        C2VY.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C2VY.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c2vr.A0G = new MsysPushNotificationHandlerPluginImplementation(c2vr.A0f);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0a = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c2vr.A0a = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0a != C1Y5.A03;
    }

    public static boolean A0I(C2VR c2vr) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c2vr.A0b == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.privacyframework.cmcd.messenger.cmcddbsource.cmcdperiodicdataloading.CMCDPeriodicDataUpdateImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.privacyframework.cmcd.messenger.plugins.cmcddbsource.PrivacyframeworkCmcdMessengerCmcddbsourceKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C2Vf.A00 != i || (bool = C2Vf.A01) == null) ? C2Vf.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00 && ((C1LO) C272118f.A01(69229)).A07) {
                        c2vr.A0H = new CMCDPeriodicDataUpdateImplementation(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0b = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c2vr.A0b = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0b != C1Y5.A03;
    }

    public static boolean A0J(C2VR c2vr) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c2vr.A0c == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c2vr.A0d;
            c1ye.A02("messaging.tincan.tincanoverwamsys.clearnotification.msysnotificationinboxlifecycle.MsysNotificationInboxLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c2vr.A0g.BZU("com.facebook.messaging.tincan.tincanoverwamsys.plugins.clearnotification.ClearNotificationKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C2VU.A00;
                        if (i2 != i || (bool = C2VU.A01) == null) {
                            if (C2VU.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.tincan.tincanoverwamsys.clearnotification.ClearNotificationKillSwitch");
                                try {
                                    try {
                                        C2VU.A01 = Boolean.valueOf(((C30341Nf) AbstractC272018e.A05(67523)).A0E());
                                        C2VU.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C2VU.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c2vr.A0I = new MsysNotificationInboxLifecycleImplementation(c2vr.A0f, c2vr.A0e);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c2vr.A0c = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c2vr.A0c = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c2vr.A0c != C1Y5.A03;
    }
}
