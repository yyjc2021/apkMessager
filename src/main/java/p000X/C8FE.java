package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8FE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8FE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8FE[] A01;
    public static final C8FE A02;
    public static final C8FE A03;
    public static final C8FE A04;

    static {
        C8FE c8fe = new C8FE("GRANTED", 0);
        A04 = c8fe;
        C8FE c8fe2 = new C8FE("DENIED", 1);
        A02 = c8fe2;
        C8FE c8fe3 = new C8FE("DENIED_BUT_CALL_START_ALLOWED", 2);
        A03 = c8fe3;
        C8FE[] c8feArr = {c8fe, c8fe2, c8fe3};
        A01 = c8feArr;
        A00 = AbstractC269016z.A00(c8feArr);
    }

    public C8FE(String str, int i) {
    }

    public static C8FE valueOf(String str) {
        return (C8FE) Enum.valueOf(C8FE.class, str);
    }

    public static C8FE[] values() {
        return (C8FE[]) A01.clone();
    }
}
