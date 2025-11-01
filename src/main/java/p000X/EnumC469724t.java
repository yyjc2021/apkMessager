package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.24t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC469724t {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC469724t[] A01;
    public static final EnumC469724t A02;
    public static final EnumC469724t A03;
    public static final EnumC469724t A04;
    public static final EnumC469724t A05;
    public static final EnumC469724t A06;
    public static final EnumC469724t A07;
    public static final EnumC469724t A08;
    public static final EnumC469724t A09;
    public static final EnumC469724t A0A;
    public static final EnumC469724t A0B;
    public static final EnumC469724t A0C;
    public static final EnumC469724t A0D;
    public static final EnumC469724t A0E;

    static {
        EnumC469724t enumC469724t = new EnumC469724t("AlreadyHasBackup", 0);
        A02 = enumC469724t;
        EnumC469724t enumC469724t2 = new EnumC469724t("UnknownBackupStatus", 1);
        A0E = enumC469724t2;
        EnumC469724t enumC469724t3 = new EnumC469724t("OptOutStatusNotInitialized", 2);
        A0B = enumC469724t3;
        EnumC469724t enumC469724t4 = new EnumC469724t("OptOutStatusLoading", 3);
        A0A = enumC469724t4;
        EnumC469724t enumC469724t5 = new EnumC469724t("OptOutStatusError", 4);
        A09 = enumC469724t5;
        EnumC469724t enumC469724t6 = new EnumC469724t("NotOptedOut", 5);
        A08 = enumC469724t6;
        EnumC469724t enumC469724t7 = new EnumC469724t("FeatureDisabled", 6);
        A05 = enumC469724t7;
        EnumC469724t enumC469724t8 = new EnumC469724t("FeatureNotSupported", 7);
        A06 = enumC469724t8;
        EnumC469724t enumC469724t9 = new EnumC469724t("BlockStoreNotAvailable", 8);
        A03 = enumC469724t9;
        EnumC469724t enumC469724t10 = new EnumC469724t("PinHardBlockImpressionLimitReached", 9);
        A0C = enumC469724t10;
        EnumC469724t enumC469724t11 = new EnumC469724t("PinHardBlockReleasePeriodPassed", 10);
        A0D = enumC469724t11;
        EnumC469724t enumC469724t12 = new EnumC469724t("CooldownNotPassed", 11);
        A04 = enumC469724t12;
        EnumC469724t enumC469724t13 = new EnumC469724t("ImpressionLimitReached", 12);
        A07 = enumC469724t13;
        EnumC469724t[] enumC469724tArr = {enumC469724t, enumC469724t2, enumC469724t3, enumC469724t4, enumC469724t5, enumC469724t6, enumC469724t7, enumC469724t8, enumC469724t9, enumC469724t10, enumC469724t11, enumC469724t12, enumC469724t13, new EnumC469724t("UserChoseToTurnOnSecureStorage", 13)};
        A01 = enumC469724tArr;
        A00 = AbstractC269016z.A00(enumC469724tArr);
    }

    public EnumC469724t(String str, int i) {
    }

    public static EnumC469724t valueOf(String str) {
        return (EnumC469724t) Enum.valueOf(EnumC469724t.class, str);
    }

    public static EnumC469724t[] values() {
        return (EnumC469724t[]) A01.clone();
    }
}
