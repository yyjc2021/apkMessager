package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC124885uJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC124885uJ[] A01;
    public static final EnumC124885uJ A02;
    public static final EnumC124885uJ A03;
    public static final EnumC124885uJ A04;
    public final String filterStateCaption;

    static {
        EnumC124885uJ enumC124885uJ = new EnumC124885uJ("DEFAULT", 0, "No Override");
        A04 = enumC124885uJ;
        EnumC124885uJ enumC124885uJ2 = new EnumC124885uJ("ALWAYS_PASS", 1, "Always Pass");
        A03 = enumC124885uJ2;
        EnumC124885uJ enumC124885uJ3 = new EnumC124885uJ("ALWAYS_FAIL", 2, "Always Fail");
        A02 = enumC124885uJ3;
        EnumC124885uJ[] enumC124885uJArr = {enumC124885uJ, enumC124885uJ2, enumC124885uJ3};
        A01 = enumC124885uJArr;
        A00 = AbstractC269016z.A00(enumC124885uJArr);
    }

    public EnumC124885uJ(String str, int i, String str2) {
        this.filterStateCaption = str2;
    }

    public static EnumC124885uJ valueOf(String str) {
        return (EnumC124885uJ) Enum.valueOf(EnumC124885uJ.class, str);
    }

    public static EnumC124885uJ[] values() {
        return (EnumC124885uJ[]) A01.clone();
    }
}
