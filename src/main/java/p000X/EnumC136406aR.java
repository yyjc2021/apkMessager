package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6aR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC136406aR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC136406aR[] A01;
    public static final EnumC136406aR A02;
    public static final EnumC136406aR A03;
    public static final EnumC136406aR A04;
    public final int priority;

    static {
        EnumC136406aR enumC136406aR = new EnumC136406aR("NONE", 0, 0);
        A04 = enumC136406aR;
        EnumC136406aR enumC136406aR2 = new EnumC136406aR("LOW", 1, 1);
        A03 = enumC136406aR2;
        EnumC136406aR enumC136406aR3 = new EnumC136406aR("HIGH", 2, 2);
        A02 = enumC136406aR3;
        EnumC136406aR[] enumC136406aRArr = {enumC136406aR, enumC136406aR2, enumC136406aR3};
        A01 = enumC136406aRArr;
        A00 = AbstractC269016z.A00(enumC136406aRArr);
    }

    public EnumC136406aR(String str, int i, int i2) {
        this.priority = i2;
    }

    public static EnumC136406aR valueOf(String str) {
        return (EnumC136406aR) Enum.valueOf(EnumC136406aR.class, str);
    }

    public static EnumC136406aR[] values() {
        return (EnumC136406aR[]) A01.clone();
    }
}
