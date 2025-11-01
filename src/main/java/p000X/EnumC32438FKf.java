package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32438FKf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32438FKf[] A01;
    public static final EnumC32438FKf A02;
    public static final EnumC32438FKf A03;
    public static final EnumC32438FKf A04;

    static {
        EnumC32438FKf enumC32438FKf = new EnumC32438FKf("NONE", 0);
        A02 = enumC32438FKf;
        EnumC32438FKf enumC32438FKf2 = new EnumC32438FKf("SOLD", 1);
        A04 = enumC32438FKf2;
        EnumC32438FKf enumC32438FKf3 = new EnumC32438FKf("NOT_SOLD", 2);
        A03 = enumC32438FKf3;
        EnumC32438FKf[] enumC32438FKfArr = {enumC32438FKf, enumC32438FKf2, enumC32438FKf3};
        A01 = enumC32438FKfArr;
        A00 = AbstractC269016z.A00(enumC32438FKfArr);
    }

    public EnumC32438FKf(String str, int i) {
    }

    public static EnumC32438FKf valueOf(String str) {
        return (EnumC32438FKf) Enum.valueOf(EnumC32438FKf.class, str);
    }

    public static EnumC32438FKf[] values() {
        return (EnumC32438FKf[]) A01.clone();
    }
}
