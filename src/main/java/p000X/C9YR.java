package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YR {
    public static final C9YR[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C9YR[] A02;
    public static final C9YR A03;
    public static final C9YR A04;
    public final float sizeDp;

    static {
        C9YR c9yr = new C9YR("LARGE", 0, 28.0f);
        A03 = c9yr;
        C9YR c9yr2 = new C9YR("SMALL", 1, 24.0f);
        A04 = c9yr2;
        C9YR[] c9yrArr = {c9yr, c9yr2};
        A02 = c9yrArr;
        C268916y c268916yA00 = AbstractC269016z.A00(c9yrArr);
        A01 = c268916yA00;
        A00 = (C9YR[]) c268916yA00.toArray(new C9YR[0]);
    }

    public C9YR(String str, int i, float f) {
        this.sizeDp = f;
    }

    public static C9YR valueOf(String str) {
        return (C9YR) Enum.valueOf(C9YR.class, str);
    }

    public static C9YR[] values() {
        return (C9YR[]) A02.clone();
    }
}
