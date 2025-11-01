package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6Ef, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Ef {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6Ef[] A01;
    public static final C6Ef A02;
    public static final C6Ef A03;
    public static final C6Ef A04;

    static {
        C6Ef c6Ef = new C6Ef("NONE", 0);
        A04 = c6Ef;
        C6Ef c6Ef2 = new C6Ef("DOWNLOAD", 1);
        A02 = c6Ef2;
        C6Ef c6Ef3 = new C6Ef("DOWNLOADING", 2);
        A03 = c6Ef3;
        C6Ef[] c6EfArr = {c6Ef, c6Ef2, c6Ef3, new C6Ef("FAILED_TO_DOWNLOAD", 3)};
        A01 = c6EfArr;
        A00 = AbstractC269016z.A00(c6EfArr);
    }

    public C6Ef(String str, int i) {
    }

    public static C6Ef valueOf(String str) {
        return (C6Ef) Enum.valueOf(C6Ef.class, str);
    }

    public static C6Ef[] values() {
        return (C6Ef[]) A01.clone();
    }
}
