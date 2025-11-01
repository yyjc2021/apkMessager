package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39861Iw6 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39861Iw6[] A01;
    public static final EnumC39861Iw6 A02;
    public static final EnumC39861Iw6 A03;
    public final EnumC49622Gn alignment;

    static {
        EnumC39861Iw6 enumC39861Iw6 = new EnumC39861Iw6(EnumC49622Gn.CENTER, "CENTER", 0);
        A02 = enumC39861Iw6;
        EnumC39861Iw6 enumC39861Iw62 = new EnumC39861Iw6(null, "TOP", 1);
        A03 = enumC39861Iw62;
        EnumC39861Iw6[] enumC39861Iw6Arr = {enumC39861Iw6, enumC39861Iw62};
        A01 = enumC39861Iw6Arr;
        A00 = AbstractC269016z.A00(enumC39861Iw6Arr);
    }

    public EnumC39861Iw6(EnumC49622Gn enumC49622Gn, String str, int i) {
        this.alignment = enumC49622Gn;
    }

    public static EnumC39861Iw6 valueOf(String str) {
        return (EnumC39861Iw6) Enum.valueOf(EnumC39861Iw6.class, str);
    }

    public static EnumC39861Iw6[] values() {
        return (EnumC39861Iw6[]) A01.clone();
    }
}
