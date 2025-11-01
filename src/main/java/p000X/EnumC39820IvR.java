package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39820IvR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39820IvR[] A01;
    public static final EnumC39820IvR A02;
    public static final EnumC39820IvR A03;
    public static final EnumC39820IvR A04;
    public static final EnumC39820IvR A05;
    public static final EnumC39820IvR A06;

    static {
        EnumC39820IvR enumC39820IvR = new EnumC39820IvR("DISCLAIMER", 0);
        A02 = enumC39820IvR;
        EnumC39820IvR enumC39820IvR2 = new EnumC39820IvR("SUMMARIZE", 1);
        A06 = enumC39820IvR2;
        EnumC39820IvR enumC39820IvR3 = new EnumC39820IvR("SUGGESTED_ACTIONS", 2);
        A04 = enumC39820IvR3;
        EnumC39820IvR enumC39820IvR4 = new EnumC39820IvR("SUGGESTED_PROMPTS", 3);
        A05 = enumC39820IvR4;
        EnumC39820IvR enumC39820IvR5 = new EnumC39820IvR("IMAGES", 4);
        A03 = enumC39820IvR5;
        EnumC39820IvR[] enumC39820IvRArr = {enumC39820IvR, enumC39820IvR2, enumC39820IvR3, enumC39820IvR4, enumC39820IvR5};
        A01 = enumC39820IvRArr;
        A00 = AbstractC269016z.A00(enumC39820IvRArr);
    }

    public EnumC39820IvR(String str, int i) {
    }

    public static EnumC39820IvR valueOf(String str) {
        return (EnumC39820IvR) Enum.valueOf(EnumC39820IvR.class, str);
    }

    public static EnumC39820IvR[] values() {
        return (EnumC39820IvR[]) A01.clone();
    }
}
