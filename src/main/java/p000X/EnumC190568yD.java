package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8yD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC190568yD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC190568yD[] A01;
    public static final EnumC190568yD A02;
    public static final EnumC190568yD A03;
    public static final EnumC190568yD A04;
    public final boolean hasTopCard;
    public final boolean showShadowOnPhotos;
    public final EnumC190538yA stackStyle;

    static {
        EnumC190568yD enumC190568yD = new EnumC190568yD(EnumC190538yA.A03, "DEFAULT", 0, true, false);
        A02 = enumC190568yD;
        EnumC190538yA enumC190538yA = EnumC190538yA.A05;
        EnumC190568yD enumC190568yD2 = new EnumC190568yD(enumC190538yA, "SHARED_ALBUM", 1, false, true);
        A03 = enumC190568yD2;
        EnumC190568yD enumC190568yD3 = new EnumC190568yD(enumC190538yA, "SHARED_ALBUM_WITH_TOP_CARD", 2, true, false);
        A04 = enumC190568yD3;
        EnumC190568yD[] enumC190568yDArr = {enumC190568yD, enumC190568yD2, enumC190568yD3};
        A01 = enumC190568yDArr;
        A00 = AbstractC269016z.A00(enumC190568yDArr);
    }

    public EnumC190568yD(EnumC190538yA enumC190538yA, String str, int i, boolean z, boolean z2) {
        this.stackStyle = enumC190538yA;
        this.hasTopCard = z;
        this.showShadowOnPhotos = z2;
    }

    public static EnumC190568yD valueOf(String str) {
        return (EnumC190568yD) Enum.valueOf(EnumC190568yD.class, str);
    }

    public static EnumC190568yD[] values() {
        return (EnumC190568yD[]) A01.clone();
    }
}
