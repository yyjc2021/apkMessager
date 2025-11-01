package com.facebook.zero.common.zerobalance;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;

/* loaded from: classes3.dex */
public class ZeroBalanceConfigsDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ZeroBalanceConfigsDeserializer() {
        this.A00 = ZeroBalanceConfigs.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0A;
        synchronized (ZeroBalanceConfigsDeserializer.class) {
            Map map = A00;
            try {
                if (map != null) {
                    fbJsonFieldA0A = (FbJsonField) map.get(str);
                    if (fbJsonFieldA0A == null) {
                    }
                    return fbJsonFieldA0A;
                }
                A00 = AnonymousClass001.A0w();
                switch (str.hashCode()) {
                    case -1898336686:
                        if (str.equals("failure_message")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mFailureMessage");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1823894361:
                        if (str.equals("zb_redirect_external_url")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mZbRedirectExternalUrl");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1817887262:
                        if (str.equals("carrier_signal_ping")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mCarrierSignalPing");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1609720123:
                        if (str.equals("zb_dialog_interval")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mZbDialogInterval");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1484951036:
                        if (str.equals("notification_title")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mNotificationTitle");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -1447218229:
                        if (str.equals("success_message")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mSuccessMessage");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -989875760:
                        if (str.equals("zb_timeout_external_url")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mZbTimeoutExternalUrl");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -332810039:
                        if (str.equals("zb_ping_free_pixel")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mZbPingFreePixel");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -283306653:
                        if (str.equals("use_logo")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mUseLogo");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -245659237:
                        if (str.equals("portal_host")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mPortalHost");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -161305771:
                        if (str.equals("encrypted_uid")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mEncryptedUid");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -63267811:
                        if (str.equals("zb_timed_freefb_interval")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mZbTimedFreeFBInterval");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case -18075694:
                        if (str.equals("reject_button")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mRejectButton");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 110371416:
                        if (str.equals("title")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mTitle");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 269182748:
                        if (str.equals("portal_url")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mPortalUrl");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 570874896:
                        if (str.equals("dialog_message")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mDialogMessage");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 668214673:
                        if (str.equals("confirm_button")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mConfirmButton");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1149978917:
                        if (str.equals("notification_content")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mNotificationContent");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1261453427:
                        if (str.equals("zb_disable_interval")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mZbDisableInterval");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1354756084:
                        if (str.equals("portal_landing_url")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mPortalLandingUrl");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1500581298:
                        if (str.equals("zb_optout_interval")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mZbOptoutInterval");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 1694440537:
                        if (str.equals("zb_ping_url")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mZbPingURL");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    case 2045156077:
                        if (str.equals("show_notification")) {
                            fbJsonFieldA0A = C18Q.A0A(ZeroBalanceConfigs.class, "mShowNotification");
                            A00.put(str, fbJsonFieldA0A);
                            return fbJsonFieldA0A;
                        }
                        return null;
                    default:
                        return null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
    }
}
