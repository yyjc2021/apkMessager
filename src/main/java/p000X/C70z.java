package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.70z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70z {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C70z[] A01;
    public static final C70z A02;
    public static final C70z A03;
    public static final C70z A04;
    public static final C70z A05;
    public static final C70z A06;
    public static final C70z A07;
    public static final C70z A08;
    public static final C70z A09;
    public static final C70z A0A;
    public static final C70z A0B;

    static {
        C70z c70z = new C70z("COMPOSER", 0);
        A02 = c70z;
        C70z c70z2 = new C70z("COMPOSER_CONTEXTUAL_ALWAYS_ON", 1);
        A03 = c70z2;
        C70z c70z3 = new C70z("COMPOSER_CONTEXTUAL_ON_CLICK", 2);
        A04 = c70z3;
        C70z c70z4 = new C70z("TEXT_SELECTION", 3);
        A0B = c70z4;
        C70z c70z5 = new C70z("INLINE_PILLS", 4);
        A07 = c70z5;
        C70z c70z6 = new C70z("MARKETPLACE_CONTEXTUAL_PILL", 5);
        A0A = c70z6;
        C70z c70z7 = new C70z("LEFT_OUTSIDE_COMPOSER_EXPANDED", 6);
        A08 = c70z7;
        C70z c70z8 = new C70z("LEFT_OUTSIDE_COMPOSER_EXPANDED_CONTEXTUAL", 7);
        A09 = c70z8;
        C70z c70z9 = new C70z("FAB_FLYOUT", 8);
        A05 = c70z9;
        C70z c70z10 = new C70z("FAB_FLYOUT_CONTEXTUAL", 9);
        A06 = c70z10;
        C70z[] c70zArr = {c70z, c70z2, c70z3, c70z4, c70z5, c70z6, c70z7, c70z8, c70z9, c70z10};
        A01 = c70zArr;
        A00 = AbstractC269016z.A00(c70zArr);
    }

    public C70z(String str, int i) {
    }

    public static C70z valueOf(String str) {
        return (C70z) Enum.valueOf(C70z.class, str);
    }

    public static C70z[] values() {
        return (C70z[]) A01.clone();
    }
}
