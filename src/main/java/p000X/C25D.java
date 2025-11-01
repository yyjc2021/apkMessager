package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.25D, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C25D {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C25D[] A01;
    public static final C25D A02;
    public static final C25D A03;
    public static final C25D A04;
    public static final C25D A05;
    public static final C25D A06;
    public static final C25D A07;
    public final int calendarMapping;
    public final String capitalizedDay;
    public final int msysValue;

    static {
        C25D c25d = new C25D(0, 7, "SUNDAY", 1, "SUNDAY");
        A04 = c25d;
        C25D c25d2 = new C25D(1, 1, "MONDAY", 2, "MONDAY");
        A03 = c25d2;
        C25D c25d3 = new C25D(2, 2, "TUESDAY", 3, "TUESDAY");
        A06 = c25d3;
        C25D c25d4 = new C25D(3, 3, "WEDNESDAY", 4, "WEDNESDAY");
        A07 = c25d4;
        C25D c25d5 = new C25D(4, 4, "THURSDAY", 5, "THURSDAY");
        A05 = c25d5;
        C25D c25d6 = new C25D(5, 5, "FRIDAY", 6, "FRIDAY");
        A02 = c25d6;
        C25D[] c25dArr = {c25d, c25d2, c25d3, c25d4, c25d5, c25d6, new C25D(6, 6, "SATURDAY", 7, "SATURDAY")};
        A01 = c25dArr;
        A00 = AbstractC269016z.A00(c25dArr);
    }

    public C25D(int i, int i2, String str, int i3, String str2) {
        this.capitalizedDay = str2;
        this.msysValue = i2;
        this.calendarMapping = i3;
    }

    public static C25D valueOf(String str) {
        return (C25D) Enum.valueOf(C25D.class, str);
    }

    public static C25D[] values() {
        return (C25D[]) A01.clone();
    }
}
