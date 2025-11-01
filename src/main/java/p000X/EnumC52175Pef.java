package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pef, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52175Pef {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52175Pef[] A01;
    public static final EnumC52175Pef A02;
    public static final EnumC52175Pef A03;
    public static final EnumC52175Pef A04;
    public static final EnumC52175Pef A05;
    public static final EnumC52175Pef A06;
    public static final EnumC52175Pef A07;

    static {
        EnumC52175Pef enumC52175Pef = new EnumC52175Pef("ID_DETECTOR_BINARY", 0);
        A03 = enumC52175Pef;
        EnumC52175Pef enumC52175Pef2 = new EnumC52175Pef("ID_DETECTOR_MODEL", 1);
        A04 = enumC52175Pef2;
        EnumC52175Pef enumC52175Pef3 = new EnumC52175Pef("CREDIT_CARD_BINARY", 2);
        A02 = enumC52175Pef3;
        EnumC52175Pef enumC52175Pef4 = new EnumC52175Pef("OCR_DETECTOR_MODEL", 3);
        A06 = enumC52175Pef4;
        EnumC52175Pef enumC52175Pef5 = new EnumC52175Pef("OCR_RECOGNIZER_MODEL", 4);
        A07 = enumC52175Pef5;
        EnumC52175Pef enumC52175Pef6 = new EnumC52175Pef("OCR_CONFIGURATION", 5);
        A05 = enumC52175Pef6;
        EnumC52175Pef[] enumC52175PefArr = {enumC52175Pef, enumC52175Pef2, enumC52175Pef3, enumC52175Pef4, enumC52175Pef5, enumC52175Pef6};
        A01 = enumC52175PefArr;
        A00 = AbstractC269016z.A00(enumC52175PefArr);
    }

    public EnumC52175Pef(String str, int i) {
    }

    public static EnumC52175Pef valueOf(String str) {
        return (EnumC52175Pef) Enum.valueOf(EnumC52175Pef.class, str);
    }

    public static EnumC52175Pef[] values() {
        return (EnumC52175Pef[]) A01.clone();
    }
}
