package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.53D, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C53D {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C53D[] A01;
    public static final C53D A02;
    public static final C53D A03;
    public static final C53D A04;

    static {
        C53D c53d = new C53D("AUTO", 0);
        A02 = c53d;
        C53D c53d2 = new C53D("YES", 1);
        A04 = c53d2;
        C53D c53d3 = new C53D("NO", 2);
        A03 = c53d3;
        C53D[] c53dArr = {c53d, c53d2, c53d3};
        A01 = c53dArr;
        A00 = AbstractC269016z.A00(c53dArr);
    }

    public C53D(String str, int i) {
    }

    public static C53D valueOf(String str) {
        return (C53D) Enum.valueOf(C53D.class, str);
    }

    public static C53D[] values() {
        return (C53D[]) A01.clone();
    }
}
