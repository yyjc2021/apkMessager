package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iuo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39781Iuo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39781Iuo[] A01;
    public static final EnumC39781Iuo A02;
    public static final EnumC39781Iuo A03;
    public static final EnumC39781Iuo A04;

    static {
        EnumC39781Iuo enumC39781Iuo = new EnumC39781Iuo("PRE_GEN", 0);
        A04 = enumC39781Iuo;
        EnumC39781Iuo enumC39781Iuo2 = new EnumC39781Iuo("POST_GEN", 1);
        A03 = enumC39781Iuo2;
        EnumC39781Iuo enumC39781Iuo3 = new EnumC39781Iuo("DONE", 2);
        A02 = enumC39781Iuo3;
        EnumC39781Iuo[] enumC39781IuoArr = {enumC39781Iuo, enumC39781Iuo2, enumC39781Iuo3};
        A01 = enumC39781IuoArr;
        A00 = AbstractC269016z.A00(enumC39781IuoArr);
    }

    public EnumC39781Iuo(String str, int i) {
    }

    public static EnumC39781Iuo valueOf(String str) {
        return (EnumC39781Iuo) Enum.valueOf(EnumC39781Iuo.class, str);
    }

    public static EnumC39781Iuo[] values() {
        return (EnumC39781Iuo[]) A01.clone();
    }
}
