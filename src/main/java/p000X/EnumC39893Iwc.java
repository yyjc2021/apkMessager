package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39893Iwc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39893Iwc[] A01;
    public static final EnumC39893Iwc A02;
    public static final EnumC39893Iwc A03;
    public static final EnumC39893Iwc A04;
    public static final EnumC39893Iwc A05;
    public static final EnumC39893Iwc A06;
    public final int value;

    static {
        EnumC39893Iwc enumC39893Iwc = new EnumC39893Iwc("FAILURE", 0, 1);
        A02 = enumC39893Iwc;
        EnumC39893Iwc enumC39893Iwc2 = new EnumC39893Iwc("INVALID_MANIFEST", 1, 2);
        A03 = enumC39893Iwc2;
        EnumC39893Iwc enumC39893Iwc3 = new EnumC39893Iwc("NEED_MANIFEST", 2, 3);
        A06 = enumC39893Iwc3;
        EnumC39893Iwc enumC39893Iwc4 = new EnumC39893Iwc("INVALID_PEER", 3, 4);
        A04 = enumC39893Iwc4;
        EnumC39893Iwc enumC39893Iwc5 = new EnumC39893Iwc("MANIFEST_OUT_OF_DATE", 4, 5);
        A05 = enumC39893Iwc5;
        EnumC39893Iwc[] enumC39893IwcArr = {enumC39893Iwc, enumC39893Iwc2, enumC39893Iwc3, enumC39893Iwc4, enumC39893Iwc5};
        A01 = enumC39893IwcArr;
        A00 = AbstractC269016z.A00(enumC39893IwcArr);
    }

    public EnumC39893Iwc(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC39893Iwc valueOf(String str) {
        return (EnumC39893Iwc) Enum.valueOf(EnumC39893Iwc.class, str);
    }

    public static EnumC39893Iwc[] values() {
        return (EnumC39893Iwc[]) A01.clone();
    }
}
