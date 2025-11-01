package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YA, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YA[] A01;
    public static final C9YA A02;
    public static final C9YA A03;
    public static final C9YA A04;

    static {
        C9YA c9ya = new C9YA("MEMORY", 0);
        A03 = c9ya;
        C9YA c9ya2 = new C9YA("NETWORK", 1);
        A04 = c9ya2;
        C9YA c9ya3 = new C9YA("DISK", 2);
        A02 = c9ya3;
        C9YA[] c9yaArr = {c9ya, c9ya2, c9ya3};
        A01 = c9yaArr;
        A00 = AbstractC269016z.A00(c9yaArr);
    }

    public C9YA(String str, int i) {
    }

    public static C9YA valueOf(String str) {
        return (C9YA) Enum.valueOf(C9YA.class, str);
    }

    public static C9YA[] values() {
        return (C9YA[]) A01.clone();
    }
}
