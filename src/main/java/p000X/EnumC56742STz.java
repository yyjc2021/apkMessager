package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56742STz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56742STz[] A01;
    public static final EnumC56742STz A02;
    public static final EnumC56742STz A03;

    static {
        EnumC56742STz enumC56742STz = new EnumC56742STz("UP", 0);
        A03 = enumC56742STz;
        EnumC56742STz enumC56742STz2 = new EnumC56742STz("DOWN", 1);
        A02 = enumC56742STz2;
        EnumC56742STz[] enumC56742STzArr = {enumC56742STz, enumC56742STz2};
        A01 = enumC56742STzArr;
        A00 = AbstractC269016z.A00(enumC56742STzArr);
    }

    public EnumC56742STz(String str, int i) {
    }

    public static EnumC56742STz valueOf(String str) {
        return (EnumC56742STz) Enum.valueOf(EnumC56742STz.class, str);
    }

    public static EnumC56742STz[] values() {
        return (EnumC56742STz[]) A01.clone();
    }
}
