package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKL[] A01;
    public static final CKL A02;
    public static final CKL A03;
    public static final CKL A04;
    public static final CKL A05;
    public static final CKL A06;
    public static final CKL A07;
    public static final CKL A08;
    public static final CKL A09;

    static {
        CKL ckl = new CKL("Pin", 0);
        A07 = ckl;
        CKL ckl2 = new CKL("OTC", 1);
        A05 = ckl2;
        CKL ckl3 = new CKL("Skip", 2);
        A09 = ckl3;
        CKL ckl4 = new CKL("FortyDigitCode", 3);
        A02 = ckl4;
        CKL ckl5 = new CKL("ResetPin", 4);
        A08 = ckl5;
        CKL ckl6 = new CKL("GDrive", 5);
        A03 = ckl6;
        CKL ckl7 = new CKL("Passkey", 6);
        A06 = ckl7;
        CKL ckl8 = new CKL("NetworkVerification", 7);
        A04 = ckl8;
        CKL[] cklArr = {ckl, ckl2, ckl3, ckl4, ckl5, ckl6, ckl7, ckl8};
        A01 = cklArr;
        A00 = AbstractC269016z.A00(cklArr);
    }

    public CKL(String str, int i) {
    }

    public static CKL valueOf(String str) {
        return (CKL) Enum.valueOf(CKL.class, str);
    }

    public static CKL[] values() {
        return (CKL[]) A01.clone();
    }
}
