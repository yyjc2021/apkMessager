package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SXi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56820SXi implements U7c {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56820SXi[] A01;
    public static final EnumC56820SXi A02;
    public static final EnumC56820SXi A03;
    public static final EnumC56820SXi A04;
    public static final EnumC56820SXi A05;

    static {
        EnumC56820SXi enumC56820SXi = new EnumC56820SXi("Active", 0);
        A02 = enumC56820SXi;
        EnumC56820SXi enumC56820SXi2 = new EnumC56820SXi("ActiveParent", 1);
        A03 = enumC56820SXi2;
        EnumC56820SXi enumC56820SXi3 = new EnumC56820SXi("Captured", 2);
        A04 = enumC56820SXi3;
        EnumC56820SXi enumC56820SXi4 = new EnumC56820SXi("Inactive", 3);
        A05 = enumC56820SXi4;
        EnumC56820SXi[] enumC56820SXiArr = {enumC56820SXi, enumC56820SXi2, enumC56820SXi3, enumC56820SXi4};
        A01 = enumC56820SXiArr;
        A00 = AbstractC269016z.A00(enumC56820SXiArr);
    }

    public EnumC56820SXi(String str, int i) {
    }

    public static EnumC56820SXi valueOf(String str) {
        return (EnumC56820SXi) Enum.valueOf(EnumC56820SXi.class, str);
    }

    public static EnumC56820SXi[] values() {
        return (EnumC56820SXi[]) A01.clone();
    }

    @Override // p000X.U7c
    public boolean BXj() {
        int iOrdinal = ordinal();
        if (iOrdinal == 2 || iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1 || iOrdinal == 3) {
            return false;
        }
        throw C18N.A16();
    }
}
