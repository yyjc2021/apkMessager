package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25902CJa {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25902CJa[] A01;
    public static final EnumC25902CJa A02;
    public static final EnumC25902CJa A03;
    public static final EnumC25902CJa A04;

    static {
        EnumC25902CJa enumC25902CJa = new EnumC25902CJa("LOADING", 0);
        A03 = enumC25902CJa;
        EnumC25902CJa enumC25902CJa2 = new EnumC25902CJa("LOADING_MORE", 1);
        A04 = enumC25902CJa2;
        EnumC25902CJa enumC25902CJa3 = new EnumC25902CJa("LOADED", 2);
        A02 = enumC25902CJa3;
        EnumC25902CJa[] enumC25902CJaArr = {enumC25902CJa, enumC25902CJa2, enumC25902CJa3};
        A01 = enumC25902CJaArr;
        A00 = AbstractC269016z.A00(enumC25902CJaArr);
    }

    public EnumC25902CJa(String str, int i) {
    }

    public static EnumC25902CJa valueOf(String str) {
        return (EnumC25902CJa) Enum.valueOf(EnumC25902CJa.class, str);
    }

    public static EnumC25902CJa[] values() {
        return (EnumC25902CJa[]) A01.clone();
    }
}
