package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.HWy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC36521HWy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC36521HWy[] A01;
    public static final EnumC36521HWy A02;
    public static final EnumC36521HWy A03;
    public static final EnumC36521HWy A04;
    public static final EnumC36521HWy A05;
    public static final EnumC36521HWy A06;
    public static final EnumC36521HWy A07;
    public static final EnumC36521HWy A08;
    public static final EnumC36521HWy A09;
    public static final EnumC36521HWy A0A;
    public static final EnumC36521HWy A0B;
    public static final EnumC36521HWy A0C;
    public static final EnumC36521HWy A0D;
    public static final EnumC36521HWy A0E;
    public final int value;

    static {
        EnumC36521HWy enumC36521HWy = new EnumC36521HWy("UNKNOWN_VIDEO", 0, 0);
        A0E = enumC36521HWy;
        EnumC36521HWy enumC36521HWy2 = new EnumC36521HWy("REGULAR_VIDEO", 1, 1);
        A0B = enumC36521HWy2;
        EnumC36521HWy enumC36521HWy3 = new EnumC36521HWy("REGULAR_360_VIDEO", 2, 2);
        A0A = enumC36521HWy3;
        EnumC36521HWy enumC36521HWy4 = new EnumC36521HWy("LIVE_VIDEO", 3, 3);
        A05 = enumC36521HWy4;
        EnumC36521HWy enumC36521HWy5 = new EnumC36521HWy("PREVIOUSLY_LIVE_VIDEO", 4, 4);
        A09 = enumC36521HWy5;
        EnumC36521HWy enumC36521HWy6 = new EnumC36521HWy("ANIMATED_GIF_VIDEO", 5, 5);
        A02 = enumC36521HWy6;
        EnumC36521HWy enumC36521HWy7 = new EnumC36521HWy("LIVE_360_VIDEO", 6, 7);
        A03 = enumC36521HWy7;
        EnumC36521HWy enumC36521HWy8 = new EnumC36521HWy("PREVIOUSLY_LIVE_360_VIDEO", 7, 8);
        A07 = enumC36521HWy8;
        EnumC36521HWy enumC36521HWy9 = new EnumC36521HWy("PREVIEW_VIDEO", 8, 9);
        A06 = enumC36521HWy9;
        EnumC36521HWy enumC36521HWy10 = new EnumC36521HWy("TV", 9, 10);
        A0D = enumC36521HWy10;
        EnumC36521HWy enumC36521HWy11 = new EnumC36521HWy("LIVE_TV", 10, 11);
        A04 = enumC36521HWy11;
        EnumC36521HWy enumC36521HWy12 = new EnumC36521HWy("PREVIOUSLY_LIVE_TV", 11, 12);
        A08 = enumC36521HWy12;
        EnumC36521HWy enumC36521HWy13 = new EnumC36521HWy("SHORT_FORM_VIDEO", 12, 14);
        A0C = enumC36521HWy13;
        EnumC36521HWy[] enumC36521HWyArr = {enumC36521HWy, enumC36521HWy2, enumC36521HWy3, enumC36521HWy4, enumC36521HWy5, enumC36521HWy6, enumC36521HWy7, enumC36521HWy8, enumC36521HWy9, enumC36521HWy10, enumC36521HWy11, enumC36521HWy12, enumC36521HWy13};
        A01 = enumC36521HWyArr;
        A00 = AbstractC269016z.A00(enumC36521HWyArr);
    }

    public EnumC36521HWy(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC36521HWy valueOf(String str) {
        return (EnumC36521HWy) Enum.valueOf(EnumC36521HWy.class, str);
    }

    public static EnumC36521HWy[] values() {
        return (EnumC36521HWy[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.value);
    }
}
