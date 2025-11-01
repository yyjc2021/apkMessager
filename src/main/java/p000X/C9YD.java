package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YD[] A01;
    public static final C9YD A02;
    public static final C9YD A03;
    public static final C9YD A04;

    static {
        C9YD c9yd = new C9YD("HORIZONTAL", 0);
        A02 = c9yd;
        C9YD c9yd2 = new C9YD("VERTICAL_LIST", 1);
        A04 = c9yd2;
        C9YD c9yd3 = new C9YD("VERTICAL_COLUMN", 2);
        A03 = c9yd3;
        C9YD[] c9ydArr = {c9yd, c9yd2, c9yd3};
        A01 = c9ydArr;
        A00 = AbstractC269016z.A00(c9ydArr);
    }

    public C9YD(String str, int i) {
    }

    public static C9YD valueOf(String str) {
        return (C9YD) Enum.valueOf(C9YD.class, str);
    }

    public static C9YD[] values() {
        return (C9YD[]) A01.clone();
    }
}
