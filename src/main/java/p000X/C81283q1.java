package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.notify.analytics.qpl.msgnotifjourney.MSGNotifJourneyHybrid;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.3q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81283q1 implements C4JZ {
    public static boolean A00;
    public static final C81283q1 A01 = new C81283q1();
    public static final MSGNotifJourneyHybrid A02 = new MSGNotifJourneyHybrid();

    public static final void A00(String str) {
        ((C1ZH) C272118f.A01(16645)).A00("notification_instance").Bet("notif_journey_qpl", str);
    }

    @Override // p000X.C4JZ
    public boolean ArA() {
        return A00;
    }

    @Override // p000X.C4JZ
    public void Bgg(String str, String str2, String str3) {
        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            A02.logPushLevelCompletion(str, str2, str3);
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), C18M.A00(1606));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event", "push_level_complete_missing_params");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.C4JZ
    public void Bxq(String str, boolean z) {
        if (str == null || str.length() == 0) {
            A00(AbstractC10760Rg.A1D("contacts loaded from msys checkpoint received a null messageId, loadedContactsFromMsys=", z));
        } else {
            A02.contactsLoadedFromMsys(str, z);
        }
    }

    @Override // p000X.C4JZ
    public void Bzf(String str) {
        if (str == null || str.length() == 0) {
            A00("default messaging handler received notif checkpoint received a null messageId");
        } else {
            A02.defaultMessagingHandlerReceivedNotif(str);
        }
    }

    @Override // p000X.C4JZ
    public void C1K(String str) {
        if (str == null || str.length() == 0) {
            A00("dispatch notification to handler checkpoint received a null messageId");
        } else {
            A02.dispatchNotificationToHandler(str);
        }
    }

    @Override // p000X.C4JZ
    public void CHm() {
        A02.markNotPresentedClientNotificationsChanged();
    }

    @Override // p000X.C4JZ
    public void CHn(int i) {
        A02.markNotPresentedClientNotificationsQueryEnd(i);
    }

    @Override // p000X.C4JZ
    public void CHo() {
        A02.markNotPresentedClientNotificationsQueryStart();
    }

    @Override // p000X.C4JZ
    public void CHv(String str, String str2) {
        C24750yX.A0G(str2, 2);
        if (str == null || str.length() == 0) {
            A00(AbstractC10760Rg.A0Z("notification handle end received a notification with a null messageId from msys for notifId: ", str2));
        } else {
            A02.msysNotificationManagerEnd(str);
        }
    }

    @Override // p000X.C4JZ
    public void CHw(String str, String str2) {
        C24750yX.A0G(str2, 1);
        if (str == null || str.length() == 0) {
            A00(AbstractC10760Rg.A0Z("notification handle start received a notification with a null messageId from msys for notifId: ", str2));
        } else {
            A02.msysNotificationManagerStart(str);
        }
    }

    @Override // p000X.C4JZ
    public void CHx(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        A02.markMessageOutcomeDisplayed(str);
    }

    @Override // p000X.C4JZ
    public void CHy(String str, Integer num, String str2) {
        int i;
        C24750yX.A0G(num, 1);
        if (str == null || str.length() == 0) {
            return;
        }
        MSGNotifJourneyHybrid mSGNotifJourneyHybrid = A02;
        switch (num.intValue()) {
            case 0:
                i = -1;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 9;
                break;
            case 7:
                i = 10;
                break;
            case 8:
                i = 11;
                break;
            case 9:
                i = 12;
                break;
            default:
                i = 16;
                break;
        }
        mSGNotifJourneyHybrid.markMessageOutcomeDropped(str, i, str2);
    }

    @Override // p000X.C4JZ
    public void CHz(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        A02.markMessageOutcomeRevoked(str);
    }

    @Override // p000X.C4JZ
    public void CI0(String str, Integer num) {
        int i;
        C24750yX.A0G(num, 1);
        if (str == null || str.length() == 0) {
            return;
        }
        MSGNotifJourneyHybrid mSGNotifJourneyHybrid = A02;
        switch (num.intValue()) {
            case 0:
                i = -1;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            case 15:
                i = 15;
                break;
            case 16:
                i = 16;
                break;
            case 17:
                i = 17;
                break;
            case 18:
                i = 18;
                break;
            case 19:
                i = 19;
                break;
            case 20:
                i = 20;
                break;
            case 21:
                i = 21;
                break;
            case 22:
                i = 22;
                break;
            case 23:
                i = 23;
                break;
            case 24:
                i = 24;
                break;
            case 25:
                i = 25;
                break;
            case 26:
                i = 26;
                break;
            case 27:
                i = 27;
                break;
            case 28:
                i = 28;
                break;
            case 29:
                i = 29;
                break;
            case 30:
                i = 30;
                break;
            case 31:
                i = 31;
                break;
            case 32:
                i = 32;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = 33;
                break;
            case 34:
                i = 34;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = 35;
                break;
            case 36:
                i = 36;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                i = 37;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i = 38;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                i = 39;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                i = 40;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                i = 41;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i = 42;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i = 43;
                break;
            case 44:
                i = 44;
                break;
            case 45:
                i = 45;
                break;
            case 46:
                i = 46;
                break;
            case 47:
                i = 47;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i = 48;
                break;
            case 49:
                i = 49;
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                i = 50;
                break;
            case 51:
                i = 51;
                break;
            case 52:
                i = 52;
                break;
            case 53:
                i = 53;
                break;
            case 54:
                i = 54;
                break;
            case 55:
                i = 55;
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                i = 56;
                break;
            case 57:
                i = 57;
                break;
            case 58:
                i = 58;
                break;
            case 59:
                i = 63;
                break;
            case 60:
                i = 64;
                break;
            case 61:
                i = 65;
                break;
            case 62:
                i = 66;
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                i = 67;
                break;
            case 64:
                i = 68;
                break;
            case 65:
                i = 69;
                break;
            case 66:
                i = 70;
                break;
            case 67:
                i = 71;
                break;
            case 68:
                i = 72;
                break;
            case 69:
                i = 73;
                break;
            case 70:
                i = 74;
                break;
            case 71:
                i = 75;
                break;
            case 72:
                i = 76;
                break;
            case 73:
                i = 77;
                break;
            case 74:
                i = 78;
                break;
            case 75:
                i = 79;
                break;
            case 76:
                i = 80;
                break;
            case 77:
                i = 81;
                break;
            case 78:
                i = 82;
                break;
            case 79:
                i = 83;
                break;
            case 80:
                i = 84;
                break;
            case 81:
                i = 85;
                break;
            case 82:
                i = 86;
                break;
            case 83:
                i = 87;
                break;
            case 84:
                i = 88;
                break;
            case 85:
                i = 89;
                break;
            default:
                i = 90;
                break;
        }
        mSGNotifJourneyHybrid.markMessageOutcomeSuppressed(str, i);
    }

    @Override // p000X.C4JZ
    public void CI1(String str, int i) {
        if (str == null || str.length() == 0) {
            A00(AbstractC10760Rg.A0V("app layer received a notification with a null messageId from msys for render type: ", i));
        } else {
            A02.markMessageReceivedByAppLayer(str, i);
        }
    }

    @Override // p000X.C4JZ
    public void CI2(String str) {
        if (str == null || str.length() == 0) {
            A00("notification rendering end received a notification with a null messageId");
        } else {
            A02.notificationRenderingEnd(str);
        }
    }

    @Override // p000X.C4JZ
    public void CI3(String str) {
        if (str == null || str.length() == 0) {
            A00("notification rendering start received a notification with a null messageId");
        } else {
            A02.notificationRenderingStart(str);
        }
    }

    @Override // p000X.C4JZ
    public void CI6(String str) {
        if (str == null || str.length() == 0) {
            A00("notify new message async checkpoint received a null messageId");
        } else {
            A02.notifyNewMessageAsync(str);
        }
    }

    @Override // p000X.C4JZ
    public void Cba(String str) {
        if (str == null || str.length() == 0) {
            A00("translate msys to app notif end received a notification with a null messageId");
        } else {
            A02.translateMsysToAppNotifEnd(str);
        }
    }

    @Override // p000X.C4JZ
    public void Cbb(String str) {
        if (str == null || str.length() == 0) {
            A00("translate msys to app notif start received a notification with a null messageId");
        } else {
            A02.translateMsysToAppNotifStart(str);
        }
    }

    @Override // p000X.C4JZ
    public void Cyi(boolean z, String str) {
        A00(AbstractC10760Rg.A0Z(z ? "enabling" : "disabling", " the notif journey QPL logger"));
        A02.setEnabled(z, str);
    }

    @Override // p000X.C4JZ
    public void D74(Integer num, Integer num2, String str, String str2) {
        int i;
        C24750yX.A0G(num, 3);
        C24750yX.A0G(num2, 4);
        A00 = true;
        MSGNotifJourneyHybrid mSGNotifJourneyHybrid = A02;
        switch (num.intValue()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            default:
                i = 4;
                break;
        }
        mSGNotifJourneyHybrid.setup(str, str2, i, 0);
    }

    @Override // p000X.C4JZ
    public void DDd(String str, String str2) {
        A02.storeUnsentMessageIdForLogging(str, 2, str2);
    }
}
