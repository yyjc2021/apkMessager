package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8BI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8BI {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8BI[] A01;
    public static final C8BI A02;
    public static final C8BI A03;

    static {
        C8BI c8bi = new C8BI("CALL_STARTED", 0);
        A03 = c8bi;
        C8BI c8bi2 = new C8BI("CALL_ABORTED", 1);
        A02 = c8bi2;
        C8BI[] c8biArr = {c8bi, c8bi2};
        A01 = c8biArr;
        A00 = AbstractC269016z.A00(c8biArr);
    }

    public C8BI(String str, int i) {
    }

    public static C8BI valueOf(String str) {
        return (C8BI) Enum.valueOf(C8BI.class, str);
    }

    public static C8BI[] values() {
        return (C8BI[]) A01.clone();
    }
}
