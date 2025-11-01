package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39847Ivs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39847Ivs[] A01;
    public static final EnumC39847Ivs A02;
    public static final EnumC39847Ivs A03;
    public static final EnumC39847Ivs A04;
    public static final EnumC39847Ivs A05;
    public static final EnumC39847Ivs A06;
    public static final EnumC39847Ivs A07;
    public static final EnumC39847Ivs A08;
    public static final EnumC39847Ivs A09;
    public static final EnumC39847Ivs A0A;
    public static final EnumC39847Ivs A0B;
    public static final EnumC39847Ivs A0C;
    public static final EnumC39847Ivs A0D;
    public static final EnumC39847Ivs A0E;
    public static final EnumC39847Ivs A0F;
    public static final EnumC39847Ivs A0G;
    public static final EnumC39847Ivs A0H;

    static {
        EnumC39847Ivs enumC39847Ivs = new EnumC39847Ivs("FailedToParse", 0);
        A05 = enumC39847Ivs;
        EnumC39847Ivs enumC39847Ivs2 = new EnumC39847Ivs("UnknownError", 1);
        A0F = enumC39847Ivs2;
        EnumC39847Ivs enumC39847Ivs3 = new EnumC39847Ivs("Success", 2);
        A0C = enumC39847Ivs3;
        EnumC39847Ivs enumC39847Ivs4 = new EnumC39847Ivs("UnknownMessage", 3);
        A0G = enumC39847Ivs4;
        EnumC39847Ivs enumC39847Ivs5 = new EnumC39847Ivs("UnhandledMessage", 4);
        A0E = enumC39847Ivs5;
        EnumC39847Ivs enumC39847Ivs6 = new EnumC39847Ivs("PayloadCorrupted", 5);
        A09 = enumC39847Ivs6;
        EnumC39847Ivs enumC39847Ivs7 = new EnumC39847Ivs("UnsupportedApp", 6);
        A0H = enumC39847Ivs7;
        EnumC39847Ivs enumC39847Ivs8 = new EnumC39847Ivs("NotEnoughBattery", 7);
        A06 = enumC39847Ivs8;
        EnumC39847Ivs enumC39847Ivs9 = new EnumC39847Ivs("ThermalThrottling", 8);
        A0D = enumC39847Ivs9;
        EnumC39847Ivs enumC39847Ivs10 = new EnumC39847Ivs("NotEnoughStorage", 9);
        A08 = enumC39847Ivs10;
        EnumC39847Ivs enumC39847Ivs11 = new EnumC39847Ivs("StartAppFailed", 10);
        A0A = enumC39847Ivs11;
        EnumC39847Ivs enumC39847Ivs12 = new EnumC39847Ivs("StopAppFailed", 11);
        A0B = enumC39847Ivs12;
        EnumC39847Ivs enumC39847Ivs13 = new EnumC39847Ivs("AppNotRunning", 12);
        A03 = enumC39847Ivs13;
        EnumC39847Ivs enumC39847Ivs14 = new EnumC39847Ivs("AppAlreadyStarted", 13);
        A02 = enumC39847Ivs14;
        EnumC39847Ivs enumC39847Ivs15 = new EnumC39847Ivs("NotEnoughPriority", 14);
        A07 = enumC39847Ivs15;
        EnumC39847Ivs enumC39847Ivs16 = new EnumC39847Ivs("ChargingNotConnected", 15);
        A04 = enumC39847Ivs16;
        EnumC39847Ivs[] enumC39847IvsArr = {enumC39847Ivs, enumC39847Ivs2, enumC39847Ivs3, enumC39847Ivs4, enumC39847Ivs5, enumC39847Ivs6, enumC39847Ivs7, enumC39847Ivs8, enumC39847Ivs9, enumC39847Ivs10, enumC39847Ivs11, enumC39847Ivs12, enumC39847Ivs13, enumC39847Ivs14, enumC39847Ivs15, enumC39847Ivs16, new EnumC39847Ivs("DeniedByPeakPower", 16)};
        A01 = enumC39847IvsArr;
        A00 = AbstractC269016z.A00(enumC39847IvsArr);
    }

    public EnumC39847Ivs(String str, int i) {
    }

    public static EnumC39847Ivs valueOf(String str) {
        return (EnumC39847Ivs) Enum.valueOf(EnumC39847Ivs.class, str);
    }

    public static EnumC39847Ivs[] values() {
        return (EnumC39847Ivs[]) A01.clone();
    }
}
