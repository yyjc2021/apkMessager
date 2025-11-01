package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.83N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C83N {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C83N[] A01;
    public static final C83N A02;
    public static final C83N A03;

    static {
        C83N c83n = new C83N("DEFAULT", 0);
        A02 = c83n;
        C83N c83n2 = new C83N("REPLY", 1);
        A03 = c83n2;
        C83N[] c83nArr = {c83n, c83n2};
        A01 = c83nArr;
        A00 = AbstractC269016z.A00(c83nArr);
    }

    public C83N(String str, int i) {
    }

    public static C83N valueOf(String str) {
        return (C83N) Enum.valueOf(C83N.class, str);
    }

    public static C83N[] values() {
        return (C83N[]) A01.clone();
    }
}
