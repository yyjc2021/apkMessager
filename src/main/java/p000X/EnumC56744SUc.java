package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56744SUc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56744SUc[] A01;
    public static final EnumC56744SUc A02;
    public static final EnumC56744SUc A03;
    public static final EnumC56744SUc A04;
    public static final EnumC56744SUc A05;
    public static final EnumC56744SUc A06;
    public final int value;

    static {
        EnumC56744SUc enumC56744SUc = new EnumC56744SUc("INDEX_MESSAGE_TYPE_0", 0, 0);
        A06 = enumC56744SUc;
        EnumC56744SUc enumC56744SUc2 = new EnumC56744SUc("INDEX_MEDIA_ID_0", 1, 1);
        A02 = enumC56744SUc2;
        EnumC56744SUc enumC56744SUc3 = new EnumC56744SUc("INDEX_MEDIA_ID_1", 2, 2);
        A03 = enumC56744SUc3;
        EnumC56744SUc enumC56744SUc4 = new EnumC56744SUc("INDEX_MEDIA_ID_2", 3, 3);
        A04 = enumC56744SUc4;
        EnumC56744SUc enumC56744SUc5 = new EnumC56744SUc("INDEX_MEDIA_ID_3", 4, 4);
        A05 = enumC56744SUc5;
        EnumC56744SUc[] enumC56744SUcArr = {enumC56744SUc, enumC56744SUc2, enumC56744SUc3, enumC56744SUc4, enumC56744SUc5};
        A01 = enumC56744SUcArr;
        A00 = AbstractC269016z.A00(enumC56744SUcArr);
    }

    public EnumC56744SUc(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC56744SUc valueOf(String str) {
        return (EnumC56744SUc) Enum.valueOf(EnumC56744SUc.class, str);
    }

    public static EnumC56744SUc[] values() {
        return (EnumC56744SUc[]) A01.clone();
    }
}
