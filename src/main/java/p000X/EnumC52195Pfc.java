package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52195Pfc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52195Pfc[] A01;
    public static final EnumC52195Pfc A02;
    public static final EnumC52195Pfc A03;
    public static final EnumC52195Pfc A04;
    public static final EnumC52195Pfc A05;
    public static final EnumC52195Pfc A06;
    public static final EnumC52195Pfc A07;
    public static final EnumC52195Pfc A08;
    public final String text;

    static {
        EnumC52195Pfc enumC52195Pfc = new EnumC52195Pfc("VIDEO", 0, "VIDEO");
        A08 = enumC52195Pfc;
        EnumC52195Pfc enumC52195Pfc2 = new EnumC52195Pfc("IMAGE", 1, "IMAGE");
        A05 = enumC52195Pfc2;
        EnumC52195Pfc enumC52195Pfc3 = new EnumC52195Pfc("OCULUS_IMAGE", 2, "OCULUS_IMAGE");
        A06 = enumC52195Pfc3;
        EnumC52195Pfc enumC52195Pfc4 = new EnumC52195Pfc("OCULUS_VIDEO", 3, "OCULUS_VIDEO");
        A07 = enumC52195Pfc4;
        EnumC52195Pfc enumC52195Pfc5 = new EnumC52195Pfc("APP_BINARY", 4, "APP_BINARY");
        A02 = enumC52195Pfc5;
        EnumC52195Pfc enumC52195Pfc6 = new EnumC52195Pfc("AUDIO", 5, "AUDIO");
        A03 = enumC52195Pfc6;
        EnumC52195Pfc enumC52195Pfc7 = new EnumC52195Pfc("FILE", 6, "FILE");
        A04 = enumC52195Pfc7;
        EnumC52195Pfc[] enumC52195PfcArr = {enumC52195Pfc, enumC52195Pfc2, enumC52195Pfc3, enumC52195Pfc4, enumC52195Pfc5, enumC52195Pfc6, enumC52195Pfc7, new EnumC52195Pfc("GIF", 7, "GIF")};
        A01 = enumC52195PfcArr;
        A00 = AbstractC269016z.A00(enumC52195PfcArr);
    }

    public EnumC52195Pfc(String str, int i, String str2) {
        this.text = str2;
    }

    public static EnumC52195Pfc valueOf(String str) {
        return (EnumC52195Pfc) Enum.valueOf(EnumC52195Pfc.class, str);
    }

    public static EnumC52195Pfc[] values() {
        return (EnumC52195Pfc[]) A01.clone();
    }
}
