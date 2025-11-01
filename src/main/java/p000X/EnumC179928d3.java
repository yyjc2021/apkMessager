package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8d3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC179928d3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC179928d3[] A01;
    public static final EnumC179928d3 A02;
    public static final EnumC179928d3 A03;
    public static final EnumC179928d3 A04;

    static {
        EnumC179928d3 enumC179928d3 = new EnumC179928d3("ACTION_BAR", 0);
        A02 = enumC179928d3;
        EnumC179928d3 enumC179928d32 = new EnumC179928d3("MORE_DRAWER", 1);
        A04 = enumC179928d32;
        EnumC179928d3 enumC179928d33 = new EnumC179928d3("INPUT", 2);
        A03 = enumC179928d33;
        EnumC179928d3[] enumC179928d3Arr = {enumC179928d3, enumC179928d32, enumC179928d33};
        A01 = enumC179928d3Arr;
        A00 = AbstractC269016z.A00(enumC179928d3Arr);
    }

    public EnumC179928d3(String str, int i) {
    }

    public static EnumC179928d3 valueOf(String str) {
        return (EnumC179928d3) Enum.valueOf(EnumC179928d3.class, str);
    }

    public static EnumC179928d3[] values() {
        return (EnumC179928d3[]) A01.clone();
    }
}
