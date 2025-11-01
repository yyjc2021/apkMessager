package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.74E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C74E {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C74E[] A01;
    public static final C74E A02;
    public static final C74E A03;
    public static final C74E A04;
    public static final C74E A05;

    static {
        C74E c74e = new C74E("TEXT_NULL", 0);
        A03 = c74e;
        C74E c74e2 = new C74E("VOICE_NULL", 1);
        A05 = c74e2;
        C74E c74e3 = new C74E("TEXT", 2);
        A02 = c74e3;
        C74E c74e4 = new C74E("VOICE", 3);
        A04 = c74e4;
        C74E[] c74eArr = {c74e, c74e2, c74e3, c74e4};
        A01 = c74eArr;
        A00 = AbstractC269016z.A00(c74eArr);
    }

    public C74E(String str, int i) {
    }

    public static C74E valueOf(String str) {
        return (C74E) Enum.valueOf(C74E.class, str);
    }

    public static C74E[] values() {
        return (C74E[]) A01.clone();
    }

    public final CK0 A00() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return CK0.A03;
        }
        if (iOrdinal == 1) {
            return CK0.A05;
        }
        if (iOrdinal == 2) {
            return CK0.A02;
        }
        if (iOrdinal == 3) {
            return CK0.A04;
        }
        throw C18N.A16();
    }

    public final boolean A01() {
        return this == A03 || this == A05;
    }

    public final boolean A02() {
        return this == A04 || this == A05;
    }
}
