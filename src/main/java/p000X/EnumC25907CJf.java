package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25907CJf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25907CJf[] A01;
    public static final EnumC25907CJf A02;
    public static final EnumC25907CJf A03;
    public static final EnumC25907CJf A04;

    static {
        EnumC25907CJf enumC25907CJf = new EnumC25907CJf("ADDED", 0);
        A02 = enumC25907CJf;
        EnumC25907CJf enumC25907CJf2 = new EnumC25907CJf("REMOVED", 1);
        A04 = enumC25907CJf2;
        EnumC25907CJf enumC25907CJf3 = new EnumC25907CJf("MAX_SELECTED_ERROR", 2);
        A03 = enumC25907CJf3;
        EnumC25907CJf[] enumC25907CJfArr = {enumC25907CJf, enumC25907CJf2, enumC25907CJf3, new EnumC25907CJf("NONE", 3)};
        A01 = enumC25907CJfArr;
        A00 = AbstractC269016z.A00(enumC25907CJfArr);
    }

    public EnumC25907CJf(String str, int i) {
    }

    public static EnumC25907CJf valueOf(String str) {
        return (EnumC25907CJf) Enum.valueOf(EnumC25907CJf.class, str);
    }

    public static EnumC25907CJf[] values() {
        return (EnumC25907CJf[]) A01.clone();
    }
}
