package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25921CJt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25921CJt[] A01;
    public static final EnumC25921CJt A02;
    public static final EnumC25921CJt A03;
    public static final EnumC25921CJt A04;
    public static final EnumC25921CJt A05;

    static {
        EnumC25921CJt enumC25921CJt = new EnumC25921CJt("AUTO_SEGMENTATION_SUCCEED", 0);
        A03 = enumC25921CJt;
        EnumC25921CJt enumC25921CJt2 = new EnumC25921CJt("AUTO_SEGMENTATION_FAILED", 1);
        A02 = enumC25921CJt2;
        EnumC25921CJt enumC25921CJt3 = new EnumC25921CJt("MANUAL_REFINEMENT_INITIAL", 2);
        A05 = enumC25921CJt3;
        EnumC25921CJt enumC25921CJt4 = new EnumC25921CJt("MANUAL_REFINEMENT_FINISHED", 3);
        A04 = enumC25921CJt4;
        EnumC25921CJt[] enumC25921CJtArr = {enumC25921CJt, enumC25921CJt2, enumC25921CJt3, enumC25921CJt4};
        A01 = enumC25921CJtArr;
        A00 = AbstractC269016z.A00(enumC25921CJtArr);
    }

    public EnumC25921CJt(String str, int i) {
    }

    public static EnumC25921CJt valueOf(String str) {
        return (EnumC25921CJt) Enum.valueOf(EnumC25921CJt.class, str);
    }

    public static EnumC25921CJt[] values() {
        return (EnumC25921CJt[]) A01.clone();
    }
}
