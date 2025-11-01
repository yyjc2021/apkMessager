package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pg1 {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ Pg1[] A02;
    public static final Pg1 A03;
    public static final Pg1 A04;
    public static final Pg1 A05;
    public static final Pg1 A06;
    public static final Pg1 A07;
    public static final Pg1 A08;
    public static final Pg1 A09;
    public static final Pg1 A0A;
    public static final Pg1 A0B;
    public static final Pg1 A0C;
    public static final Pg1 A0D;
    public static final Pg1 A0E;
    public static final Pg1 A0F;
    public static final Pg1 A0G;
    public static final Pg1 A0H;
    public final int error;
    public final String message;

    static {
        Pg1 pg1 = new Pg1(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0, "Unknown error");
        A0A = pg1;
        Pg1 pg12 = new Pg1("NO_DEVICE_IDENTITY_KEYS", 1, 1, "Missing device public keys");
        A08 = pg12;
        Pg1 pg13 = new Pg1("DEVICE_IDENTITY_KEYS_MISMATCH", 2, 2, "service UUID from linking app does not match the registered UUID");
        A04 = pg13;
        Pg1 pg14 = new Pg1("RESOURCE_BUSY", 3, 3, "Requested resource is busy");
        A09 = pg14;
        Pg1 pg15 = new Pg1("BTC_ADDRESS_RETRIEVAL_FAIL", 4, 4, "Failed to get btcAddress for any paired device");
        A03 = pg15;
        Pg1 pg16 = new Pg1("WIFI_ADDRESS_RETRIEVAL_FAIL", 5, 5, "Failed to get IP address for any paired device");
        A0C = pg16;
        Pg1 pg17 = new Pg1("WIFI_DISABLED", 6, 6, "WiFi is disabled");
        A0E = pg17;
        Pg1 pg18 = new Pg1("WIFI_DIRECT_GROUP_FAIL", 7, 7, "Failed to create WiFi Direct group");
        A0D = pg18;
        Pg1 pg19 = new Pg1("WIFI_LOCATION_PERMISSIONS_DISABLED", 8, 8, "Location permissions are not granted for MWA");
        A0F = pg19;
        Pg1 pg110 = new Pg1("WIFI_LOCATION_SERVICE_DISABLED", 9, 9, "Location service is not enabled on the phone");
        A0G = pg110;
        Pg1 pg111 = new Pg1("WIFI_NEARBY_DEVICES_PERMISSIONS_DISABLED", 10, 10, "NEARBY_DEVICES permission is not granted for MWA");
        A0H = pg111;
        Pg1 pg112 = new Pg1("HOTSPOT_ENABLED", 11, 11, "Failed to create WiFi Direct group as hotspot is enabled");
        A05 = pg112;
        Pg1 pg113 = new Pg1("VPN_ENABLED", 12, 12, "Failed to create WiFi Direct group as VPN is enabled");
        A0B = pg113;
        Pg1 pg114 = new Pg1("MWA_VERSION_TOO_OLD", 13, 13, "MWA version is too old");
        A07 = pg114;
        Pg1 pg115 = new Pg1("MWA_SERVICE_DISCONNECTED", 14, 14, "MWA service is disconnected");
        A06 = pg115;
        Pg1[] pg1Arr = {pg1, pg12, pg13, pg14, pg15, pg16, pg17, pg18, pg19, pg110, pg111, pg112, pg113, pg114, pg115};
        A02 = pg1Arr;
        A01 = AbstractC269016z.A00(pg1Arr);
        C0GK c0gk = new C0GK();
        for (Pg1 pg116 : values()) {
            c0gk.put(Integer.valueOf(pg116.error), pg116);
        }
        A00 = c0gk.A06();
    }

    public Pg1(String str, int i, int i2, String str2) {
        this.error = i2;
        this.message = str2;
    }

    public static Pg1 valueOf(String str) {
        return (Pg1) Enum.valueOf(Pg1.class, str);
    }

    public static Pg1[] values() {
        return (Pg1[]) A02.clone();
    }
}
