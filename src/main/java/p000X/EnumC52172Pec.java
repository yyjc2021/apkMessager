package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pec, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52172Pec {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52172Pec[] A01;
    public static final EnumC52172Pec A02;
    public static final EnumC52172Pec A03;
    public static final EnumC52172Pec A04;
    public static final EnumC52172Pec A05;
    public static final EnumC52172Pec A06;

    static {
        EnumC52172Pec enumC52172Pec = new EnumC52172Pec("ICON", 0);
        A02 = enumC52172Pec;
        EnumC52172Pec enumC52172Pec2 = new EnumC52172Pec("IMAGE", 1);
        A03 = enumC52172Pec2;
        EnumC52172Pec enumC52172Pec3 = new EnumC52172Pec("VIDEO", 2);
        A05 = enumC52172Pec3;
        EnumC52172Pec enumC52172Pec4 = new EnumC52172Pec("VIDEO_AUTOPLAY", 3);
        A06 = enumC52172Pec4;
        EnumC52172Pec enumC52172Pec5 = new EnumC52172Pec("NONE", 4);
        A04 = enumC52172Pec5;
        EnumC52172Pec[] enumC52172PecArr = {enumC52172Pec, enumC52172Pec2, enumC52172Pec3, enumC52172Pec4, enumC52172Pec5};
        A01 = enumC52172PecArr;
        A00 = AbstractC269016z.A00(enumC52172PecArr);
    }

    public EnumC52172Pec(String str, int i) {
    }

    public static EnumC52172Pec valueOf(String str) {
        return (EnumC52172Pec) Enum.valueOf(EnumC52172Pec.class, str);
    }

    public static EnumC52172Pec[] values() {
        return (EnumC52172Pec[]) A01.clone();
    }
}
