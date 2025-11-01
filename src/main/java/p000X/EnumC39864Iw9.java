package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39864Iw9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39864Iw9[] A01;
    public static final EnumC39864Iw9 A02;
    public static final EnumC39864Iw9 A03;
    public final EnumC39791Iuy hierarchyLevel;

    static {
        EnumC39864Iw9 enumC39864Iw9 = new EnumC39864Iw9(EnumC39791Iuy.A04, "LEVEL_3", 0);
        A02 = enumC39864Iw9;
        EnumC39864Iw9 enumC39864Iw92 = new EnumC39864Iw9(EnumC39791Iuy.A05, "LEVEL_4", 1);
        A03 = enumC39864Iw92;
        EnumC39864Iw9[] enumC39864Iw9Arr = {enumC39864Iw9, enumC39864Iw92};
        A01 = enumC39864Iw9Arr;
        A00 = AbstractC269016z.A00(enumC39864Iw9Arr);
    }

    public EnumC39864Iw9(EnumC39791Iuy enumC39791Iuy, String str, int i) {
        this.hierarchyLevel = enumC39791Iuy;
    }

    public static EnumC39864Iw9 valueOf(String str) {
        return (EnumC39864Iw9) Enum.valueOf(EnumC39864Iw9.class, str);
    }

    public static EnumC39864Iw9[] values() {
        return (EnumC39864Iw9[]) A01.clone();
    }
}
