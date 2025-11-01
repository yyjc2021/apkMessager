package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52208Pfx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52208Pfx[] A01;
    public static final EnumC52208Pfx A02;
    public static final EnumC52208Pfx A03;
    public static final EnumC52208Pfx A04;
    public static final EnumC52208Pfx A05;
    public static final EnumC52208Pfx A06;
    public static final EnumC52208Pfx A07;
    public static final EnumC52208Pfx A08;
    public static final EnumC52208Pfx A09;
    public static final EnumC52208Pfx A0A;
    public final int error;
    public final String message;

    static {
        EnumC52208Pfx enumC52208Pfx = new EnumC52208Pfx(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0, "Unknown error");
        A09 = enumC52208Pfx;
        EnumC52208Pfx enumC52208Pfx2 = new EnumC52208Pfx("DEVICE_NOT_SECURED_OVER_BLE", 1, 1, "Device needs to be secured over BLE first");
        A05 = enumC52208Pfx2;
        EnumC52208Pfx enumC52208Pfx3 = new EnumC52208Pfx("UNSUPPORTED_TRANSPORT_TYPE", 2, 2, "Transport type not supported");
        A0A = enumC52208Pfx3;
        EnumC52208Pfx enumC52208Pfx4 = new EnumC52208Pfx("DEVICE_NOT_CONNECTED_OVER_BLE", 3, 3, "Device needs to be connected over BLE first");
        A04 = enumC52208Pfx4;
        EnumC52208Pfx enumC52208Pfx5 = new EnumC52208Pfx("FAILED_TO_CONNECT_SOCKET", 4, 4, "Failed to connect to socket");
        A06 = enumC52208Pfx5;
        EnumC52208Pfx enumC52208Pfx6 = new EnumC52208Pfx("BLUETOOTH_NOT_ENABLED", 5, 5, "Bluetooth not enabled");
        A02 = enumC52208Pfx6;
        EnumC52208Pfx enumC52208Pfx7 = new EnumC52208Pfx("FAILED_TO_SWITCH_TO_BTC", 6, 6, "Failed to switch to BTC link");
        A07 = enumC52208Pfx7;
        EnumC52208Pfx enumC52208Pfx8 = new EnumC52208Pfx("FAILED_TO_SWITCH_TO_WIFI", 7, 7, "Failed to switch to WiFi link");
        A08 = enumC52208Pfx8;
        EnumC52208Pfx enumC52208Pfx9 = new EnumC52208Pfx("DEVICE_NOT_CONNECTED", 8, 8, "Device not connected to MWA");
        A03 = enumC52208Pfx9;
        EnumC52208Pfx[] enumC52208PfxArr = {enumC52208Pfx, enumC52208Pfx2, enumC52208Pfx3, enumC52208Pfx4, enumC52208Pfx5, enumC52208Pfx6, enumC52208Pfx7, enumC52208Pfx8, enumC52208Pfx9};
        A01 = enumC52208PfxArr;
        A00 = AbstractC269016z.A00(enumC52208PfxArr);
    }

    public EnumC52208Pfx(String str, int i, int i2, String str2) {
        this.error = i2;
        this.message = str2;
    }

    public static EnumC52208Pfx valueOf(String str) {
        return (EnumC52208Pfx) Enum.valueOf(EnumC52208Pfx.class, str);
    }

    public static EnumC52208Pfx[] values() {
        return (EnumC52208Pfx[]) A01.clone();
    }
}
