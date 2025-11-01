package p000X;

import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39949IxW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39949IxW[] A01;
    public static final EnumC39949IxW A02;
    public static final EnumC39949IxW A03;
    public final EnumC39753IuM betweenItemDecoration;
    public final EnumC39754IuN bubbleRenderStrategy;
    public final int categoryTitleTopPaddingDp;
    public final EnumC40033Iyx iconBackgroundColor;
    public final JAO itemConfig;

    static {
        EnumC39753IuM enumC39753IuM = EnumC39753IuM.A03;
        EnumC39754IuN enumC39754IuN = EnumC39754IuN.A02;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2v;
        EnumC39755IuO enumC39755IuO = EnumC39755IuO.A02;
        JAO jao = new JAO();
        jao.A03 = enumC39755IuO;
        jao.A01 = 32;
        jao.A00 = 12;
        jao.A02 = 60;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC39949IxW enumC39949IxW = new EnumC39949IxW(enumC40033Iyx, enumC39753IuM, enumC39754IuN, jao, "DEFAULT", 0, 0);
        A02 = enumC39949IxW;
        EnumC39753IuM enumC39753IuM2 = EnumC39753IuM.A02;
        EnumC39754IuN enumC39754IuN2 = EnumC39754IuN.A03;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A0h;
        EnumC39755IuO enumC39755IuO2 = EnumC39755IuO.A03;
        JAO jao2 = new JAO();
        jao2.A03 = enumC39755IuO2;
        jao2.A01 = 48;
        jao2.A00 = 16;
        jao2.A02 = 80;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC39949IxW enumC39949IxW2 = new EnumC39949IxW(enumC40033Iyx2, enumC39753IuM2, enumC39754IuN2, jao2, "REDESIGNED", 1, 16);
        A03 = enumC39949IxW2;
        EnumC39949IxW[] enumC39949IxWArr = {enumC39949IxW, enumC39949IxW2};
        A01 = enumC39949IxWArr;
        A00 = AbstractC269016z.A00(enumC39949IxWArr);
    }

    public EnumC39949IxW(EnumC40033Iyx enumC40033Iyx, EnumC39753IuM enumC39753IuM, EnumC39754IuN enumC39754IuN, JAO jao, String str, int i, int i2) {
        this.betweenItemDecoration = enumC39753IuM;
        this.bubbleRenderStrategy = enumC39754IuN;
        this.categoryTitleTopPaddingDp = i2;
        this.iconBackgroundColor = enumC40033Iyx;
        this.itemConfig = jao;
    }

    public static EnumC39949IxW valueOf(String str) {
        return (EnumC39949IxW) Enum.valueOf(EnumC39949IxW.class, str);
    }

    public static EnumC39949IxW[] values() {
        return (EnumC39949IxW[]) A01.clone();
    }
}
