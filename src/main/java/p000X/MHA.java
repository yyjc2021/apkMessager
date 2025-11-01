package p000X;

/* loaded from: classes9.dex */
public enum MHA {
    AUTO_IDENTIFICATION_WITH_DEVICE_EMAIL("auto_idenfitication_with_device_email"),
    SSO_LIKE_OAUTH("sso_like_oauth"),
    LOGIN_WITH_GOOGLE_CONFIRMATION("login_with_google_confirmation");

    public final String mFlowType;

    MHA(String str) {
        this.mFlowType = str;
    }
}
