package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6GG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6GG {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6GG[] A01;
    public static final C6GG A02;
    public static final C6GG A03;

    static {
        C6GG c6gg = new C6GG("DEFAULT", 0);
        A02 = c6gg;
        C6GG c6gg2 = new C6GG("HIGHLIGHTED", 1);
        A03 = c6gg2;
        C6GG[] c6ggArr = {c6gg, c6gg2};
        A01 = c6ggArr;
        A00 = AbstractC269016z.A00(c6ggArr);
    }

    public C6GG(String str, int i) {
    }

    public static C6GG valueOf(String str) {
        return (C6GG) Enum.valueOf(C6GG.class, str);
    }

    public static C6GG[] values() {
        return (C6GG[]) A01.clone();
    }
}
