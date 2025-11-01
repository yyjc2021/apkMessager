package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGM[] A01;
    public static final MGM A02;
    public static final MGM A03;
    public static final MGM A04;
    public static final MGM A05;
    public static final MGM A06;

    static {
        MGM mgm = new MGM("PROMPTED_SYSTEM_AUTOFILL", 0);
        A06 = mgm;
        MGM mgm2 = new MGM("ACCEPTED_SYSTEM_AUTOFILL", 1);
        A02 = mgm2;
        MGM mgm3 = new MGM("DECLINED_SYSTEM_AUTOFILL", 2);
        A04 = mgm3;
        MGM mgm4 = new MGM("NOT_PROMPTED_SYSTEM_AUTOFILL", 3);
        A05 = mgm4;
        MGM mgm5 = new MGM("AUTOFILL_MANAGER_CANCEL_SUCCESS", 4);
        A03 = mgm5;
        MGM[] mgmArr = {mgm, mgm2, mgm3, mgm4, mgm5, new MGM("AUTOFILL_MANAGER_CANCEL_FAILURE", 5)};
        A01 = mgmArr;
        A00 = AbstractC269016z.A00(mgmArr);
    }

    public MGM(String str, int i) {
    }

    public static MGM valueOf(String str) {
        return (MGM) Enum.valueOf(MGM.class, str);
    }

    public static MGM[] values() {
        return (MGM[]) A01.clone();
    }
}
