package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.24Z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C24Z {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C24Z[] A01;
    public static final C24Z A02;
    public static final C24Z A03;
    public static final C24Z A04;

    static {
        C24Z c24z = new C24Z("NOT_LOCKED", 0);
        A04 = c24z;
        C24Z c24z2 = new C24Z("IN_LOCKED_VIEW", 1);
        A02 = c24z2;
        C24Z c24z3 = new C24Z("IN_LOCKED_VIEW_AND_BACKGROUND", 2);
        A03 = c24z3;
        C24Z[] c24zArr = {c24z, c24z2, c24z3};
        A01 = c24zArr;
        A00 = AbstractC269016z.A00(c24zArr);
    }

    public C24Z(String str, int i) {
    }

    public static C24Z valueOf(String str) {
        return (C24Z) Enum.valueOf(C24Z.class, str);
    }

    public static C24Z[] values() {
        return (C24Z[]) A01.clone();
    }
}
