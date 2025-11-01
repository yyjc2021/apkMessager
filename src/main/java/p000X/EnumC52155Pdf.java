package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52155Pdf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52155Pdf[] A01;
    public static final EnumC52155Pdf A02;
    public static final EnumC52155Pdf A03;

    static {
        EnumC52155Pdf enumC52155Pdf = new EnumC52155Pdf("FROM_CAMERA_ROLL", 0);
        A02 = enumC52155Pdf;
        EnumC52155Pdf enumC52155Pdf2 = new EnumC52155Pdf("FROM_VIDEO_FRAME", 1);
        A03 = enumC52155Pdf2;
        EnumC52155Pdf[] enumC52155PdfArr = {enumC52155Pdf, enumC52155Pdf2, new EnumC52155Pdf("FROM_NETWORK_URI", 2)};
        A01 = enumC52155PdfArr;
        A00 = AbstractC269016z.A00(enumC52155PdfArr);
    }

    public EnumC52155Pdf(String str, int i) {
    }

    public static EnumC52155Pdf valueOf(String str) {
        return (EnumC52155Pdf) Enum.valueOf(EnumC52155Pdf.class, str);
    }

    public static EnumC52155Pdf[] values() {
        return (EnumC52155Pdf[]) A01.clone();
    }
}
