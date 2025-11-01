package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39759IuS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39759IuS[] A01;
    public static final EnumC39759IuS A02;
    public static final EnumC39759IuS A03;

    static {
        EnumC39759IuS enumC39759IuS = new EnumC39759IuS("FX_LINKAGE_CACHE", 0);
        A02 = enumC39759IuS;
        EnumC39759IuS enumC39759IuS2 = new EnumC39759IuS("FX_LINKAGE_CACHE_SWITCHER", 1);
        A03 = enumC39759IuS2;
        EnumC39759IuS[] enumC39759IuSArr = {enumC39759IuS, enumC39759IuS2};
        A01 = enumC39759IuSArr;
        A00 = AbstractC269016z.A00(enumC39759IuSArr);
    }

    public EnumC39759IuS(String str, int i) {
    }

    public static EnumC39759IuS valueOf(String str) {
        return (EnumC39759IuS) Enum.valueOf(EnumC39759IuS.class, str);
    }

    public static EnumC39759IuS[] values() {
        return (EnumC39759IuS[]) A01.clone();
    }
}
