package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39838Ivj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39838Ivj[] A01;
    public static final EnumC39838Ivj A02;
    public static final EnumC39838Ivj A03;
    public static final EnumC39838Ivj A04;
    public static final EnumC39838Ivj A05;
    public static final EnumC39838Ivj A06;
    public static final EnumC39838Ivj A07;
    public static final EnumC39838Ivj A08;

    static {
        EnumC39838Ivj enumC39838Ivj = new EnumC39838Ivj("STOPPED", 0);
        A07 = enumC39838Ivj;
        EnumC39838Ivj enumC39838Ivj2 = new EnumC39838Ivj("UNREGISTERED", 1);
        A08 = enumC39838Ivj2;
        EnumC39838Ivj enumC39838Ivj3 = new EnumC39838Ivj("RUNNING", 2);
        A06 = enumC39838Ivj3;
        EnumC39838Ivj enumC39838Ivj4 = new EnumC39838Ivj("BLUETOOTH_PERMISSION_NOT_GRANTED", 3);
        A02 = enumC39838Ivj4;
        EnumC39838Ivj enumC39838Ivj5 = new EnumC39838Ivj("CORRUPT_MANIFEST", 4);
        A03 = enumC39838Ivj5;
        EnumC39838Ivj enumC39838Ivj6 = new EnumC39838Ivj("FAILED_TO_STORE_MANIFEST", 5);
        A04 = enumC39838Ivj6;
        EnumC39838Ivj enumC39838Ivj7 = new EnumC39838Ivj("INCOMPATIBLE_SDK_LEVEL", 6);
        A05 = enumC39838Ivj7;
        EnumC39838Ivj[] enumC39838IvjArr = {enumC39838Ivj, enumC39838Ivj2, enumC39838Ivj3, enumC39838Ivj4, enumC39838Ivj5, enumC39838Ivj6, enumC39838Ivj7};
        A01 = enumC39838IvjArr;
        A00 = AbstractC269016z.A00(enumC39838IvjArr);
    }

    public EnumC39838Ivj(String str, int i) {
    }

    public static EnumC39838Ivj valueOf(String str) {
        return (EnumC39838Ivj) Enum.valueOf(EnumC39838Ivj.class, str);
    }

    public static EnumC39838Ivj[] values() {
        return (EnumC39838Ivj[]) A01.clone();
    }
}
