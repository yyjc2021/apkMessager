package p000X;

import java.util.UUID;

/* renamed from: X.Jqx */
/* loaded from: classes8.dex */
public final class C41877Jqx {
    public InterfaceC12540aG A00;
    public UUID A01;

    public static void A00(EnumC40071Izl enumC40071Izl, C41877Jqx c41877Jqx, Integer num, String str, UUID uuid, int i, long j) {
        C62112rg c62112rgA0A = C18O.A0A(c41877Jqx.A00, "acdc_app_analytics");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC40071Izl, "event");
            c62112rgA0A.A7f("app_session_uuid", c41877Jqx.A01.toString());
            c62112rgA0A.A6X("timestamp_ms", Long.valueOf(j));
            c62112rgA0A.A7f("wearable_device_uuid", uuid.toString());
            c62112rgA0A.A6X("device_product_identifier", C18N.A0l(i));
            c62112rgA0A.A6X(AbstractC76793hO.A00(16), num != null ? C18O.A0b(num) : null);
            c62112rgA0A.A7f("result_message", str);
            c62112rgA0A.Beo();
        }
    }

    public static void A01(EnumC40071Izl enumC40071Izl, C41877Jqx c41877Jqx, Integer num, String str, UUID uuid, UUID uuid2, int i, int i2, long j) {
        C62112rg c62112rgA0A = C18O.A0A(c41877Jqx.A00, "acdc_app_analytics");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC40071Izl, "event");
            c62112rgA0A.A7f("app_session_uuid", c41877Jqx.A01.toString());
            c62112rgA0A.A6X("timestamp_ms", Long.valueOf(j));
            c62112rgA0A.A7f("wearable_device_uuid", uuid.toString());
            c62112rgA0A.A7f("link_session_uuid", uuid2.toString());
            c62112rgA0A.A6X("device_product_identifier", C18N.A0l(i));
            c62112rgA0A.A5q(i2 != 0 ? i2 != 1 ? i2 != 2 ? null : EnumC40054IzU.WIFI : EnumC40054IzU.BTC : EnumC40054IzU.BLE, "transport");
            c62112rgA0A.A6X(AbstractC76793hO.A00(16), num != null ? C18O.A0b(num) : null);
            c62112rgA0A.A7f("result_message", str);
            c62112rgA0A.Beo();
        }
    }

    public static void A02(EnumC40071Izl enumC40071Izl, C41877Jqx c41877Jqx, UUID uuid, UUID uuid2, int i, int i2, long j) {
        A01(enumC40071Izl, c41877Jqx, null, null, uuid, uuid2, i, i2, j);
    }

    public void A03(C23917BQu c23917BQu) {
        EnumC40071Izl enumC40071Izl = EnumC40071Izl.START;
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "acdc_app_analytics");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC40071Izl, "event");
            c62112rgA0A.A7f("app_session_uuid", this.A01.toString());
            c62112rgA0A.A6X("timestamp_ms", Long.valueOf(c23917BQu.A00));
            c62112rgA0A.Beo();
        }
    }
}
