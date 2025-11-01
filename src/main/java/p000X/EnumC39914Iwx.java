package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39914Iwx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39914Iwx[] A01;
    public static final EnumC39914Iwx A02;
    public static final EnumC39914Iwx A03;
    public final EnumC39791Iuy fdsHierarchyLevel;
    public final EnumC39735Iu4 iconSize;

    static {
        EnumC39735Iu4 enumC39735Iu4 = EnumC39735Iu4.A02;
        EnumC39791Iuy enumC39791Iuy = EnumC39791Iuy.A03;
        EnumC39914Iwx enumC39914Iwx = new EnumC39914Iwx(enumC39791Iuy, enumC39735Iu4, "FULLSCREEN", 0);
        A02 = enumC39914Iwx;
        EnumC39914Iwx enumC39914Iwx2 = new EnumC39914Iwx(enumC39791Iuy, EnumC39735Iu4.A03, "IN_UNIT", 1);
        A03 = enumC39914Iwx2;
        EnumC39914Iwx[] enumC39914IwxArr = {enumC39914Iwx, enumC39914Iwx2};
        A01 = enumC39914IwxArr;
        A00 = AbstractC269016z.A00(enumC39914IwxArr);
    }

    public EnumC39914Iwx(EnumC39791Iuy enumC39791Iuy, EnumC39735Iu4 enumC39735Iu4, String str, int i) {
        this.iconSize = enumC39735Iu4;
        this.fdsHierarchyLevel = enumC39791Iuy;
    }

    public static EnumC39914Iwx valueOf(String str) {
        return (EnumC39914Iwx) Enum.valueOf(EnumC39914Iwx.class, str);
    }

    public static EnumC39914Iwx[] values() {
        return (EnumC39914Iwx[]) A01.clone();
    }
}
