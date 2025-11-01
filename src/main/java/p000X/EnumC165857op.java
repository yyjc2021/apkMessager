package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC165857op {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC165857op[] A01;
    public static final EnumC165857op A02;
    public static final EnumC165857op A03;
    public static final EnumC165857op A04;

    static {
        EnumC165857op enumC165857op = new EnumC165857op("HSCROLL_BLOKS", 0);
        A03 = enumC165857op;
        EnumC165857op enumC165857op2 = new EnumC165857op("DMXA_CENTERED", 1);
        A02 = enumC165857op2;
        EnumC165857op enumC165857op3 = new EnumC165857op("SWIPEABLE_RICH_RESPONSE", 2);
        A04 = enumC165857op3;
        EnumC165857op[] enumC165857opArr = {enumC165857op, enumC165857op2, enumC165857op3};
        A01 = enumC165857opArr;
        A00 = AbstractC269016z.A00(enumC165857opArr);
    }

    public EnumC165857op(String str, int i) {
    }

    public static EnumC165857op valueOf(String str) {
        return (EnumC165857op) Enum.valueOf(EnumC165857op.class, str);
    }

    public static EnumC165857op[] values() {
        return (EnumC165857op[]) A01.clone();
    }
}
