package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.0ME, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0ME {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C0ME[] A01;
    public static final C0ME A02;
    public static final C0ME A03;
    public static final C0ME A04;
    public static final C0ME A05;
    public static final C0ME A06;
    public static final C0ME A07;
    public static final C0ME A08;

    static {
        C0ME c0me = new C0ME("RUNNING_CRITICAL", 0);
        A05 = c0me;
        C0ME c0me2 = new C0ME("RUNNING_MODERATE", 1);
        A07 = c0me2;
        C0ME c0me3 = new C0ME("RUNNING_LOW", 2);
        A06 = c0me3;
        C0ME c0me4 = new C0ME("BACKGROUND", 3);
        A02 = c0me4;
        C0ME c0me5 = new C0ME("MODERATE", 4);
        A04 = c0me5;
        C0ME c0me6 = new C0ME("COMPLETE", 5);
        A03 = c0me6;
        C0ME c0me7 = new C0ME("UI_HIDDEN", 6);
        A08 = c0me7;
        C0ME[] c0meArr = {c0me, c0me2, c0me3, c0me4, c0me5, c0me6, c0me7, new C0ME("JAVA_HEAP_ALMOST_FULL", 7)};
        A01 = c0meArr;
        A00 = AbstractC269016z.A00(c0meArr);
    }

    public static C0ME valueOf(String str) {
        return (C0ME) Enum.valueOf(C0ME.class, str);
    }

    public static C0ME[] values() {
        return (C0ME[]) A01.clone();
    }

    public C0ME(String str, int i) {
    }
}
