package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39879IwO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39879IwO[] A01;
    public static final EnumC39879IwO A02;
    public static final EnumC39879IwO A03;
    public static final EnumC39879IwO A04;
    public final int value;

    static {
        EnumC39879IwO enumC39879IwO = new EnumC39879IwO("BLE", 0, 0);
        A02 = enumC39879IwO;
        EnumC39879IwO enumC39879IwO2 = new EnumC39879IwO("BTC", 1, 1);
        A03 = enumC39879IwO2;
        EnumC39879IwO enumC39879IwO3 = new EnumC39879IwO("WIFI_DIRECT", 2, 2);
        A04 = enumC39879IwO3;
        EnumC39879IwO[] enumC39879IwOArr = {enumC39879IwO, enumC39879IwO2, enumC39879IwO3, new EnumC39879IwO("SOFT_AP", 3, 3)};
        A01 = enumC39879IwOArr;
        A00 = AbstractC269016z.A00(enumC39879IwOArr);
    }

    public EnumC39879IwO(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC39879IwO valueOf(String str) {
        return (EnumC39879IwO) Enum.valueOf(EnumC39879IwO.class, str);
    }

    public static EnumC39879IwO[] values() {
        return (EnumC39879IwO[]) A01.clone();
    }
}
