package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.62o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1283662o {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1283662o[] A01;
    public static final EnumC1283662o A02;
    public static final EnumC1283662o A03;
    public static final EnumC1283662o A04;
    public final float rotationVelocity;
    public final float sizeEndValue;
    public final float sizeVelocityIncrease;
    public final String stickerId;

    static {
        EnumC1283662o enumC1283662o = new EnumC1283662o("SMALL", "369239263222822", 0.31f, 3.0f, -1.0f, 0);
        A04 = enumC1283662o;
        EnumC1283662o enumC1283662o2 = new EnumC1283662o("MEDIUM", "369239343222814", 0.67f, 5.0f, -2.0f, 1);
        A03 = enumC1283662o2;
        EnumC1283662o enumC1283662o3 = new EnumC1283662o("LARGE", "369239383222810", 1.0f, 7.0f, -3.0f, 2);
        A02 = enumC1283662o3;
        EnumC1283662o[] enumC1283662oArr = {enumC1283662o, enumC1283662o2, enumC1283662o3};
        A01 = enumC1283662oArr;
        A00 = AbstractC269016z.A00(enumC1283662oArr);
    }

    public EnumC1283662o(String str, String str2, float f, float f2, float f3, int i) {
        this.sizeEndValue = f;
        this.sizeVelocityIncrease = f2;
        this.rotationVelocity = f3;
        this.stickerId = str2;
    }

    public static EnumC1283662o valueOf(String str) {
        return (EnumC1283662o) Enum.valueOf(EnumC1283662o.class, str);
    }

    public static EnumC1283662o[] values() {
        return (EnumC1283662o[]) A01.clone();
    }
}
