package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKS {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKS[] A01;
    public static final CKS A02;
    public static final CKS A03;
    public static final CKS A04;
    public static final CKS A05;
    public static final CKS A06;
    public static final CKS A07;
    public static final CKS A08;
    public static final CKS A09;
    public static final CKS A0A;

    static {
        CKS cks = new CKS("INITIAL", 0);
        A04 = cks;
        CKS cks2 = new CKS("NUX_ACCEPTED", 1);
        A05 = cks2;
        CKS cks3 = new CKS("NUX_DECLINED", 2);
        A06 = cks3;
        CKS cks4 = new CKS("NUX_PREVIOUSLY_ACCEPTED", 3);
        A07 = cks4;
        CKS cks5 = new CKS("VOICE_SELECTOR_STARTED", 4);
        A0A = cks5;
        CKS cks6 = new CKS("VOICE_SELECTOR_SELECTED", 5);
        A08 = cks6;
        CKS cks7 = new CKS("VOICE_SELECTOR_SKIPPED", 6);
        A09 = cks7;
        CKS cks8 = new CKS("COMPLETED", 7);
        A02 = cks8;
        CKS cks9 = new CKS("DISMISSED", 8);
        A03 = cks9;
        CKS[] cksArr = {cks, cks2, cks3, cks4, cks5, cks6, cks7, cks8, cks9};
        A01 = cksArr;
        A00 = AbstractC269016z.A00(cksArr);
    }

    public CKS(String str, int i) {
    }

    public static CKS valueOf(String str) {
        return (CKS) Enum.valueOf(CKS.class, str);
    }

    public static CKS[] values() {
        return (CKS[]) A01.clone();
    }
}
