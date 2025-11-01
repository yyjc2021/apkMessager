package com.facebook.zero.common.zerobalance;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@AutoGenJsonSerializer
@JsonDeserialize(using = ZeroBalanceConfigsDeserializer.class)
@JsonSerialize(using = ZeroBalanceConfigsSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes3.dex */
public class ZeroBalanceConfigs {

    @JsonProperty("title")
    public String mTitle = "";

    @JsonProperty("dialog_message")
    public String mDialogMessage = "";

    @JsonProperty("confirm_button")
    public String mConfirmButton = "";

    @JsonProperty("reject_button")
    public String mRejectButton = "";

    @JsonProperty("zb_ping_url")
    public String mZbPingURL = "";

    @JsonProperty("success_message")
    public String mSuccessMessage = "";

    @JsonProperty("failure_message")
    public String mFailureMessage = "";

    @JsonProperty("notification_title")
    public String mNotificationTitle = "";

    @JsonProperty("notification_content")
    public String mNotificationContent = "";

    @JsonProperty("zb_ping_free_pixel")
    public String mZbPingFreePixel = "";

    @JsonProperty("encrypted_uid")
    public String mEncryptedUid = "";

    @JsonProperty("carrier_signal_ping")
    public String mCarrierSignalPing = "";

    @JsonProperty("portal_url")
    public String mPortalUrl = "";

    @JsonProperty("portal_landing_url")
    public String mPortalLandingUrl = "";

    @JsonProperty("portal_host")
    public String mPortalHost = "";

    @JsonProperty("zb_dialog_interval")
    public int mZbDialogInterval = 0;

    @JsonProperty("zb_optout_interval")
    public int mZbOptoutInterval = 0;

    @JsonProperty("zb_timed_freefb_interval")
    public int mZbTimedFreeFBInterval = 0;

    @JsonProperty("zb_disable_interval")
    public int mZbDisableInterval = 0;

    @JsonProperty("use_logo")
    public boolean mUseLogo = false;

    @JsonProperty("show_notification")
    public boolean mShowNotification = false;

    @JsonProperty("zb_timeout_external_url")
    public String mZbTimeoutExternalUrl = "";

    @JsonProperty("zb_redirect_external_url")
    public String mZbRedirectExternalUrl = "";
}
