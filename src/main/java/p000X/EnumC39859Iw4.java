package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iw4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39859Iw4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39859Iw4[] A01;
    public static final EnumC39859Iw4 A02;
    public static final EnumC39859Iw4 A03;
    public final EnumC41571rt color;

    static {
        EnumC39859Iw4 enumC39859Iw4 = new EnumC39859Iw4(EnumC41571rt.A1U, "PRIMARY", 0);
        A03 = enumC39859Iw4;
        EnumC39859Iw4 enumC39859Iw42 = new EnumC39859Iw4(EnumC41571rt.A01, "ACCENT", 1);
        A02 = enumC39859Iw42;
        EnumC39859Iw4[] enumC39859Iw4Arr = {enumC39859Iw4, enumC39859Iw42};
        A01 = enumC39859Iw4Arr;
        A00 = AbstractC269016z.A00(enumC39859Iw4Arr);
    }

    public EnumC39859Iw4(EnumC41571rt enumC41571rt, String str, int i) {
        this.color = enumC41571rt;
    }

    public static EnumC39859Iw4 valueOf(String str) {
        return (EnumC39859Iw4) Enum.valueOf(EnumC39859Iw4.class, str);
    }

    public static EnumC39859Iw4[] values() {
        return (EnumC39859Iw4[]) A01.clone();
    }
}
