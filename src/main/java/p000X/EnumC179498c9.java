package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8c9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC179498c9 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC179498c9[] A01;
    public static final EnumC179498c9 A02;
    public static final EnumC179498c9 A03;
    public static final EnumC179498c9 A04;
    public final boolean mergeWithBottom;
    public final boolean mergeWithTop;

    static {
        EnumC179498c9 enumC179498c9 = new EnumC179498c9("WITH_NONE", 0, false, false);
        A03 = enumC179498c9;
        EnumC179498c9 enumC179498c92 = new EnumC179498c9("WITH_TOP", 1, true, false);
        A04 = enumC179498c92;
        EnumC179498c9 enumC179498c93 = new EnumC179498c9("WITH_BOTTOM", 2, false, true);
        A02 = enumC179498c93;
        EnumC179498c9[] enumC179498c9Arr = {enumC179498c9, enumC179498c92, enumC179498c93, new EnumC179498c9("WITH_BOTH", 3, true, true)};
        A01 = enumC179498c9Arr;
        A00 = AbstractC269016z.A00(enumC179498c9Arr);
    }

    public EnumC179498c9(String str, int i, boolean z, boolean z2) {
        this.mergeWithTop = z;
        this.mergeWithBottom = z2;
    }

    public static EnumC179498c9 valueOf(String str) {
        return (EnumC179498c9) Enum.valueOf(EnumC179498c9.class, str);
    }

    public static EnumC179498c9[] values() {
        return (EnumC179498c9[]) A01.clone();
    }
}
