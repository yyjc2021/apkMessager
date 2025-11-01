package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4s6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC103194s6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC103194s6[] A01;
    public static final EnumC103194s6 A02;
    public static final EnumC103194s6 A03;
    public static final EnumC103194s6 A04;

    static {
        EnumC103194s6 enumC103194s6 = new EnumC103194s6("NO_OP", 0);
        A03 = enumC103194s6;
        EnumC103194s6 enumC103194s62 = new EnumC103194s6("ADD", 1);
        A02 = enumC103194s62;
        EnumC103194s6 enumC103194s63 = new EnumC103194s6("REMOVE", 2);
        A04 = enumC103194s63;
        EnumC103194s6[] enumC103194s6Arr = {enumC103194s6, enumC103194s62, enumC103194s63};
        A01 = enumC103194s6Arr;
        A00 = AbstractC269016z.A00(enumC103194s6Arr);
    }

    public EnumC103194s6(String str, int i) {
    }

    public static EnumC103194s6 valueOf(String str) {
        return (EnumC103194s6) Enum.valueOf(EnumC103194s6.class, str);
    }

    public static EnumC103194s6[] values() {
        return (EnumC103194s6[]) A01.clone();
    }
}
