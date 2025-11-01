package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25927CJz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25927CJz[] A01;
    public static final EnumC25927CJz A02;
    public static final EnumC25927CJz A03;
    public static final EnumC25927CJz A04;
    public static final EnumC25927CJz A05;

    static {
        EnumC25927CJz enumC25927CJz = new EnumC25927CJz("DEFAULT_COLLAPSED", 0);
        A02 = enumC25927CJz;
        EnumC25927CJz enumC25927CJz2 = new EnumC25927CJz("DEFAULT_EXPANDED", 1);
        A03 = enumC25927CJz2;
        EnumC25927CJz enumC25927CJz3 = new EnumC25927CJz("MOST_RECENT_COLLAPSED", 2);
        A04 = enumC25927CJz3;
        EnumC25927CJz enumC25927CJz4 = new EnumC25927CJz("MOST_RECENT_EXPANDED", 3);
        A05 = enumC25927CJz4;
        EnumC25927CJz[] enumC25927CJzArr = {enumC25927CJz, enumC25927CJz2, enumC25927CJz3, enumC25927CJz4};
        A01 = enumC25927CJzArr;
        A00 = AbstractC269016z.A00(enumC25927CJzArr);
    }

    public EnumC25927CJz(String str, int i) {
    }

    public static EnumC25927CJz valueOf(String str) {
        return (EnumC25927CJz) Enum.valueOf(EnumC25927CJz.class, str);
    }

    public static EnumC25927CJz[] values() {
        return (EnumC25927CJz[]) A01.clone();
    }
}
