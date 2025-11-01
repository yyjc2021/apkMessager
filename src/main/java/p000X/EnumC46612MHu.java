package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46612MHu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46612MHu[] A01;
    public static final EnumC46612MHu A02;
    public static final EnumC46612MHu A03;
    public final MHX darkTheme;
    public final MHX lightTheme;

    static {
        EnumC46612MHu enumC46612MHu = new EnumC46612MHu(MHX.A04, MHX.A02, "GEO_1", 0);
        A02 = enumC46612MHu;
        EnumC46612MHu enumC46612MHu2 = new EnumC46612MHu(MHX.A05, MHX.A03, "GEO_2", 1);
        A03 = enumC46612MHu2;
        EnumC46612MHu[] enumC46612MHuArr = {enumC46612MHu, enumC46612MHu2};
        A01 = enumC46612MHuArr;
        A00 = AbstractC269016z.A00(enumC46612MHuArr);
    }

    public EnumC46612MHu(MHX mhx, MHX mhx2, String str, int i) {
        this.lightTheme = mhx;
        this.darkTheme = mhx2;
    }

    public static EnumC46612MHu valueOf(String str) {
        return (EnumC46612MHu) Enum.valueOf(EnumC46612MHu.class, str);
    }

    public static EnumC46612MHu[] values() {
        return (EnumC46612MHu[]) A01.clone();
    }
}
