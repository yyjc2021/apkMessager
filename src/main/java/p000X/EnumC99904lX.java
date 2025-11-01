package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC99904lX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC99904lX[] A01;
    public static final EnumC99904lX A02;
    public static final EnumC99904lX A03;
    public final EnumC99924lZ type;
    public final String value;

    static {
        EnumC99904lX enumC99904lX = new EnumC99904lX(EnumC99924lZ.A02, "Meta", "Meta", 0);
        A03 = enumC99904lX;
        EnumC99904lX enumC99904lX2 = new EnumC99904lX(EnumC99924lZ.A03, "FastLane", "FastLane", 1);
        A02 = enumC99904lX2;
        EnumC99904lX[] enumC99904lXArr = {enumC99904lX, enumC99904lX2};
        A01 = enumC99904lXArr;
        A00 = AbstractC269016z.A00(enumC99904lXArr);
    }

    public EnumC99904lX(EnumC99924lZ enumC99924lZ, String str, String str2, int i) {
        this.type = enumC99924lZ;
        this.value = str2;
    }

    public static EnumC99904lX valueOf(String str) {
        return (EnumC99904lX) Enum.valueOf(EnumC99904lX.class, str);
    }

    public static EnumC99904lX[] values() {
        return (EnumC99904lX[]) A01.clone();
    }
}
