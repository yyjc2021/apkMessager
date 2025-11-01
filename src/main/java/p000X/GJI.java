package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.plugins.threadsettings.videocalling.titlebar.RtcVideoTitleBarButton;
import com.facebook.messaging.rtc.plugins.threadsettings.voip.titlebar.RtcVoipTitleBarButton;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJI {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public C1YE A06;
    public RtcVideoTitleBarButton A07;
    public RtcVoipTitleBarButton A08;
    public HRZ A09;
    public User A0A;
    public Capabilities A0B;
    public String[] A0C;
    public Object A0D;
    public Object A0E;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3 A[Catch: Exception -> 0x00b8, all -> 0x00be, TryCatch #0 {Exception -> 0x00b8, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0065, B:22:0x0076, B:25:0x0080, B:27:0x008c, B:29:0x0092, B:31:0x00b5, B:30:0x00b3, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:43:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(GJI gji) {
        boolean zA01;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gji.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gji.A06;
            String strA00 = AbstractC165597oP.A00(175);
            c1ye.A02("messaging.rtc.threadsettings.videocalling.titlebar.RtcVideoTitleBarButton");
            try {
                try {
                    C4H2 c4h2 = gji.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA01 = (GHK.A00 != i || (bool = GHK.A01) == null) ? GHK.A01(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA01 = boolBZU.booleanValue();
                    }
                    if (zA01) {
                        Context context = gji.A01;
                        ThreadKey threadKey = gji.A04;
                        Capabilities capabilities = gji.A0B;
                        ThreadSummary threadSummary = gji.A05;
                        FbUserSession fbUserSession = gji.A02;
                        C24750yX.A0G(context, 0);
                        AbstractC165637oT.A11(1, threadKey, capabilities, fbUserSession);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 68219);
                        GE9 ge9A0X = ECI.A0X(fbUserSession);
                        if (!C18N.A1X(C1CO.A08(), 36326451137502318L)) {
                            boolean z = C18N.A1X(C1CO.A08(), 36326451137567855L);
                            if (AbstractC33530Fr9.A00.A01(context, fbUserSession, threadKey, threadSummary, capabilities, true) && z && !((C5TU) c29931LmA0L.get()).A00() && ge9A0X.A03(threadKey)) {
                                User user = gji.A0A;
                                HRZ hrz = gji.A09;
                                C24750yX.A0G(hrz, 6);
                                RtcVideoTitleBarButton rtcVideoTitleBarButton = new RtcVideoTitleBarButton();
                                rtcVideoTitleBarButton.A00 = context;
                                rtcVideoTitleBarButton.A01 = fbUserSession;
                                rtcVideoTitleBarButton.A02 = threadKey;
                                rtcVideoTitleBarButton.A03 = threadSummary;
                                rtcVideoTitleBarButton.A05 = user;
                                rtcVideoTitleBarButton.A04 = hrz;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                gji.A07 = rtcVideoTitleBarButton;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            gji.A0D = obj;
                        }
                    }
                } catch (Exception e) {
                    gji.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gji.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2 A[Catch: Exception -> 0x00b7, all -> 0x00bd, TryCatch #0 {Exception -> 0x00b7, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x0065, B:22:0x0076, B:25:0x0080, B:27:0x008c, B:29:0x0092, B:31:0x00b4, B:30:0x00b2, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:43:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(GJI gji) {
        boolean zA01;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (gji.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = gji.A06;
            String strA00 = AbstractC165597oP.A00(175);
            c1ye.A02("messaging.rtc.threadsettings.voip.titlebar.RtcVoipTitleBarButton");
            try {
                try {
                    C4H2 c4h2 = gji.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA01 = (GHK.A00 != i || (bool = GHK.A01) == null) ? GHK.A01(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA01 = boolBZU.booleanValue();
                    }
                    if (zA01) {
                        Context context = gji.A01;
                        ThreadKey threadKey = gji.A04;
                        Capabilities capabilities = gji.A0B;
                        ThreadSummary threadSummary = gji.A05;
                        FbUserSession fbUserSession = gji.A02;
                        C24750yX.A0G(context, 0);
                        AbstractC165637oT.A11(1, threadKey, capabilities, fbUserSession);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 68219);
                        GE9 ge9A0X = ECI.A0X(fbUserSession);
                        if (!C18N.A1X(C1CO.A08(), 36326451137502318L)) {
                            boolean z = C18N.A1X(C1CO.A08(), 36326451137567855L);
                            if (AbstractC33530Fr9.A00.A01(context, fbUserSession, threadKey, threadSummary, capabilities, false) && z && !((C5TU) c29931LmA0L.get()).A00() && ge9A0X.A03(threadKey)) {
                                User user = gji.A0A;
                                HRZ hrz = gji.A09;
                                C24750yX.A0G(hrz, 6);
                                RtcVoipTitleBarButton rtcVoipTitleBarButton = new RtcVoipTitleBarButton();
                                rtcVoipTitleBarButton.A00 = context;
                                rtcVoipTitleBarButton.A01 = fbUserSession;
                                rtcVoipTitleBarButton.A02 = threadKey;
                                rtcVoipTitleBarButton.A03 = threadSummary;
                                rtcVoipTitleBarButton.A05 = user;
                                rtcVoipTitleBarButton.A04 = hrz;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                gji.A08 = rtcVoipTitleBarButton;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            gji.A0E = obj;
                        }
                    }
                } catch (Exception e) {
                    gji.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return gji.A0E != C1Y5.A03;
    }
}
