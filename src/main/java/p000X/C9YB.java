package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YB[] A01;
    public static final C9YB A02;
    public static final C9YB A03;
    public static final C9YB A04;

    static {
        C9YB c9yb = new C9YB("WATCH_FEED", 0);
        A04 = c9yb;
        C9YB c9yb2 = new C9YB("FB_SHORTS", 1);
        A02 = c9yb2;
        C9YB c9yb3 = new C9YB("UNKOWN", 2);
        A03 = c9yb3;
        C9YB[] c9ybArr = {c9yb, c9yb2, c9yb3};
        A01 = c9ybArr;
        A00 = AbstractC269016z.A00(c9ybArr);
    }

    public C9YB(String str, int i) {
    }

    public static C9YB valueOf(String str) {
        return (C9YB) Enum.valueOf(C9YB.class, str);
    }

    public static C9YB[] values() {
        return (C9YB[]) A01.clone();
    }
}
