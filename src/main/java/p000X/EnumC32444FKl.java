package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32444FKl {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32444FKl[] A01;
    public static final EnumC32444FKl A02;
    public static final EnumC32444FKl A03;
    public static final EnumC32444FKl A04;

    static {
        EnumC32444FKl enumC32444FKl = new EnumC32444FKl("ANIMATION", 0);
        A02 = enumC32444FKl;
        EnumC32444FKl enumC32444FKl2 = new EnumC32444FKl("EMOJI", 1);
        A03 = enumC32444FKl2;
        EnumC32444FKl enumC32444FKl3 = new EnumC32444FKl("IMAGE", 2);
        A04 = enumC32444FKl3;
        EnumC32444FKl[] enumC32444FKlArr = {enumC32444FKl, enumC32444FKl2, enumC32444FKl3};
        A01 = enumC32444FKlArr;
        A00 = AbstractC269016z.A00(enumC32444FKlArr);
    }

    public EnumC32444FKl(String str, int i) {
    }

    public static EnumC32444FKl valueOf(String str) {
        return (EnumC32444FKl) Enum.valueOf(EnumC32444FKl.class, str);
    }

    public static EnumC32444FKl[] values() {
        return (EnumC32444FKl[]) A01.clone();
    }
}
