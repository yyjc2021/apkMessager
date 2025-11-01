package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39856Iw1 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39856Iw1[] A01;
    public static final EnumC39856Iw1 A02;
    public static final EnumC39856Iw1 A03;
    public final EnumC39791Iuy hierarchyLevel;

    static {
        EnumC39856Iw1 enumC39856Iw1 = new EnumC39856Iw1(EnumC39791Iuy.A03, "LEVEL_2", 0);
        A02 = enumC39856Iw1;
        EnumC39856Iw1 enumC39856Iw12 = new EnumC39856Iw1(EnumC39791Iuy.A04, "LEVEL_3", 1);
        A03 = enumC39856Iw12;
        EnumC39856Iw1[] enumC39856Iw1Arr = {enumC39856Iw1, enumC39856Iw12};
        A01 = enumC39856Iw1Arr;
        A00 = AbstractC269016z.A00(enumC39856Iw1Arr);
    }

    public EnumC39856Iw1(EnumC39791Iuy enumC39791Iuy, String str, int i) {
        this.hierarchyLevel = enumC39791Iuy;
    }

    public static EnumC39856Iw1 valueOf(String str) {
        return (EnumC39856Iw1) Enum.valueOf(EnumC39856Iw1.class, str);
    }

    public static EnumC39856Iw1[] values() {
        return (EnumC39856Iw1[]) A01.clone();
    }
}
