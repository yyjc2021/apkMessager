package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.24v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC469924v {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC469924v[] A01;
    public static final EnumC469924v A02;
    public static final EnumC469924v A03;
    public static final EnumC469924v A04;
    public static final EnumC469924v A05;
    public static final EnumC469924v A06;
    public static final EnumC469924v A07;
    public static final EnumC469924v A08;
    public static final EnumC469924v A09;
    public static final EnumC469924v A0A;

    static {
        EnumC469924v enumC469924v = new EnumC469924v("AlreadyHasBackup", 0);
        A02 = enumC469924v;
        EnumC469924v enumC469924v2 = new EnumC469924v("UnknownBackupStatus", 1);
        A0A = enumC469924v2;
        EnumC469924v enumC469924v3 = new EnumC469924v("FeatureDisabled", 2);
        A04 = enumC469924v3;
        EnumC469924v enumC469924v4 = new EnumC469924v("PinHardBlockImpressionLimitReached", 3);
        A08 = enumC469924v4;
        EnumC469924v enumC469924v5 = new EnumC469924v("PinHardBlockReleasePeriodPassed", 4);
        A09 = enumC469924v5;
        EnumC469924v enumC469924v6 = new EnumC469924v("ClickedRemindMeLater", 5);
        A03 = enumC469924v6;
        EnumC469924v enumC469924v7 = new EnumC469924v("InvalidServerState", 6);
        A05 = enumC469924v7;
        EnumC469924v enumC469924v8 = new EnumC469924v("Notice1Dismissed", 7);
        A06 = enumC469924v8;
        EnumC469924v enumC469924v9 = new EnumC469924v("Notice2Dismissed", 8);
        A07 = enumC469924v9;
        EnumC469924v[] enumC469924vArr = {enumC469924v, enumC469924v2, enumC469924v3, enumC469924v4, enumC469924v5, enumC469924v6, enumC469924v7, enumC469924v8, enumC469924v9};
        A01 = enumC469924vArr;
        A00 = AbstractC269016z.A00(enumC469924vArr);
    }

    public EnumC469924v(String str, int i) {
    }

    public static EnumC469924v valueOf(String str) {
        return (EnumC469924v) Enum.valueOf(EnumC469924v.class, str);
    }

    public static EnumC469924v[] values() {
        return (EnumC469924v[]) A01.clone();
    }
}
