package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC100504mj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC100504mj[] A01;
    public static final EnumC100504mj A02;
    public static final EnumC100504mj A03;
    public static final EnumC100504mj A04;
    public static final EnumC100504mj A05;
    public static final EnumC100504mj A06;
    public static final EnumC100504mj A07;
    public static final EnumC100504mj A08;
    public static final EnumC100504mj A09;
    public static final EnumC100504mj A0A;
    public static final EnumC100504mj A0B;
    public static final EnumC100504mj A0C;
    public static final EnumC100504mj A0D;

    static {
        EnumC100504mj enumC100504mj = new EnumC100504mj("AlreadyHasBackup", 0);
        A02 = enumC100504mj;
        EnumC100504mj enumC100504mj2 = new EnumC100504mj("UnknownBackupStatus", 1);
        A0B = enumC100504mj2;
        EnumC100504mj enumC100504mj3 = new EnumC100504mj("OptOutStatusNotInitialized", 2);
        A0A = enumC100504mj3;
        EnumC100504mj enumC100504mj4 = new EnumC100504mj("OptOutStatusLoading", 3);
        A09 = enumC100504mj4;
        EnumC100504mj enumC100504mj5 = new EnumC100504mj("OptOutStatusError", 4);
        A08 = enumC100504mj5;
        EnumC100504mj enumC100504mj6 = new EnumC100504mj("NotOptedOut", 5);
        A07 = enumC100504mj6;
        EnumC100504mj enumC100504mj7 = new EnumC100504mj("FeatureDisabled", 6);
        A05 = enumC100504mj7;
        EnumC100504mj enumC100504mj8 = new EnumC100504mj("FeatureNotSupported", 7);
        A06 = enumC100504mj8;
        EnumC100504mj enumC100504mj9 = new EnumC100504mj("BlockStoreNotAvailable", 8);
        A03 = enumC100504mj9;
        EnumC100504mj enumC100504mj10 = new EnumC100504mj("Variant2PinHardBlockImpressionActive", 9);
        A0D = enumC100504mj10;
        EnumC100504mj enumC100504mj11 = new EnumC100504mj("UserDidNotChooseToTurnOnSecureStorage", 10);
        A0C = enumC100504mj11;
        EnumC100504mj enumC100504mj12 = new EnumC100504mj("DefaultEbCreationDisabled", 11);
        A04 = enumC100504mj12;
        EnumC100504mj[] enumC100504mjArr = {enumC100504mj, enumC100504mj2, enumC100504mj3, enumC100504mj4, enumC100504mj5, enumC100504mj6, enumC100504mj7, enumC100504mj8, enumC100504mj9, enumC100504mj10, enumC100504mj11, enumC100504mj12};
        A01 = enumC100504mjArr;
        A00 = AbstractC269016z.A00(enumC100504mjArr);
    }

    public EnumC100504mj(String str, int i) {
    }

    public static EnumC100504mj valueOf(String str) {
        return (EnumC100504mj) Enum.valueOf(EnumC100504mj.class, str);
    }

    public static EnumC100504mj[] values() {
        return (EnumC100504mj[]) A01.clone();
    }
}
