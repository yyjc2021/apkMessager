package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25955CLb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25955CLb[] A01;
    public static final EnumC25955CLb A02;
    public static final EnumC25955CLb A03;
    public static final EnumC25955CLb A04;
    public static final EnumC25955CLb A05;
    public final boolean canScrollDown;
    public final boolean canScrollUp;

    static {
        EnumC25955CLb enumC25955CLb = new EnumC25955CLb("UP_ONLY", 0, true, false);
        A05 = enumC25955CLb;
        EnumC25955CLb enumC25955CLb2 = new EnumC25955CLb("DOWN_ONLY", 1, false, true);
        A02 = enumC25955CLb2;
        EnumC25955CLb enumC25955CLb3 = new EnumC25955CLb("UP_AND_DOWN", 2, true, true);
        A04 = enumC25955CLb3;
        EnumC25955CLb enumC25955CLb4 = new EnumC25955CLb("NONE", 3, false, false);
        A03 = enumC25955CLb4;
        EnumC25955CLb[] enumC25955CLbArr = {enumC25955CLb, enumC25955CLb2, enumC25955CLb3, enumC25955CLb4};
        A01 = enumC25955CLbArr;
        A00 = AbstractC269016z.A00(enumC25955CLbArr);
    }

    public EnumC25955CLb(String str, int i, boolean z, boolean z2) {
        this.canScrollUp = z;
        this.canScrollDown = z2;
    }

    public static EnumC25955CLb valueOf(String str) {
        return (EnumC25955CLb) Enum.valueOf(EnumC25955CLb.class, str);
    }

    public static EnumC25955CLb[] values() {
        return (EnumC25955CLb[]) A01.clone();
    }
}
