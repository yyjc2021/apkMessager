package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.82e, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82e {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C82e[] A01;
    public static final C82e A02;
    public static final C82e A03;
    public static final C82e A04;
    public final C82f stepType;

    static {
        C82f c82f = C82f.A02;
        C82e c82e = new C82e(c82f, "BANNER_QUERY", 0);
        A02 = c82e;
        C82e c82e2 = new C82e(c82f, "COMPOSER_BLOCK_QUERY", 1);
        A03 = c82e2;
        C82e c82e3 = new C82e(C82f.A03, "DATA_MODEL_PROCESSED", 2);
        A04 = c82e3;
        C82e[] c82eArr = {c82e, c82e2, c82e3};
        A01 = c82eArr;
        A00 = AbstractC269016z.A00(c82eArr);
    }

    public C82e(C82f c82f, String str, int i) {
        this.stepType = c82f;
    }

    public static C82e valueOf(String str) {
        return (C82e) Enum.valueOf(C82e.class, str);
    }

    public static C82e[] values() {
        return (C82e[]) A01.clone();
    }
}
