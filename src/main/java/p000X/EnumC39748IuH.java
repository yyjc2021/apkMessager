package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39748IuH {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39748IuH[] A01;
    public static final EnumC39748IuH A02;
    public static final EnumC39748IuH A03;

    static {
        EnumC39748IuH enumC39748IuH = new EnumC39748IuH("TEXT_WITH_SUPERSCRIPT", 0);
        A03 = enumC39748IuH;
        EnumC39748IuH enumC39748IuH2 = new EnumC39748IuH("IMAGE_WITH_TEXT", 1);
        A02 = enumC39748IuH2;
        EnumC39748IuH[] enumC39748IuHArr = {enumC39748IuH, enumC39748IuH2};
        A01 = enumC39748IuHArr;
        A00 = AbstractC269016z.A00(enumC39748IuHArr);
    }

    public EnumC39748IuH(String str, int i) {
    }

    public static EnumC39748IuH valueOf(String str) {
        return (EnumC39748IuH) Enum.valueOf(EnumC39748IuH.class, str);
    }

    public static EnumC39748IuH[] values() {
        return (EnumC39748IuH[]) A01.clone();
    }
}
