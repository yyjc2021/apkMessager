package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39822IvT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39822IvT[] A01;
    public static final EnumC39822IvT A02;
    public static final EnumC39822IvT A03;
    public static final EnumC39822IvT A04;
    public static final EnumC39822IvT A05;
    public static final EnumC39822IvT A06;
    public static final EnumC39822IvT A07;

    static {
        EnumC39822IvT enumC39822IvT = new EnumC39822IvT("ON_SURFACE", 0);
        A07 = enumC39822IvT;
        EnumC39822IvT enumC39822IvT2 = new EnumC39822IvT("ON_COLOR", 1);
        A02 = enumC39822IvT2;
        EnumC39822IvT enumC39822IvT3 = new EnumC39822IvT("ON_MEDIA", 2);
        A03 = enumC39822IvT3;
        EnumC39822IvT enumC39822IvT4 = new EnumC39822IvT("ON_OVERLAY", 3);
        A04 = enumC39822IvT4;
        EnumC39822IvT enumC39822IvT5 = new EnumC39822IvT("ON_OVERLAY_LIGHT", 4);
        A06 = enumC39822IvT5;
        EnumC39822IvT enumC39822IvT6 = new EnumC39822IvT("ON_OVERLAY_EXTRA_LIGHT", 5);
        A05 = enumC39822IvT6;
        EnumC39822IvT[] enumC39822IvTArr = {enumC39822IvT, enumC39822IvT2, enumC39822IvT3, enumC39822IvT4, enumC39822IvT5, enumC39822IvT6};
        A01 = enumC39822IvTArr;
        A00 = AbstractC269016z.A00(enumC39822IvTArr);
    }

    public EnumC39822IvT(String str, int i) {
    }

    public static EnumC39822IvT valueOf(String str) {
        return (EnumC39822IvT) Enum.valueOf(EnumC39822IvT.class, str);
    }

    public static EnumC39822IvT[] values() {
        return (EnumC39822IvT[]) A01.clone();
    }
}
