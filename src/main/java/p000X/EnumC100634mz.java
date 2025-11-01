package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC100634mz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC100634mz[] A01;
    public static final EnumC100634mz A02;
    public static final EnumC100634mz A03;
    public static final EnumC100634mz A04;
    public static final EnumC100634mz A05;
    public static final EnumC100634mz A06;
    public static final EnumC100634mz A07;
    public static final EnumC100634mz A08;
    public static final EnumC100634mz A09;
    public static final EnumC100634mz A0A;
    public static final EnumC100634mz A0B;
    public static final EnumC100634mz A0C;

    static {
        EnumC100634mz enumC100634mz = new EnumC100634mz("FAILED_HAS_BLOCKSTORE_RC", 0);
        A06 = enumC100634mz;
        EnumC100634mz enumC100634mz2 = new EnumC100634mz("FAILED_NO_TPID", 1);
        A0A = enumC100634mz2;
        EnumC100634mz enumC100634mz3 = new EnumC100634mz("FAILED_BLOCKSTORE_NOT_AVAILABLE", 2);
        A02 = enumC100634mz3;
        EnumC100634mz enumC100634mz4 = new EnumC100634mz("FAILED_NO_INTERNET", 3);
        A09 = enumC100634mz4;
        EnumC100634mz enumC100634mz5 = new EnumC100634mz("FAILED_DEVICE_NOT_ONBOARDED", 4);
        A03 = enumC100634mz5;
        EnumC100634mz enumC100634mz6 = new EnumC100634mz("FAILED_IN_COOLDOWN", 5);
        A08 = enumC100634mz6;
        EnumC100634mz enumC100634mz7 = new EnumC100634mz("FAILED_REACH_LIMIT", 6);
        A0C = enumC100634mz7;
        EnumC100634mz enumC100634mz8 = new EnumC100634mz("FAILED_NO_TPID_AUTOBACKUP", 7);
        A0B = enumC100634mz8;
        EnumC100634mz enumC100634mz9 = new EnumC100634mz("FAILED_HAS_AUTOBACKUP_RC", 8);
        A05 = enumC100634mz9;
        EnumC100634mz enumC100634mz10 = new EnumC100634mz("FAILED_HAS_AUTOBACKUP_OPTED_OUT", 9);
        A04 = enumC100634mz10;
        EnumC100634mz enumC100634mz11 = new EnumC100634mz("FAILED_HAS_NO_PLAYSERVICES_AUTO_BACKUP", 10);
        A07 = enumC100634mz11;
        EnumC100634mz[] enumC100634mzArr = {enumC100634mz, enumC100634mz2, enumC100634mz3, enumC100634mz4, enumC100634mz5, enumC100634mz6, enumC100634mz7, enumC100634mz8, enumC100634mz9, enumC100634mz10, enumC100634mz11, new EnumC100634mz("FAILED_AUTO_BACKUP_BUILD_NOT_SUPPORTED", 11)};
        A01 = enumC100634mzArr;
        A00 = AbstractC269016z.A00(enumC100634mzArr);
    }

    public EnumC100634mz(String str, int i) {
    }

    public static EnumC100634mz valueOf(String str) {
        return (EnumC100634mz) Enum.valueOf(EnumC100634mz.class, str);
    }

    public static EnumC100634mz[] values() {
        return (EnumC100634mz[]) A01.clone();
    }
}
