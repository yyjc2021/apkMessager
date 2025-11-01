package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1qL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC40761qL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40761qL[] A01;
    public static final EnumC40761qL A02;
    public static final EnumC40761qL A03;
    public static final EnumC40761qL A04;

    static {
        EnumC40761qL enumC40761qL = new EnumC40761qL("COMPACT", 0);
        A02 = enumC40761qL;
        EnumC40761qL enumC40761qL2 = new EnumC40761qL("MEDIUM", 1);
        A04 = enumC40761qL2;
        EnumC40761qL enumC40761qL3 = new EnumC40761qL("EXPANDED", 2);
        A03 = enumC40761qL3;
        EnumC40761qL[] enumC40761qLArr = {enumC40761qL, enumC40761qL2, enumC40761qL3};
        A01 = enumC40761qLArr;
        A00 = AbstractC269016z.A00(enumC40761qLArr);
    }

    public EnumC40761qL(String str, int i) {
    }

    public static EnumC40761qL valueOf(String str) {
        return (EnumC40761qL) Enum.valueOf(EnumC40761qL.class, str);
    }

    public static EnumC40761qL[] values() {
        return (EnumC40761qL[]) A01.clone();
    }
}
