package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46603MHl {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46603MHl[] A01;
    public static final EnumC46603MHl A02;
    public static final EnumC46603MHl A03;
    public static final EnumC46603MHl A04;
    public static final EnumC46603MHl A05;
    public static final EnumC46603MHl A06;
    public static final EnumC46603MHl A07;
    public static final EnumC46603MHl A08;
    public static final EnumC46603MHl A09;
    public static final EnumC46603MHl A0A;
    public final EnumC16870jG fbErrorReportImpact;

    static {
        EnumC46603MHl enumC46603MHl = new EnumC46603MHl(EnumC16870jG.LOGGING, "LOGGING", 0);
        A08 = enumC46603MHl;
        EnumC46603MHl enumC46603MHl2 = new EnumC46603MHl(EnumC16870jG.MEDIUM_SEVERITY, "MEDIUM_SEVERITY", 1);
        A09 = enumC46603MHl2;
        EnumC46603MHl enumC46603MHl3 = new EnumC46603MHl(EnumC16870jG.HIGH_SEVERITY, "HIGH_SEVERITY", 2);
        A06 = enumC46603MHl3;
        EnumC46603MHl enumC46603MHl4 = new EnumC46603MHl(EnumC16870jG.EXTREME_SEVERITY, "EXTREME_SEVERITY", 3);
        A03 = enumC46603MHl4;
        EnumC46603MHl enumC46603MHl5 = new EnumC46603MHl(EnumC16870jG.CRASH_LIKE, "CRASH_LIKE", 4);
        A02 = enumC46603MHl5;
        EnumC46603MHl enumC46603MHl6 = new EnumC46603MHl(EnumC16870jG.FAIL_FUNCTIONAL, "FAIL_FUNCTIONAL", 5);
        A05 = enumC46603MHl6;
        EnumC46603MHl enumC46603MHl7 = new EnumC46603MHl(EnumC16870jG.FAIL_CONTENT_CREATION, "FAIL_CONTENT_CREATION", 6);
        A04 = enumC46603MHl7;
        EnumC46603MHl enumC46603MHl8 = new EnumC46603MHl(EnumC16870jG.PRIVACY, "PRIVACY", 7);
        A0A = enumC46603MHl8;
        EnumC46603MHl enumC46603MHl9 = new EnumC46603MHl(EnumC16870jG.LEGACY, "LEGACY", 8);
        A07 = enumC46603MHl9;
        EnumC46603MHl[] enumC46603MHlArr = {enumC46603MHl, enumC46603MHl2, enumC46603MHl3, enumC46603MHl4, enumC46603MHl5, enumC46603MHl6, enumC46603MHl7, enumC46603MHl8, enumC46603MHl9, new EnumC46603MHl(EnumC16870jG.LEGACY_FAIL_HARDER, "LEGACY_FAIL_HARDER", 9)};
        A01 = enumC46603MHlArr;
        A00 = AbstractC269016z.A00(enumC46603MHlArr);
    }

    public EnumC46603MHl(EnumC16870jG enumC16870jG, String str, int i) {
        this.fbErrorReportImpact = enumC16870jG;
    }

    public static EnumC46603MHl valueOf(String str) {
        return (EnumC46603MHl) Enum.valueOf(EnumC46603MHl.class, str);
    }

    public static EnumC46603MHl[] values() {
        return (EnumC46603MHl[]) A01.clone();
    }
}
