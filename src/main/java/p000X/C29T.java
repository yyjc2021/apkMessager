package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.29T, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C29T {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C29T[] A01;
    public static final C29T A02;
    public static final C29T A03;
    public static final C29T A04;
    public static final C29T A05;
    public static final C29T A06;
    public static final C29T A07;
    public static final C29T A08;
    public static final C29T A09;
    public static final C29T A0A;
    public static final C29T A0B;
    public static final C29T A0C;
    public static final C29T A0D;
    public static final C29T A0E;

    static {
        C29T c29t = new C29T("HEADLINE_1", 0);
        A06 = c29t;
        C29T c29t2 = new C29T("HEADLINE_2", 1);
        A07 = c29t2;
        C29T c29t3 = new C29T("HEADLINE_3", 2);
        A08 = c29t3;
        C29T c29t4 = new C29T("TITLE_1", 3);
        A0C = c29t4;
        C29T c29t5 = new C29T("TITLE_1_EMPHASIZED", 4);
        A0D = c29t5;
        C29T c29t6 = new C29T("TITLE_2", 5);
        A0E = c29t6;
        C29T c29t7 = new C29T("LABEL", 6);
        A09 = c29t7;
        C29T c29t8 = new C29T("BODY_1", 7);
        A02 = c29t8;
        C29T c29t9 = new C29T("BODY_1_EMPHASIZED", 8);
        A03 = c29t9;
        C29T c29t10 = new C29T("BODY_2", 9);
        A04 = c29t10;
        C29T c29t11 = new C29T("BODY_2_EMPHASIZED", 10);
        A05 = c29t11;
        C29T c29t12 = new C29T("META_1", 11);
        A0A = c29t12;
        C29T c29t13 = new C29T("META_2", 12);
        A0B = c29t13;
        C29T[] c29tArr = {c29t, c29t2, c29t3, c29t4, c29t5, c29t6, c29t7, c29t8, c29t9, c29t10, c29t11, c29t12, c29t13};
        A01 = c29tArr;
        A00 = AbstractC269016z.A00(c29tArr);
    }

    public C29T(String str, int i) {
    }

    public static C29T valueOf(String str) {
        return (C29T) Enum.valueOf(C29T.class, str);
    }

    public static C29T[] values() {
        return (C29T[]) A01.clone();
    }
}
