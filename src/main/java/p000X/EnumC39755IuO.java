package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39755IuO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39755IuO[] A01;
    public static final EnumC39755IuO A02;
    public static final EnumC39755IuO A03;

    static {
        EnumC39755IuO enumC39755IuO = new EnumC39755IuO("CIRCLE", 0);
        A02 = enumC39755IuO;
        EnumC39755IuO enumC39755IuO2 = new EnumC39755IuO("SQUIRCLE", 1);
        A03 = enumC39755IuO2;
        EnumC39755IuO[] enumC39755IuOArr = {enumC39755IuO, enumC39755IuO2};
        A01 = enumC39755IuOArr;
        A00 = AbstractC269016z.A00(enumC39755IuOArr);
    }

    public EnumC39755IuO(String str, int i) {
    }

    public static EnumC39755IuO valueOf(String str) {
        return (EnumC39755IuO) Enum.valueOf(EnumC39755IuO.class, str);
    }

    public static EnumC39755IuO[] values() {
        return (EnumC39755IuO[]) A01.clone();
    }
}
