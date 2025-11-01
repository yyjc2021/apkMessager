package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2Np */
/* loaded from: classes2.dex */
public final class C51042Np {
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public static final C28061Ce A07;
    public final C0M4 A00 = C271818c.A00(131079);

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A00.A06("mqtt/");
        A05 = c28051Cd;
        C28051Cd c28051Cd2 = (C28051Cd) AbstractC28041Cc.A05.A06("mqtt/");
        A06 = c28051Cd2;
        A07 = AbstractC28041Cc.A0C.A06("mqtt/");
        A04 = (C28051Cd) c28051Cd2.A06("mqtt_data_restriction_history");
        A03 = (C28051Cd) c28051Cd.A06("config_server");
        C28051Cd c28051Cd3 = AbstractC28041Cc.A04;
        A02 = (C28051Cd) c28051Cd3.A06("fbns/").A06("token");
        A01 = (C28051Cd) c28051Cd3.A06("fbns_lite/").A06("token");
    }

    @NeverInline
    public C51042Np() {
    }

    public C28051Cd A00() {
        return ((C29051Hk) this.A00.get()).A04(AbstractC28041Cc.A0B, "settings/mqtt/mqtt_connect_hash");
    }
}
