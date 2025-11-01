package p000X;

/* renamed from: X.125, reason: invalid class name */
/* loaded from: classes.dex */
public enum AnonymousClass125 implements InterfaceC256211y {
    ServiceName(0),
    ClientCoreName(1),
    NotificationStoreName(2),
    Country(3),
    NetworkType(4),
    NetworkSubtype(5),
    ConnectionQuality(6),
    AppState(7),
    ScreenState(8),
    YearClass(9),
    MqttGKs(10),
    MqttQEs(11),
    MqttFlags(12),
    IsEmployee(13),
    ValidCompatibleApps(14),
    EnabledCompatibleApps(15),
    RegisteredApps(16);

    public final String mJsonKey;
    public final Class mType = String.class;

    AnonymousClass125(int i) {
        this.mJsonKey = str;
    }

    @Override // p000X.InterfaceC256211y
    public String Av1() {
        return this.mJsonKey;
    }

    @Override // p000X.InterfaceC256211y
    public Class BMp() {
        return this.mType;
    }
}
