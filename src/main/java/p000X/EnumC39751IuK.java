package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39751IuK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39751IuK[] A01;
    public static final EnumC39751IuK A02;
    public static final EnumC39751IuK A03;

    static {
        EnumC39751IuK enumC39751IuK = new EnumC39751IuK("GRAY", 0);
        A03 = enumC39751IuK;
        EnumC39751IuK enumC39751IuK2 = new EnumC39751IuK("GRADIENT", 1);
        A02 = enumC39751IuK2;
        EnumC39751IuK[] enumC39751IuKArr = {enumC39751IuK, enumC39751IuK2};
        A01 = enumC39751IuKArr;
        A00 = AbstractC269016z.A00(enumC39751IuKArr);
    }

    public EnumC39751IuK(String str, int i) {
    }

    public static EnumC39751IuK valueOf(String str) {
        return (EnumC39751IuK) Enum.valueOf(EnumC39751IuK.class, str);
    }

    public static EnumC39751IuK[] values() {
        return (EnumC39751IuK[]) A01.clone();
    }
}
