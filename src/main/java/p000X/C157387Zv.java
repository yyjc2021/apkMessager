package p000X;

import com.facebook.notifications.constants.push.NotificationType;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

@Deprecated(message = "Please implement NotificationPushDataHandlerInterfaceSpec instead")
/* renamed from: X.7Zv */
/* loaded from: classes4.dex */
public final class C157387Zv {
    public static final InterfaceC162447ik A00(String str) {
        int i;
        int i2;
        Object objA01;
        EnumEntries enumEntries = NotificationType.A01;
        NotificationType notificationTypeA00 = AbstractC126305wv.A00(str != null ? AbstractC93754aD.A0t(str) : null);
        if (notificationTypeA00 != NotificationType.A55) {
            if (notificationTypeA00 == NotificationType.A4D) {
                i = 82904;
            } else if (notificationTypeA00 == NotificationType.A4e) {
                i = 98720;
            } else if (notificationTypeA00 == NotificationType.A3N) {
                i = 98739;
            } else if (notificationTypeA00 == NotificationType.A4S || notificationTypeA00 == NotificationType.A4T) {
                i = 100666;
            } else if (notificationTypeA00 == NotificationType.A3b) {
                i2 = 100473;
            } else if (notificationTypeA00 == NotificationType.A4q) {
                i = 98736;
            } else if (notificationTypeA00 == NotificationType.A5B || notificationTypeA00 == NotificationType.A5A || notificationTypeA00 == NotificationType.A5C || notificationTypeA00 == NotificationType.A5D || notificationTypeA00 == NotificationType.A5E) {
                i = 98743;
            } else if (notificationTypeA00 == NotificationType.A56 || notificationTypeA00 == NotificationType.A64) {
                i = 100337;
            } else if (notificationTypeA00 == NotificationType.A4s || notificationTypeA00 == NotificationType.A4r || notificationTypeA00 == NotificationType.A0o || notificationTypeA00 == NotificationType.A4t || notificationTypeA00 == NotificationType.A0n) {
                i = 100336;
            } else if (notificationTypeA00 == NotificationType.A4u) {
                i = 100338;
            } else if (notificationTypeA00 == NotificationType.A4E) {
                i = 82903;
            } else if (notificationTypeA00 == NotificationType.A4P) {
                i2 = 100142;
            } else if (notificationTypeA00 == NotificationType.A67) {
                i = 98733;
            } else if (notificationTypeA00 == NotificationType.A3X) {
                i = 98737;
            } else if (notificationTypeA00 == NotificationType.A4R) {
                i = 98790;
            } else {
                if (notificationTypeA00 != NotificationType.A3A) {
                    if (notificationTypeA00 == NotificationType.A4b) {
                        objA01 = C272118f.A01(100637);
                    } else if (notificationTypeA00 == NotificationType.A4a) {
                        objA01 = C272118f.A01(100638);
                    } else if (notificationTypeA00 == NotificationType.A35) {
                        i2 = 100144;
                    } else {
                        boolean zA15 = AbstractC12100Xa.A15(AbstractC156677Wb.A01, notificationTypeA00);
                        i2 = 100474;
                        if (zA15) {
                            i2 = 100143;
                        }
                    }
                    return (InterfaceC162447ik) objA01;
                }
                i = 98748;
            }
            objA01 = AbstractC93754aD.A0l(i);
            return (InterfaceC162447ik) objA01;
        }
        i2 = 100112;
        objA01 = AbstractC272018e.A05(i2);
        return (InterfaceC162447ik) objA01;
    }
}
