package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.82f, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82f {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C82f[] A01;
    public static final C82f A02;
    public static final C82f A03;

    static {
        C82f c82f = new C82f("TYPE_GQL_QUERY", 0);
        A02 = c82f;
        C82f c82f2 = new C82f("TYPE_OTHER", 1);
        A03 = c82f2;
        C82f[] c82fArr = {c82f, c82f2};
        A01 = c82fArr;
        A00 = AbstractC269016z.A00(c82fArr);
    }

    public C82f(String str, int i) {
    }

    public static C82f valueOf(String str) {
        return (C82f) Enum.valueOf(C82f.class, str);
    }

    public static C82f[] values() {
        return (C82f[]) A01.clone();
    }
}
