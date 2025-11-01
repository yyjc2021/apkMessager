package p000X;

import com.facebook.orca.R$dimen.C01882;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "Use MigProfileImageSpec")
/* renamed from: X.1zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC45481zG {
    public static final EnumC45481zG[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC45481zG[] A02;
    public static final EnumC45481zG A03;
    public static final EnumC45481zG A04;
    public static final EnumC45481zG A05;
    public static final EnumC45481zG A06;
    public static final EnumC45481zG A07;
    public static final EnumC45481zG A08;
    public static final EnumC45481zG A09;
    public static final EnumC45481zG A0A;
    public static final EnumC45481zG A0B;
    public final int resId;

    static {
        EnumC45481zG enumC45481zG = new EnumC45481zG("SIZE_16", 0, C01882._name_removed__res_0x7f19000e);
        A05 = enumC45481zG;
        EnumC45481zG enumC45481zG2 = new EnumC45481zG("SIZE_24", 1, C01882._name_removed__res_0x7f190009);
        A06 = enumC45481zG2;
        EnumC45481zG enumC45481zG3 = new EnumC45481zG("SIZE_36", 2, C01882._name_removed__res_0x7f190015);
        A07 = enumC45481zG3;
        EnumC45481zG enumC45481zG4 = new EnumC45481zG("SIZE_40", 3, C01882._name_removed__res_0x7f19001a);
        A08 = enumC45481zG4;
        EnumC45481zG enumC45481zG5 = new EnumC45481zG("SIZE_48", 4, C01882._name_removed__res_0x7f190002);
        A09 = enumC45481zG5;
        EnumC45481zG enumC45481zG6 = new EnumC45481zG("SIZE_64", 5, 2132344848);
        A0A = enumC45481zG6;
        EnumC45481zG enumC45481zG7 = new EnumC45481zG("SIZE_80", 6, C01882._name_removed__res_0x7f19000f);
        A0B = enumC45481zG7;
        EnumC45481zG enumC45481zG8 = new EnumC45481zG("SIZE_100", 7, 2132344937);
        A03 = enumC45481zG8;
        EnumC45481zG enumC45481zG9 = new EnumC45481zG("SIZE_128", 8, C01882._name_removed__res_0x7f190121);
        A04 = enumC45481zG9;
        EnumC45481zG[] enumC45481zGArr = {enumC45481zG, enumC45481zG2, enumC45481zG3, enumC45481zG4, enumC45481zG5, enumC45481zG6, enumC45481zG7, enumC45481zG8, enumC45481zG9};
        A02 = enumC45481zGArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC45481zGArr);
        A01 = c268916yA00;
        A00 = (EnumC45481zG[]) c268916yA00.toArray(new EnumC45481zG[0]);
    }

    public EnumC45481zG(String str, int i, int i2) {
        this.resId = i2;
    }

    public static EnumC45481zG valueOf(String str) {
        return (EnumC45481zG) Enum.valueOf(EnumC45481zG.class, str);
    }

    public static EnumC45481zG[] values() {
        return (EnumC45481zG[]) A02.clone();
    }
}
