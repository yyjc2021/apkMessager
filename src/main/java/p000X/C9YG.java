package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YG[] A01;
    public static final C9YG A02;
    public static final C9YG A03;
    public static final C9YG A04;

    static {
        C9YG c9yg = new C9YG("PLAYING", 0);
        A03 = c9yg;
        C9YG c9yg2 = new C9YG("STOPPED", 1);
        A04 = c9yg2;
        C9YG c9yg3 = new C9YG("LOADING", 2);
        A02 = c9yg3;
        C9YG[] c9ygArr = {c9yg, c9yg2, c9yg3};
        A01 = c9ygArr;
        A00 = AbstractC269016z.A00(c9ygArr);
    }

    public C9YG(String str, int i) {
    }

    public static C9YG valueOf(String str) {
        return (C9YG) Enum.valueOf(C9YG.class, str);
    }

    public static C9YG[] values() {
        return (C9YG[]) A01.clone();
    }
}
