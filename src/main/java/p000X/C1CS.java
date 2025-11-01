package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1CS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1CS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C1CS[] A01;
    public static final C1CS A02;
    public static final C1CS A03;
    public static final C1CS A04;
    public static final C1CS A05;
    public final Integer dbValue;

    static {
        C1CS c1cs = new C1CS(null, "UNSET", 0);
        A05 = c1cs;
        C1CS c1cs2 = new C1CS(0, "NONE", 1);
        A04 = c1cs2;
        C1CS c1cs3 = new C1CS(1, "DATA_PRIVACY", 2);
        A02 = c1cs3;
        C1CS c1cs4 = new C1CS(2, "ENCRYPTED_THREAD", 3);
        A03 = c1cs4;
        C1CS[] c1csArr = {c1cs, c1cs2, c1cs3, c1cs4};
        A01 = c1csArr;
        A00 = AbstractC269016z.A00(c1csArr);
    }

    public C1CS(Integer num, String str, int i) {
        this.dbValue = num;
    }

    public static C1CS valueOf(String str) {
        return (C1CS) Enum.valueOf(C1CS.class, str);
    }

    public static C1CS[] values() {
        return (C1CS[]) A01.clone();
    }
}
