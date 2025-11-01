package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.38f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC680338f {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC680338f[] A01;
    public static final EnumC680338f A02;
    public static final EnumC680338f A03;
    public static final EnumC680338f A04;

    static {
        EnumC680338f enumC680338f = new EnumC680338f("COLORS", 0);
        A03 = enumC680338f;
        EnumC680338f enumC680338f2 = new EnumC680338f("EMOJI", 1);
        A04 = enumC680338f2;
        EnumC680338f enumC680338f3 = new EnumC680338f("AVATAR", 2);
        A02 = enumC680338f3;
        EnumC680338f[] enumC680338fArr = {enumC680338f, enumC680338f2, enumC680338f3};
        A01 = enumC680338fArr;
        A00 = AbstractC269016z.A00(enumC680338fArr);
    }

    public EnumC680338f(String str, int i) {
    }

    public static EnumC680338f valueOf(String str) {
        return (EnumC680338f) Enum.valueOf(EnumC680338f.class, str);
    }

    public static EnumC680338f[] values() {
        return (EnumC680338f[]) A01.clone();
    }
}
