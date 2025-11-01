package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.26O, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C26O {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C26O[] A01;
    public static final C26O A02;
    public static final C26O A03;

    static {
        C26O c26o = new C26O("APP_USE", 0);
        A03 = c26o;
        C26O c26o2 = new C26O("ALWAYS", 1);
        A02 = c26o2;
        C26O[] c26oArr = {c26o, c26o2};
        A01 = c26oArr;
        A00 = AbstractC269016z.A00(c26oArr);
    }

    public C26O(String str, int i) {
    }

    public static C26O valueOf(String str) {
        return (C26O) Enum.valueOf(C26O.class, str);
    }

    public static C26O[] values() {
        return (C26O[]) A01.clone();
    }
}
