package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25923CJv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25923CJv[] A01;
    public static final EnumC25923CJv A02;
    public static final EnumC25923CJv A03;
    public static final EnumC25923CJv A04;
    public static final EnumC25923CJv A05;

    static {
        EnumC25923CJv enumC25923CJv = new EnumC25923CJv("NO_SNACKBAR_REQUIRED", 0);
        A03 = enumC25923CJv;
        EnumC25923CJv enumC25923CJv2 = new EnumC25923CJv("SUCCESS_SNACKBAR_REQUIRED", 1);
        A05 = enumC25923CJv2;
        EnumC25923CJv enumC25923CJv3 = new EnumC25923CJv("ERROR_SNACKBAR_REQUIRED", 2);
        A02 = enumC25923CJv3;
        EnumC25923CJv enumC25923CJv4 = new EnumC25923CJv("SUCCESS_SNACKBAR_PENDING", 3);
        A04 = enumC25923CJv4;
        EnumC25923CJv[] enumC25923CJvArr = {enumC25923CJv, enumC25923CJv2, enumC25923CJv3, enumC25923CJv4};
        A01 = enumC25923CJvArr;
        A00 = AbstractC269016z.A00(enumC25923CJvArr);
    }

    public EnumC25923CJv(String str, int i) {
    }

    public static EnumC25923CJv valueOf(String str) {
        return (EnumC25923CJv) Enum.valueOf(EnumC25923CJv.class, str);
    }

    public static EnumC25923CJv[] values() {
        return (EnumC25923CJv[]) A01.clone();
    }
}
