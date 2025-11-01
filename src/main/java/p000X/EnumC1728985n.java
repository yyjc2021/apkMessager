package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.85n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC1728985n {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1728985n[] A01;
    public static final EnumC1728985n A02;
    public static final EnumC1728985n A03;
    public static final EnumC1728985n A04;
    public static final EnumC1728985n A05;
    public static final EnumC1728985n A06;
    public static final EnumC1728985n A07;

    static {
        EnumC1728985n enumC1728985n = new EnumC1728985n("NONE", 0);
        A06 = enumC1728985n;
        EnumC1728985n enumC1728985n2 = new EnumC1728985n("READY_TO_DOWNLOAD", 1);
        A07 = enumC1728985n2;
        EnumC1728985n enumC1728985n3 = new EnumC1728985n("DOWNLOADING", 2);
        A02 = enumC1728985n3;
        EnumC1728985n enumC1728985n4 = new EnumC1728985n("DOWNLOAD_FAILED_RETRYABLE", 3);
        A04 = enumC1728985n4;
        EnumC1728985n enumC1728985n5 = new EnumC1728985n("DOWNLOAD_FAILED", 4);
        A03 = enumC1728985n5;
        EnumC1728985n enumC1728985n6 = new EnumC1728985n("DOWNLOAD_SUCCESS", 5);
        A05 = enumC1728985n6;
        EnumC1728985n[] enumC1728985nArr = {enumC1728985n, enumC1728985n2, enumC1728985n3, enumC1728985n4, enumC1728985n5, enumC1728985n6};
        A01 = enumC1728985nArr;
        A00 = AbstractC269016z.A00(enumC1728985nArr);
    }

    public EnumC1728985n(String str, int i) {
    }

    public static EnumC1728985n valueOf(String str) {
        return (EnumC1728985n) Enum.valueOf(EnumC1728985n.class, str);
    }

    public static EnumC1728985n[] values() {
        return (EnumC1728985n[]) A01.clone();
    }
}
