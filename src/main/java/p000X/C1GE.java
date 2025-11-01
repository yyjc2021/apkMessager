package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1GE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1GE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C1GE[] A01;
    public static final C1GE A02;
    public static final C1GE A03;

    static {
        C1GE c1ge = new C1GE("NONE", 0);
        A02 = c1ge;
        C1GE c1ge2 = new C1GE("REBIND", 1);
        A03 = c1ge2;
        C1GE[] c1geArr = {c1ge, c1ge2};
        A01 = c1geArr;
        A00 = AbstractC269016z.A00(c1geArr);
    }

    public C1GE(String str, int i) {
    }

    public static C1GE valueOf(String str) {
        return (C1GE) Enum.valueOf(C1GE.class, str);
    }

    public static C1GE[] values() {
        return (C1GE[]) A01.clone();
    }
}
