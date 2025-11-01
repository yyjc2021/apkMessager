package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YY[] A01;
    public static final C9YY A02;
    public static final C9YY A03;
    public static final C9YY A04;
    public static final C9YY A05;
    public static final C9YY A06;
    public static final C9YY A07;
    public static final C9YY A08;
    public static final C9YY A09;
    public static final C9YY A0A;
    public static final C9YY A0B;
    public static final C9YY A0C;
    public static final C9YY A0D;
    public static final C9YY A0E;
    public final EnumC179168bY category;

    static {
        C9YY c9yy = new C9YY(EnumC179168bY.A07, "MISLEADING_NEWS", 0);
        A09 = c9yy;
        C9YY c9yy2 = new C9YY(EnumC179168bY.A06, "MISSING_CONTEXT", 1);
        A0A = c9yy2;
        C9YY c9yy3 = new C9YY(EnumC179168bY.A03, "ALTERED_MEDIA", 2);
        A03 = c9yy3;
        EnumC179168bY enumC179168bY = EnumC179168bY.A08;
        C9YY c9yy4 = new C9YY(enumC179168bY, "CHILD_ABUSE", 3);
        A04 = c9yy4;
        C9YY c9yy5 = new C9YY(enumC179168bY, "CRUEL", 4);
        A05 = c9yy5;
        C9YY c9yy6 = new C9YY(enumC179168bY, "SENSITIVE", 5);
        A0B = c9yy6;
        C9YY c9yy7 = new C9YY(enumC179168bY, "VIOLENCE", 6);
        A0C = c9yy7;
        EnumC179168bY enumC179168bY2 = EnumC179168bY.A05;
        C9YY c9yy8 = new C9YY(enumC179168bY2, "FALSE_NEWS", 7);
        A07 = c9yy8;
        C9YY c9yy9 = new C9YY(enumC179168bY2, "GRAPHIC_MISINFO", 8);
        A08 = c9yy9;
        C9YY c9yy10 = new C9YY(enumC179168bY2, "WIDELY_DEBUNKED_HOAX_COVID", 9);
        A0D = c9yy10;
        C9YY c9yy11 = new C9YY(enumC179168bY2, "WIDELY_DEBUNKED_HOAX_VACCINE", 10);
        A0E = c9yy11;
        C9YY c9yy12 = new C9YY(EnumC179168bY.A02, "AI_GENERATED_CONTENT", 11);
        A02 = c9yy12;
        C9YY c9yy13 = new C9YY(EnumC179168bY.A04, "DEFAULT", 12);
        A06 = c9yy13;
        C9YY[] c9yyArr = {c9yy, c9yy2, c9yy3, c9yy4, c9yy5, c9yy6, c9yy7, c9yy8, c9yy9, c9yy10, c9yy11, c9yy12, c9yy13};
        A01 = c9yyArr;
        A00 = AbstractC269016z.A00(c9yyArr);
    }

    public C9YY(EnumC179168bY enumC179168bY, String str, int i) {
        this.category = enumC179168bY;
    }

    public static C9YY valueOf(String str) {
        return (C9YY) Enum.valueOf(C9YY.class, str);
    }

    @NeverInline
    public static C9YY[] values() {
        return (C9YY[]) A01.clone();
    }
}
