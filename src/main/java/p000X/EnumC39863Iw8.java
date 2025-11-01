package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39863Iw8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39863Iw8[] A01;
    public static final EnumC39863Iw8 A02;
    public static final EnumC39863Iw8 A03;
    public final EnumC39791Iuy hierarchyLevel;

    static {
        EnumC39863Iw8 enumC39863Iw8 = new EnumC39863Iw8(EnumC39791Iuy.A03, "LEVEL_2", 0);
        A02 = enumC39863Iw8;
        EnumC39863Iw8 enumC39863Iw82 = new EnumC39863Iw8(EnumC39791Iuy.A04, "LEVEL_3", 1);
        A03 = enumC39863Iw82;
        EnumC39863Iw8[] enumC39863Iw8Arr = {enumC39863Iw8, enumC39863Iw82};
        A01 = enumC39863Iw8Arr;
        A00 = AbstractC269016z.A00(enumC39863Iw8Arr);
    }

    public EnumC39863Iw8(EnumC39791Iuy enumC39791Iuy, String str, int i) {
        this.hierarchyLevel = enumC39791Iuy;
    }

    public static EnumC39863Iw8 valueOf(String str) {
        return (EnumC39863Iw8) Enum.valueOf(EnumC39863Iw8.class, str);
    }

    public static EnumC39863Iw8[] values() {
        return (EnumC39863Iw8[]) A01.clone();
    }
}
