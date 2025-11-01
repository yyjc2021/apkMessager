package com.facebook.zero.common.zerobalance;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes3.dex */
public class ZeroBalanceConfigsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new ZeroBalanceConfigsSerializer(), ZeroBalanceConfigs.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        ZeroBalanceConfigs zeroBalanceConfigs = (ZeroBalanceConfigs) obj;
        if (zeroBalanceConfigs == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "title", zeroBalanceConfigs.mTitle);
        AbstractC39481nm.A0E(c4mk, "dialog_message", zeroBalanceConfigs.mDialogMessage);
        AbstractC39481nm.A0E(c4mk, "confirm_button", zeroBalanceConfigs.mConfirmButton);
        AbstractC39481nm.A0E(c4mk, "reject_button", zeroBalanceConfigs.mRejectButton);
        AbstractC39481nm.A0E(c4mk, "zb_ping_url", zeroBalanceConfigs.mZbPingURL);
        AbstractC39481nm.A0E(c4mk, "success_message", zeroBalanceConfigs.mSuccessMessage);
        AbstractC39481nm.A0E(c4mk, "failure_message", zeroBalanceConfigs.mFailureMessage);
        AbstractC39481nm.A0E(c4mk, "notification_title", zeroBalanceConfigs.mNotificationTitle);
        AbstractC39481nm.A0E(c4mk, "notification_content", zeroBalanceConfigs.mNotificationContent);
        AbstractC39481nm.A0E(c4mk, "zb_ping_free_pixel", zeroBalanceConfigs.mZbPingFreePixel);
        AbstractC39481nm.A0E(c4mk, "encrypted_uid", zeroBalanceConfigs.mEncryptedUid);
        AbstractC39481nm.A0E(c4mk, "carrier_signal_ping", zeroBalanceConfigs.mCarrierSignalPing);
        AbstractC39481nm.A0E(c4mk, "portal_url", zeroBalanceConfigs.mPortalUrl);
        AbstractC39481nm.A0E(c4mk, "portal_landing_url", zeroBalanceConfigs.mPortalLandingUrl);
        AbstractC39481nm.A0E(c4mk, "portal_host", zeroBalanceConfigs.mPortalHost);
        int i = zeroBalanceConfigs.mZbDialogInterval;
        c4mk.A16("zb_dialog_interval");
        c4mk.A0q(i);
        int i2 = zeroBalanceConfigs.mZbOptoutInterval;
        c4mk.A16("zb_optout_interval");
        c4mk.A0q(i2);
        int i3 = zeroBalanceConfigs.mZbTimedFreeFBInterval;
        c4mk.A16("zb_timed_freefb_interval");
        c4mk.A0q(i3);
        int i4 = zeroBalanceConfigs.mZbDisableInterval;
        c4mk.A16("zb_disable_interval");
        c4mk.A0q(i4);
        boolean z = zeroBalanceConfigs.mUseLogo;
        c4mk.A16("use_logo");
        c4mk.A1D(z);
        boolean z2 = zeroBalanceConfigs.mShowNotification;
        c4mk.A16("show_notification");
        c4mk.A1D(z2);
        AbstractC39481nm.A0E(c4mk, "zb_timeout_external_url", zeroBalanceConfigs.mZbTimeoutExternalUrl);
        AbstractC39481nm.A0E(c4mk, "zb_redirect_external_url", zeroBalanceConfigs.mZbRedirectExternalUrl);
        c4mk.A0j();
    }
}
