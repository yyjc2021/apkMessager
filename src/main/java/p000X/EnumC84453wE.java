package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC84453wE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC84453wE[] A01;
    public static final EnumC84453wE A02;
    public static final EnumC84453wE A03;
    public static final EnumC84453wE A04;
    public final String text;

    static {
        EnumC84453wE enumC84453wE = new EnumC84453wE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
        A04 = enumC84453wE;
        EnumC84453wE enumC84453wE2 = new EnumC84453wE("NORMAL", 1, "NORMAL");
        A03 = enumC84453wE2;
        EnumC84453wE enumC84453wE3 = new EnumC84453wE("DARK", 2, "DARK");
        A02 = enumC84453wE3;
        EnumC84453wE[] enumC84453wEArr = {enumC84453wE, enumC84453wE2, enumC84453wE3, new EnumC84453wE("NONE", 3, "NONE")};
        A01 = enumC84453wEArr;
        A00 = AbstractC269016z.A00(enumC84453wEArr);
    }

    public EnumC84453wE(String str, int i, String str2) {
        this.text = str2;
    }

    public static EnumC84453wE valueOf(String str) {
        return (EnumC84453wE) Enum.valueOf(EnumC84453wE.class, str);
    }

    public static EnumC84453wE[] values() {
        return (EnumC84453wE[]) A01.clone();
    }
}
