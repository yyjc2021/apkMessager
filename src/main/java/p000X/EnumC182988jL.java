package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8jL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC182988jL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC182988jL[] A01;
    public static final EnumC182988jL A02;
    public static final EnumC182988jL A03;
    public final int value;

    static {
        EnumC182988jL enumC182988jL = new EnumC182988jL("REGULAR", 0, 0);
        A03 = enumC182988jL;
        EnumC182988jL enumC182988jL2 = new EnumC182988jL("BUMP", 1, 1);
        A02 = enumC182988jL2;
        EnumC182988jL[] enumC182988jLArr = {enumC182988jL, enumC182988jL2};
        A01 = enumC182988jLArr;
        A00 = AbstractC269016z.A00(enumC182988jLArr);
    }

    public EnumC182988jL(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC182988jL valueOf(String str) {
        return (EnumC182988jL) Enum.valueOf(EnumC182988jL.class, str);
    }

    public static EnumC182988jL[] values() {
        return (EnumC182988jL[]) A01.clone();
    }
}
