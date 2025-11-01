package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC84483wH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC84483wH[] A01;
    public static final EnumC84483wH A02;
    public static final EnumC84483wH A03;
    public static final EnumC84483wH A04;

    static {
        EnumC84483wH enumC84483wH = new EnumC84483wH("FORCE_EXPANDED", 0);
        A03 = enumC84483wH;
        EnumC84483wH enumC84483wH2 = new EnumC84483wH("EXPANDED", 1);
        A02 = enumC84483wH2;
        EnumC84483wH enumC84483wH3 = new EnumC84483wH("SHRUNK", 2);
        A04 = enumC84483wH3;
        EnumC84483wH[] enumC84483wHArr = {enumC84483wH, enumC84483wH2, enumC84483wH3};
        A01 = enumC84483wHArr;
        A00 = AbstractC269016z.A00(enumC84483wHArr);
    }

    public EnumC84483wH(String str, int i) {
    }

    public static EnumC84483wH valueOf(String str) {
        return (EnumC84483wH) Enum.valueOf(EnumC84483wH.class, str);
    }

    public static EnumC84483wH[] values() {
        return (EnumC84483wH[]) A01.clone();
    }
}
