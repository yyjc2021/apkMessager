package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import java.util.concurrent.TimeUnit;

/* renamed from: X.EKs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30385EKs {
    public final int A01;
    public final QuickPerformanceLogger A03;
    public short A00 = 2;
    public final long A02 = AbstractC08010Dg.A01.A09(-3600000, 3600000);

    public AbstractC30385EKs(QuickPerformanceLogger quickPerformanceLogger, int i) {
        this.A01 = i;
        this.A03 = quickPerformanceLogger;
    }

    public static final QuickPerformanceLogger A00(AbstractC30385EKs abstractC30385EKs) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323603574182239L)) {
            return abstractC30385EKs.A03;
        }
        return null;
    }

    public static final void A01(AbstractC30385EKs abstractC30385EKs, short s) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(abstractC30385EKs);
        if (quickPerformanceLoggerA00 != null) {
            quickPerformanceLoggerA00.markerEnd(884869075, abstractC30385EKs.A01, s, quickPerformanceLoggerA00.currentMonotonicTimestamp() + abstractC30385EKs.A02, TimeUnit.MILLISECONDS);
        }
    }

    public final void A02() {
        boolean z;
        String str;
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        if (quickPerformanceLoggerA00 != null) {
            quickPerformanceLoggerA00.markerStartWithCancelPolicy(884869075, false, this.A01, quickPerformanceLoggerA00.currentMonotonicTimestamp() + this.A02, TimeUnit.MILLISECONDS);
        }
        C30384EKr c30384EKr = (C30384EKr) this;
        c30384EKr.A03(AbstractC30386EKt.A00(C0RG.A1G), AbstractC066106z.A00().toString());
        c30384EKr.A03(AbstractC30386EKt.A00(C0RG.A0Y), EKv.A00(c30384EKr.A01));
        String strA00 = AbstractC30386EKt.A00(C0RG.A0u);
        C32724Fa9 c32724Fa9 = c30384EKr.A00;
        boolean z2 = c32724Fa9.A03;
        QuickPerformanceLogger quickPerformanceLoggerA002 = A00(c30384EKr);
        if (quickPerformanceLoggerA002 != null) {
            quickPerformanceLoggerA002.markerAnnotate(884869075, ((AbstractC30385EKs) c30384EKr).A01, strA00, z2);
        }
        c30384EKr.A03(AbstractC30386EKt.A00(C0RG.A03), c32724Fa9.A02);
        c30384EKr.A03(AbstractC30386EKt.A00(C0RG.A00), c32724Fa9.A01);
        Integer num = c32724Fa9.A00;
        String strA002 = AbstractC30386EKt.A00(C0RG.A15);
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 29:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                z = false;
                break;
            case 6:
            case 7:
            case 10:
            case 18:
            case 19:
            case 20:
            case 27:
            case 28:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            default:
                z = true;
                break;
        }
        QuickPerformanceLogger quickPerformanceLoggerA003 = A00(c30384EKr);
        if (quickPerformanceLoggerA003 != null) {
            quickPerformanceLoggerA003.markerAnnotate(884869075, ((AbstractC30385EKs) c30384EKr).A01, strA002, z);
        }
        String strA003 = AbstractC30386EKt.A00(C0RG.A02);
        switch (iIntValue) {
            case 1:
                str = "CallEngineDispatch";
                break;
            case 2:
                str = "CallEngineState";
                break;
            case 3:
                str = "CallState";
                break;
            case 4:
                str = "DEPRECATED_CheckStateEnableStella";
                break;
            case 5:
                str = "ContactChangeEvent";
                break;
            case 6:
                str = "EndCall";
                break;
            case 7:
                str = "DeclineCall";
                break;
            case 8:
                str = "FetchContacts";
                break;
            case 9:
                str = "FetchGroupThreads";
                break;
            case 10:
                str = "FetchLogs";
                break;
            case 11:
                str = "FetchMessageAudio";
                break;
            case 12:
                str = "FetchMessageImage";
                break;
            case 13:
                str = "FetchUnreadMessage";
                break;
            case 14:
                str = "GetCallHistory";
                break;
            case 15:
                str = "GetCallState";
                break;
            case 16:
                str = "GetRequestToken";
                break;
            case 17:
                str = "GroupThreadsChangeEvent";
                break;
            case 18:
                str = "Inbox";
                break;
            case 19:
                str = "IncomingCall";
                break;
            case 20:
                str = "IncomingMessage";
                break;
            case 21:
                str = "LoadMessages";
                break;
            case 22:
                str = "LoadThreads";
                break;
            case 23:
                str = "LogCallEventData";
                break;
            case 24:
                str = "MarkRead";
                break;
            case 25:
                str = "MarkPlayed";
                break;
            case 26:
                str = "MissedCall";
                break;
            case 27:
                str = "OptInOut";
                break;
            case 28:
                str = "OptOut";
                break;
            case 29:
                str = "PlayVoiceMessage";
                break;
            case 30:
                str = "PendingImports";
                break;
            case 31:
                str = "RevokeMessage";
                break;
            case 32:
                str = "SendMessage";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                str = "SendVoiceMessage";
                break;
            case 34:
                str = "ShareMedia";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                str = "ShareMediaFeed";
                break;
            case 36:
                str = "ShareMediaReel";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                str = "ShareMediaStory";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                str = "StartCall";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                str = "StopVoiceMessage";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                str = "ConnectedUserActive";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                str = "Unknown";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                str = "FetchPendingMedia";
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                str = "ImportMediaItem";
                break;
            case 44:
                str = "MediaItemImportStatus";
                break;
            case 45:
                str = "FetchProviderLinkingStatus";
                break;
            case 46:
                str = "DeviceConnectionState";
                break;
            case 47:
                str = "IgdMessageSent";
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                str = "FetchPaymentCapabilities";
                break;
            case 49:
                str = "SendPayment";
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                str = "StartUpiLiteOnboarding";
                break;
            case 51:
                str = "PSIMessageSearch";
                break;
            case 52:
                str = "StartSharingLocation";
                break;
            case 53:
                str = "StopSharingLocation";
                break;
            case 54:
                str = "ShareCurrentPinnedLocation";
                break;
            case 55:
                str = "UnlinkDevice";
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                str = "SyncDevices";
                break;
            case 57:
                str = "SubscribeToNotifications";
                break;
            case 58:
                str = "GetNotificationSubscribeStatus";
                break;
            default:
                str = "AnswerCall";
                break;
        }
        c30384EKr.A03(strA003, str);
        c30384EKr.A03(AbstractC30386EKt.A00(C0RG.A04), c30384EKr.A02);
    }

    public final void A03(String str, String str2) {
        QuickPerformanceLogger quickPerformanceLoggerA00;
        if (str2 == null || (quickPerformanceLoggerA00 = A00(this)) == null) {
            return;
        }
        quickPerformanceLoggerA00.markerAnnotate(884869075, this.A01, str, str2);
    }
}
