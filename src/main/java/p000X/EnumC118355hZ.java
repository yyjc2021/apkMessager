package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5hZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC118355hZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC118355hZ[] A01;
    public static final EnumC118355hZ A02;
    public static final EnumC118355hZ A03;
    public static final EnumC118355hZ A04;
    public static final EnumC118355hZ A05;
    public static final EnumC118355hZ A06;
    public static final EnumC118355hZ A07;
    public static final EnumC118355hZ A08;
    public final String value;

    static {
        EnumC118355hZ enumC118355hZ = new EnumC118355hZ("GIF", 0, "image/gif");
        A02 = enumC118355hZ;
        EnumC118355hZ enumC118355hZ2 = new EnumC118355hZ("JPG", 1, "image/jpeg");
        A03 = enumC118355hZ2;
        EnumC118355hZ enumC118355hZ3 = new EnumC118355hZ("MP4", 2, "video/mp4");
        A04 = enumC118355hZ3;
        EnumC118355hZ enumC118355hZ4 = new EnumC118355hZ("WEBP", 3, "image/webp");
        A08 = enumC118355hZ4;
        EnumC118355hZ enumC118355hZ5 = new EnumC118355hZ("PNG", 4, "image/png");
        A05 = enumC118355hZ5;
        EnumC118355hZ enumC118355hZ6 = new EnumC118355hZ("WEBM", 5, "video/webm");
        A07 = enumC118355hZ6;
        EnumC118355hZ enumC118355hZ7 = new EnumC118355hZ("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 6, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A06 = enumC118355hZ7;
        EnumC118355hZ[] enumC118355hZArr = {enumC118355hZ, enumC118355hZ2, enumC118355hZ3, enumC118355hZ4, enumC118355hZ5, enumC118355hZ6, enumC118355hZ7};
        A01 = enumC118355hZArr;
        A00 = AbstractC269016z.A00(enumC118355hZArr);
    }

    public EnumC118355hZ(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC118355hZ valueOf(String str) {
        return (EnumC118355hZ) Enum.valueOf(EnumC118355hZ.class, str);
    }

    public static EnumC118355hZ[] values() {
        return (EnumC118355hZ[]) A01.clone();
    }
}
