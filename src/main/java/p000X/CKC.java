package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKC {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKC[] A01;
    public static final CKC A02;
    public static final CKC A03;
    public static final CKC A04;
    public static final CKC A05;
    public static final CKC A06;

    static {
        CKC ckc = new CKC("LOADING", 0);
        A05 = ckc;
        CKC ckc2 = new CKC("EMPTY", 1);
        A02 = ckc2;
        CKC ckc3 = new CKC("ERROR", 2);
        A03 = ckc3;
        CKC ckc4 = new CKC("LOADED", 3);
        A04 = ckc4;
        CKC ckc5 = new CKC("SELECTING", 4);
        A06 = ckc5;
        CKC[] ckcArr = {ckc, ckc2, ckc3, ckc4, ckc5};
        A01 = ckcArr;
        A00 = AbstractC269016z.A00(ckcArr);
    }

    public CKC(String str, int i) {
    }

    public static CKC valueOf(String str) {
        return (CKC) Enum.valueOf(CKC.class, str);
    }

    public static CKC[] values() {
        return (CKC[]) A01.clone();
    }
}
