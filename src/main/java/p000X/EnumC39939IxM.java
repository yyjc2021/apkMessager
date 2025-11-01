package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39939IxM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39939IxM[] A01;
    public static final EnumC39939IxM A02;
    public static final EnumC39939IxM A03;
    public static final EnumC39939IxM A04;
    public static final EnumC39939IxM A05;
    public static final EnumC39939IxM A06;
    public final AbstractC51872Rq closedTransition;
    public final AbstractC51872Rq openTransition;
    public final EnumC39937IxK style;

    static {
        EnumC39937IxK enumC39937IxK = EnumC39937IxK.A03;
        AbstractC51872Rq abstractC51872Rq = JK2.A01;
        AbstractC51872Rq abstractC51872Rq2 = JK2.A00;
        EnumC39939IxM enumC39939IxM = new EnumC39939IxM(enumC39937IxK, abstractC51872Rq, abstractC51872Rq2, "TRANSPARENT", 0);
        A06 = enumC39939IxM;
        AbstractC51872Rq abstractC51872Rq3 = JK2.A03;
        AbstractC51872Rq abstractC51872Rq4 = JK2.A02;
        EnumC39939IxM enumC39939IxM2 = new EnumC39939IxM(enumC39937IxK, abstractC51872Rq3, abstractC51872Rq4, "FLAT", 1);
        A03 = enumC39939IxM2;
        EnumC39939IxM enumC39939IxM3 = new EnumC39939IxM(EnumC39937IxK.A02, abstractC51872Rq, abstractC51872Rq2, "ELEVATED", 2);
        A02 = enumC39939IxM3;
        EnumC39939IxM enumC39939IxM4 = new EnumC39939IxM(EnumC39937IxK.A05, abstractC51872Rq3, abstractC51872Rq4, "SURFACE", 3);
        A05 = enumC39939IxM4;
        EnumC39939IxM enumC39939IxM5 = new EnumC39939IxM(EnumC39937IxK.A04, abstractC51872Rq3, abstractC51872Rq4, "MEDIA", 4);
        A04 = enumC39939IxM5;
        EnumC39939IxM[] enumC39939IxMArr = {enumC39939IxM, enumC39939IxM2, enumC39939IxM3, enumC39939IxM4, enumC39939IxM5};
        A01 = enumC39939IxMArr;
        A00 = AbstractC269016z.A00(enumC39939IxMArr);
    }

    public EnumC39939IxM(EnumC39937IxK enumC39937IxK, AbstractC51872Rq abstractC51872Rq, AbstractC51872Rq abstractC51872Rq2, String str, int i) {
        this.style = enumC39937IxK;
        this.openTransition = abstractC51872Rq;
        this.closedTransition = abstractC51872Rq2;
    }

    public static EnumC39939IxM valueOf(String str) {
        return (EnumC39939IxM) Enum.valueOf(EnumC39939IxM.class, str);
    }

    public static EnumC39939IxM[] values() {
        return (EnumC39939IxM[]) A01.clone();
    }
}
