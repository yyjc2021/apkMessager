package p000X;

/* loaded from: classes9.dex */
public enum MHV {
    LOGIN_DEVICE_TYPE_MOBILE_BROWSER("login_device_mobile_browser"),
    LOGIN_DEVICE_TYPE_DESKTOP_BROWSER("login_device_desktop_browser"),
    LOGIN_DEVICE_TYPE_MOBILE_APP("login_device_mobile_app"),
    LOGIN_DEVICE_TYPE_APPLICATION("login_device_application"),
    LOGIN_DEVICE_TYPE_CHAT_CLIENT("login_device_chat_client"),
    /* JADX INFO: Fake field, exist only in values array */
    LOGIN_DEVICE_TYPE_UNKNOWN("login_device_unknown");

    public final String mDeviceType;

    MHV(String str) {
        this.mDeviceType = str;
    }
}
