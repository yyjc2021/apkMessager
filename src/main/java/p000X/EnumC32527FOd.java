package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32527FOd implements HM3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32527FOd[] A01;
    public static final EnumC32527FOd A02;
    public static final EnumC32527FOd A03;
    public static final EnumC32527FOd A04;
    public static final EnumC32527FOd A05;
    public static final EnumC32527FOd A06;
    public static final EnumC32527FOd A07;
    public static final EnumC32527FOd A08;
    public static final EnumC32527FOd A09;
    public static final EnumC32527FOd A0A;
    public static final EnumC32527FOd A0B;
    public static final EnumC32527FOd A0C;
    public static final EnumC32527FOd A0D;
    public static final EnumC32527FOd A0E;
    public static final EnumC32527FOd A0F;
    public static final EnumC32527FOd A0G;
    public static final EnumC32527FOd A0H;
    public static final EnumC32527FOd A0I;
    public static final EnumC32527FOd A0J;
    public static final EnumC32527FOd A0K;
    public final int errorCode;
    public final String message;

    static {
        EnumC32527FOd enumC32527FOd = new EnumC32527FOd(0, 0, "NONE", "");
        A0G = enumC32527FOd;
        EnumC32527FOd enumC32527FOd2 = new EnumC32527FOd(1, 900, "MQTT_EXCEPTION", "MQTT exception");
        A0D = enumC32527FOd2;
        EnumC32527FOd enumC32527FOd3 = new EnumC32527FOd(2, 901, "MQTT_REMOTEEXCEPTION", "MQTT remote exception");
        A0F = enumC32527FOd3;
        EnumC32527FOd enumC32527FOd4 = new EnumC32527FOd(3, 902, "MQTT_IOEXCEPTION", "MQTT IO exception");
        A0E = enumC32527FOd4;
        EnumC32527FOd enumC32527FOd5 = new EnumC32527FOd(4, 911, "FAILED_NOT_CONNECTED", "MQTT not connected");
        A03 = enumC32527FOd5;
        EnumC32527FOd enumC32527FOd6 = new EnumC32527FOd(5, 912, "FAILED_TIMED_OUT_AFTER_PUBLISH", "Timed out after publish");
        A0A = enumC32527FOd6;
        EnumC32527FOd enumC32527FOd7 = new EnumC32527FOd(6, 913, "FAILED_TIMED_OUT_WAITING_FOR_RESPONSE", "Timed out waiting for response");
        A0B = enumC32527FOd7;
        EnumC32527FOd enumC32527FOd8 = new EnumC32527FOd(7, 914, "FAILED_SERVER_RETURNED_FAILURE", "Server returned failure");
        A08 = enumC32527FOd8;
        EnumC32527FOd enumC32527FOd9 = new EnumC32527FOd(8, 915, "FAILED_PUBLISH_FAILED", "Publish failed");
        A05 = enumC32527FOd9;
        EnumC32527FOd enumC32527FOd10 = new EnumC32527FOd(9, 916, "FAILED_UNKNOWN_EXCEPTION", "Failed to send via MQTT (%1$s)");
        A0C = enumC32527FOd10;
        EnumC32527FOd enumC32527FOd11 = new EnumC32527FOd(10, 917, "FAILED_NO_RETRY", "Failure, no retry");
        A04 = enumC32527FOd11;
        EnumC32527FOd enumC32527FOd12 = new EnumC32527FOd(11, 918, "FAILED_THRIFT_EXCEPTION", "Thrift serialize failed");
        A09 = enumC32527FOd12;
        EnumC32527FOd enumC32527FOd13 = new EnumC32527FOd(12, 919, "FAILED_PUBLISH_FAILED_WITH_EXCEPTION", "Publish failed with exception");
        A07 = enumC32527FOd13;
        EnumC32527FOd enumC32527FOd14 = new EnumC32527FOd(13, 928, "FAILED_PUBLISH_FAILED_TIMEOUT", "Publish failed with timeout");
        A06 = enumC32527FOd14;
        EnumC32527FOd enumC32527FOd15 = new EnumC32527FOd(14, 929, "SKIPPED_PHOTO", "Group has a photo");
        A0K = enumC32527FOd15;
        EnumC32527FOd enumC32527FOd16 = new EnumC32527FOd(15, 930, "SKIPPED_MQTT_DISABLED", "MQTT group creation disabled");
        A0I = enumC32527FOd16;
        EnumC32527FOd enumC32527FOd17 = new EnumC32527FOd(16, 931, "SKIPPED_FACEBOOK_GROUP", "Group is associated with a Facebook group");
        A0H = enumC32527FOd17;
        EnumC32527FOd enumC32527FOd18 = new EnumC32527FOd(17, 932, "FAILED_BLOCKED_PARTICIPANTS", "Group includes blocked participants");
        A02 = enumC32527FOd18;
        EnumC32527FOd enumC32527FOd19 = new EnumC32527FOd(18, 933, "SKIPPED_NO_OFFLINE_THREADING_ID", "Group has no offline threading ID");
        A0J = enumC32527FOd19;
        EnumC32527FOd[] enumC32527FOdArr = {enumC32527FOd, enumC32527FOd2, enumC32527FOd3, enumC32527FOd4, enumC32527FOd5, enumC32527FOd6, enumC32527FOd7, enumC32527FOd8, enumC32527FOd9, enumC32527FOd10, enumC32527FOd11, enumC32527FOd12, enumC32527FOd13, enumC32527FOd14, enumC32527FOd15, enumC32527FOd16, enumC32527FOd17, enumC32527FOd18, enumC32527FOd19};
        A01 = enumC32527FOdArr;
        A00 = AbstractC269016z.A00(enumC32527FOdArr);
    }

    public EnumC32527FOd(int i, int i2, String str, String str2) {
        this.message = str2;
        this.errorCode = i2;
    }

    public static EnumC32527FOd valueOf(String str) {
        return (EnumC32527FOd) Enum.valueOf(EnumC32527FOd.class, str);
    }

    public static EnumC32527FOd[] values() {
        return (EnumC32527FOd[]) A01.clone();
    }
}
