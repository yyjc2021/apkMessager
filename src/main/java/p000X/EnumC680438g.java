package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.38g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC680438g {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC680438g[] A01;
    public static final EnumC680438g A02;
    public static final EnumC680438g A03;
    public static final EnumC680438g A04;

    static {
        EnumC680438g enumC680438g = new EnumC680438g("TIMEOUT", 0);
        A04 = enumC680438g;
        EnumC680438g enumC680438g2 = new EnumC680438g("REDIRECT", 1);
        A02 = enumC680438g2;
        EnumC680438g enumC680438g3 = new EnumC680438g("REDIRECT_WITH_TIMEOUT_FALLBACK", 2);
        A03 = enumC680438g3;
        EnumC680438g[] enumC680438gArr = {enumC680438g, enumC680438g2, enumC680438g3};
        A01 = enumC680438gArr;
        A00 = AbstractC269016z.A00(enumC680438gArr);
    }

    public EnumC680438g(String str, int i) {
    }

    public static EnumC680438g valueOf(String str) {
        return (EnumC680438g) Enum.valueOf(EnumC680438g.class, str);
    }

    public static EnumC680438g[] values() {
        return (EnumC680438g[]) A01.clone();
    }
}
