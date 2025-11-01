package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGP {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGP[] A01;
    public static final MGP A02;
    public static final MGP A03;
    public static final MGP A04;
    public static final MGP A05;
    public static final MGP A06;

    static {
        MGP mgp = new MGP("GenerateRcFail", 0);
        A05 = mgp;
        MGP mgp2 = new MGP("EncryptionKeyDerivationFailed", 1);
        A04 = mgp2;
        MGP mgp3 = new MGP("EncryptionFail", 2);
        A03 = mgp3;
        MGP mgp4 = new MGP("UpsertPasskeyDataFail", 3);
        A06 = mgp4;
        MGP mgp5 = new MGP("CreateVdFail", 4);
        A02 = mgp5;
        MGP[] mgpArr = {mgp, mgp2, mgp3, mgp4, mgp5};
        A01 = mgpArr;
        A00 = AbstractC269016z.A00(mgpArr);
    }

    public MGP(String str, int i) {
    }

    public static MGP valueOf(String str) {
        return (MGP) Enum.valueOf(MGP.class, str);
    }

    public static MGP[] values() {
        return (MGP[]) A01.clone();
    }
}
