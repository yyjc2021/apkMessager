package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39937IxK {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39937IxK[] A01;
    public static final EnumC39937IxK A02;
    public static final EnumC39937IxK A03;
    public static final EnumC39937IxK A04;
    public static final EnumC39937IxK A05;
    public final EnumC41571rt background;
    public final EnumC41571rt borderColor;
    public final boolean elevated;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A0I;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A0E;
        EnumC39937IxK enumC39937IxK = new EnumC39937IxK(enumC41571rt, enumC41571rt2, "SURFACE", 0, false);
        A05 = enumC39937IxK;
        EnumC39937IxK enumC39937IxK2 = new EnumC39937IxK(enumC41571rt, enumC41571rt2, "ELEVATED", 1, true);
        A02 = enumC39937IxK2;
        EnumC39937IxK enumC39937IxK3 = new EnumC39937IxK(EnumC41571rt.A0K, enumC41571rt2, "FLAT", 2, false);
        A03 = enumC39937IxK3;
        EnumC39937IxK enumC39937IxK4 = new EnumC39937IxK(EnumC41571rt.A0L, EnumC41571rt.A0F, "MEDIA", 3, false);
        A04 = enumC39937IxK4;
        EnumC39937IxK[] enumC39937IxKArr = {enumC39937IxK, enumC39937IxK2, enumC39937IxK3, enumC39937IxK4};
        A01 = enumC39937IxKArr;
        A00 = AbstractC269016z.A00(enumC39937IxKArr);
    }

    public EnumC39937IxK(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, String str, int i, boolean z) {
        this.background = enumC41571rt;
        this.borderColor = enumC41571rt2;
        this.elevated = z;
    }

    public static EnumC39937IxK valueOf(String str) {
        return (EnumC39937IxK) Enum.valueOf(EnumC39937IxK.class, str);
    }

    public static EnumC39937IxK[] values() {
        return (EnumC39937IxK[]) A01.clone();
    }
}
