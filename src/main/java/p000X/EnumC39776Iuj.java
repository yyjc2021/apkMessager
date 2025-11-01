package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39776Iuj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39776Iuj[] A01;
    public static final EnumC39776Iuj A02;
    public static final EnumC39776Iuj A03;
    public static final EnumC39776Iuj A04;

    static {
        EnumC39776Iuj enumC39776Iuj = new EnumC39776Iuj("BleL2Cap", 0);
        A02 = enumC39776Iuj;
        EnumC39776Iuj enumC39776Iuj2 = new EnumC39776Iuj("BtcRfcomm", 1);
        A03 = enumC39776Iuj2;
        EnumC39776Iuj enumC39776Iuj3 = new EnumC39776Iuj("WifiTcpIp", 2);
        A04 = enumC39776Iuj3;
        EnumC39776Iuj[] enumC39776IujArr = {enumC39776Iuj, enumC39776Iuj2, enumC39776Iuj3, new EnumC39776Iuj("WiredTCP", 3)};
        A01 = enumC39776IujArr;
        A00 = AbstractC269016z.A00(enumC39776IujArr);
    }

    public EnumC39776Iuj(String str, int i) {
    }

    public static EnumC39776Iuj valueOf(String str) {
        return (EnumC39776Iuj) Enum.valueOf(EnumC39776Iuj.class, str);
    }

    public static EnumC39776Iuj[] values() {
        return (EnumC39776Iuj[]) A01.clone();
    }
}
