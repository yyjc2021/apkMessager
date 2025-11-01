package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39930IxD {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC39930IxD[] A02;
    public static final EnumC39930IxD A03;
    public static final EnumC39930IxD A04;
    public static final EnumC39930IxD A05;
    public static final EnumC39930IxD A06;
    public static final EnumC39930IxD A07;
    public static final EnumC39930IxD A08;
    public static final EnumC39930IxD A09;
    public static final EnumC39930IxD A0A;
    public static final EnumC39930IxD A0B;
    public static final EnumC39930IxD A0C;
    public static final EnumC39930IxD A0D;
    public static final EnumC39930IxD A0E;
    public static final EnumC39930IxD A0F;
    public static final EnumC39930IxD A0G;
    public static final EnumC39930IxD A0H;
    public static final EnumC39930IxD A0I;
    public static final EnumC39930IxD A0J;
    public static final EnumC39930IxD A0K;
    public final int errorCode;
    public final String message;

    static {
        EnumC39930IxD enumC39930IxD = new EnumC39930IxD("GENERIC_FAILURE", 0, 0, "Generic failure");
        A0B = enumC39930IxD;
        EnumC39930IxD enumC39930IxD2 = new EnumC39930IxD("WIFI_CONNECTION_FAILED", 1, 1, "WiFi connection failed");
        A0G = enumC39930IxD2;
        EnumC39930IxD enumC39930IxD3 = new EnumC39930IxD("WIFI_CONNECTION_INTERRUPTED", 2, 2, "WiFi connection interrupted");
        A0H = enumC39930IxD3;
        EnumC39930IxD enumC39930IxD4 = new EnumC39930IxD("WIFI_LEASE_NOT_FOUND", 3, 3, "WiFi lease not found");
        A0K = enumC39930IxD4;
        EnumC39930IxD enumC39930IxD5 = new EnumC39930IxD("DEVICE_IDENTIFIER_NOT_FOUND", 4, 4, "Device for device identifier not found");
        A08 = enumC39930IxD5;
        EnumC39930IxD enumC39930IxD6 = new EnumC39930IxD("WIFI_LEASE_NOT_ACQUIRED", 5, 5, "WiFi lease not acquired");
        A0J = enumC39930IxD6;
        EnumC39930IxD enumC39930IxD7 = new EnumC39930IxD("WIFI_LEASE_DISPOSED", 6, 6, "WiFi lease disposed in companion app");
        A0I = enumC39930IxD7;
        EnumC39930IxD enumC39930IxD8 = new EnumC39930IxD("FAILED_TO_BIND_TO_MWA_ACDC_SERVICE", 7, 7, "Failed to bind from the 3P app to MWA's ACDC Service");
        A09 = enumC39930IxD8;
        EnumC39930IxD enumC39930IxD9 = new EnumC39930IxD("SECURITY_EXCEPTION_UPON_BINDING_TO_MWA_ACDC_SERVICE", 8, 8, "Failed to bind from the 3P app to MWA's ACDC Service due to a SecurityException");
        A0F = enumC39930IxD9;
        EnumC39930IxD enumC39930IxD10 = new EnumC39930IxD("DEAD_OBJECT_EXCEPTION_UPON_BINDING_TO_MWA_ACDC_SERVICE", 9, 9, "Failed to bind from the 3P App to MWA's ACDC Service due to a DeadObjectException");
        A07 = enumC39930IxD10;
        EnumC39930IxD enumC39930IxD11 = new EnumC39930IxD("GENERIC_EXCEPTION_UPON_BINDING_TO_MWA_ACDC_SERVICE", 10, 10, "Failed to bind from the 3P App to MWA's ACDC Service due to a generic Exception");
        A0A = enumC39930IxD11;
        EnumC39930IxD enumC39930IxD12 = new EnumC39930IxD("BTC_LEASE_NOT_FOUND", 11, 12, "BTC lease not found");
        A06 = enumC39930IxD12;
        EnumC39930IxD enumC39930IxD13 = new EnumC39930IxD("APP_PACKAGE_NAME_NOT_FOUND", 12, 13, "App package name not found in ACDCApp");
        A05 = enumC39930IxD13;
        EnumC39930IxD enumC39930IxD14 = new EnumC39930IxD("SDK_VERSION_NOT_ALLOWED_TO_USE_WIFI", 13, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, "Current ACDC SDK version is not allowed to use WiFi");
        A0D = enumC39930IxD14;
        EnumC39930IxD enumC39930IxD15 = new EnumC39930IxD("LINKING_APP_PACKAGE_NAME_MISSING", 14, 1001, "Linking app package name missing");
        A0C = enumC39930IxD15;
        EnumC39930IxD enumC39930IxD16 = new EnumC39930IxD("APP_NOT_ALLOWED_TO_USE_WIFI_DIRECT", 15, 1002, "3P app not allowed to use Wi-Fi Direct");
        A04 = enumC39930IxD16;
        EnumC39930IxD enumC39930IxD17 = new EnumC39930IxD("APP_NOT_ALLOWED_TO_USE_BTC", 16, 1004, "3P app not allowed to use BTC");
        A03 = enumC39930IxD17;
        EnumC39930IxD enumC39930IxD18 = new EnumC39930IxD("SDK_VERSION_TOO_LOW_FOR_BTC", 17, 2000, "Current ACDC SDK version is too low to use BTC coordinated by MWA");
        A0E = enumC39930IxD18;
        EnumC39930IxD[] enumC39930IxDArr = {enumC39930IxD, enumC39930IxD2, enumC39930IxD3, enumC39930IxD4, enumC39930IxD5, enumC39930IxD6, enumC39930IxD7, enumC39930IxD8, enumC39930IxD9, enumC39930IxD10, enumC39930IxD11, enumC39930IxD12, enumC39930IxD13, enumC39930IxD14, enumC39930IxD15, enumC39930IxD16, enumC39930IxD17, enumC39930IxD18, new EnumC39930IxD("APP_GATED_FROM_USING_BTC", 18, SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE, "3P app gated from using BTC coordinated by MWA")};
        A02 = enumC39930IxDArr;
        C268916y<EnumC39930IxD> c268916yA00 = AbstractC269016z.A00(enumC39930IxDArr);
        A01 = c268916yA00;
        C0GK c0gk = new C0GK();
        for (EnumC39930IxD enumC39930IxD19 : c268916yA00) {
            c0gk.put(Integer.valueOf(enumC39930IxD19.errorCode), enumC39930IxD19);
        }
        A00 = c0gk.A06();
    }

    public EnumC39930IxD(String str, int i, int i2, String str2) {
        this.errorCode = i2;
        this.message = str2;
    }

    public static EnumC39930IxD valueOf(String str) {
        return (EnumC39930IxD) Enum.valueOf(EnumC39930IxD.class, str);
    }

    public static EnumC39930IxD[] values() {
        return (EnumC39930IxD[]) A02.clone();
    }
}
