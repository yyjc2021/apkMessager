package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pex, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52192Pex {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52192Pex[] A01;
    public static final EnumC52192Pex A02;
    public static final EnumC52192Pex A03;
    public static final EnumC52192Pex A04;
    public static final EnumC52192Pex A05;
    public static final EnumC52192Pex A06;
    public static final EnumC52192Pex A07;
    public static final EnumC52192Pex A08;
    public static final EnumC52192Pex A09;
    public static final EnumC52192Pex A0A;
    public static final EnumC52192Pex A0B;
    public static final EnumC52192Pex A0C;

    static {
        EnumC52192Pex enumC52192Pex = new EnumC52192Pex("DOWNLOAD_WAITING", 0);
        A07 = enumC52192Pex;
        EnumC52192Pex enumC52192Pex2 = new EnumC52192Pex("DOWNLOAD_STARTED", 1);
        A06 = enumC52192Pex2;
        EnumC52192Pex enumC52192Pex3 = new EnumC52192Pex("DOWNLOAD_PROGRESS_20", 2);
        A03 = enumC52192Pex3;
        EnumC52192Pex enumC52192Pex4 = new EnumC52192Pex("DOWNLOAD_PROGRESS_50", 3);
        A04 = enumC52192Pex4;
        EnumC52192Pex enumC52192Pex5 = new EnumC52192Pex("DOWNLOAD_PROGRESS_70", 4);
        A05 = enumC52192Pex5;
        EnumC52192Pex enumC52192Pex6 = new EnumC52192Pex("DOWNLOAD_PROGRESS_100", 5);
        A02 = enumC52192Pex6;
        EnumC52192Pex enumC52192Pex7 = new EnumC52192Pex("INSTALL_STARTED", 6);
        A0B = enumC52192Pex7;
        EnumC52192Pex enumC52192Pex8 = new EnumC52192Pex("INSTALL_SUCCESSFUL", 7);
        A0C = enumC52192Pex8;
        EnumC52192Pex enumC52192Pex9 = new EnumC52192Pex("ERROR_DOWNLOAD_FAIL_NETWORK", 8);
        A08 = enumC52192Pex9;
        EnumC52192Pex enumC52192Pex10 = new EnumC52192Pex("ERROR_INSTALL_FAIL_STORAGE", 9);
        A0A = enumC52192Pex10;
        EnumC52192Pex enumC52192Pex11 = new EnumC52192Pex("ERROR_INSTALL_FAIL_GENERIC", 10);
        A09 = enumC52192Pex11;
        EnumC52192Pex[] enumC52192PexArr = {enumC52192Pex, enumC52192Pex2, enumC52192Pex3, enumC52192Pex4, enumC52192Pex5, enumC52192Pex6, enumC52192Pex7, enumC52192Pex8, enumC52192Pex9, enumC52192Pex10, enumC52192Pex11};
        A01 = enumC52192PexArr;
        A00 = AbstractC269016z.A00(enumC52192PexArr);
    }

    public EnumC52192Pex(String str, int i) {
    }

    public static EnumC52192Pex valueOf(String str) {
        return (EnumC52192Pex) Enum.valueOf(EnumC52192Pex.class, str);
    }

    public static EnumC52192Pex[] values() {
        return (EnumC52192Pex[]) A01.clone();
    }
}
