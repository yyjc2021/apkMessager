package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC183138jc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC183138jc[] A01;
    public static final EnumC183138jc A02;
    public static final EnumC183138jc A03;
    public static final EnumC183138jc A04;
    public final int captionBodyType;
    public final EnumC34131dQ migIconName;

    static {
        EnumC183138jc enumC183138jc = new EnumC183138jc(null, "DEFAULT", 0, 0);
        A03 = enumC183138jc;
        EnumC183138jc enumC183138jc2 = new EnumC183138jc(EnumC34131dQ.A3u, "AI_AGENT", 1, 1);
        A02 = enumC183138jc2;
        EnumC183138jc enumC183138jc3 = new EnumC183138jc(EnumC34131dQ.A0x, "VERIFIED_BADGE", 2, 2);
        A04 = enumC183138jc3;
        EnumC183138jc[] enumC183138jcArr = {enumC183138jc, enumC183138jc2, enumC183138jc3};
        A01 = enumC183138jcArr;
        A00 = AbstractC269016z.A00(enumC183138jcArr);
    }

    public EnumC183138jc(EnumC34131dQ enumC34131dQ, String str, int i, int i2) {
        this.migIconName = enumC34131dQ;
        this.captionBodyType = i2;
    }

    public static EnumC183138jc valueOf(String str) {
        return (EnumC183138jc) Enum.valueOf(EnumC183138jc.class, str);
    }

    public static EnumC183138jc[] values() {
        return (EnumC183138jc[]) A01.clone();
    }
}
