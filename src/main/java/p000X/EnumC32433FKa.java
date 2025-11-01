package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32433FKa {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32433FKa[] A01;
    public static final EnumC32433FKa A02;
    public static final EnumC32433FKa A03;
    public static final EnumC32433FKa A04;

    static {
        EnumC32433FKa enumC32433FKa = new EnumC32433FKa("ACCEPT", 0);
        A02 = enumC32433FKa;
        EnumC32433FKa enumC32433FKa2 = new EnumC32433FKa("DECLINE", 1);
        A03 = enumC32433FKa2;
        EnumC32433FKa enumC32433FKa3 = new EnumC32433FKa("EXTERNAL_URL", 2);
        A04 = enumC32433FKa3;
        EnumC32433FKa[] enumC32433FKaArr = {enumC32433FKa, enumC32433FKa2, enumC32433FKa3};
        A01 = enumC32433FKaArr;
        A00 = AbstractC269016z.A00(enumC32433FKaArr);
    }

    public EnumC32433FKa(String str, int i) {
    }

    public static EnumC32433FKa valueOf(String str) {
        return (EnumC32433FKa) Enum.valueOf(EnumC32433FKa.class, str);
    }

    public static EnumC32433FKa[] values() {
        return (EnumC32433FKa[]) A01.clone();
    }
}
