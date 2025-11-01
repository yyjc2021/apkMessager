package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2DG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2DG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C2DG[] A01;
    public static final C2DG A02;
    public static final C2DG A03;
    public static final C2DG A04;
    public static final C2DG A05;

    static {
        C2DG c2dg = new C2DG("DEFAULT_JAVA_HEAP_PERCENTAGE", 0);
        A03 = c2dg;
        C2DG c2dg2 = new C2DG("NOOP_STRATEGY", 1);
        A04 = c2dg2;
        C2DG c2dg3 = new C2DG("CONFIGURABLE_JAVA_HEAP_PERCENTAGE", 2);
        A02 = c2dg3;
        C2DG c2dg4 = new C2DG("RSS_TO_DEVICE_MEMORY", 3);
        A05 = c2dg4;
        C2DG[] c2dgArr = {c2dg, c2dg2, c2dg3, c2dg4, new C2DG("COMPOSITE_JAVA_HEAP_AND_RSS", 4)};
        A01 = c2dgArr;
        A00 = AbstractC269016z.A00(c2dgArr);
    }

    public C2DG(String str, int i) {
    }

    public static C2DG valueOf(String str) {
        return (C2DG) Enum.valueOf(C2DG.class, str);
    }

    public static C2DG[] values() {
        return (C2DG[]) A01.clone();
    }
}
