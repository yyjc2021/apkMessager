package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.93O, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C93O {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C93O[] A01;
    public static final C93O A02;
    public static final C93O A03;
    public static final C93O A04;

    static {
        C93O c93o = new C93O("ENABLED", 0);
        A03 = c93o;
        C93O c93o2 = new C93O("PAUSED", 1);
        A04 = c93o2;
        C93O c93o3 = new C93O("DISABLED", 2);
        A02 = c93o3;
        C93O[] c93oArr = {c93o, c93o2, c93o3};
        A01 = c93oArr;
        A00 = AbstractC269016z.A00(c93oArr);
    }

    public C93O(String str, int i) {
    }

    public static C93O valueOf(String str) {
        return (C93O) Enum.valueOf(C93O.class, str);
    }

    public static C93O[] values() {
        return (C93O[]) A01.clone();
    }
}
