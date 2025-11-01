package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CKA {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CKA[] A01;
    public static final CKA A02;
    public static final CKA A03;
    public static final CKA A04;
    public static final CKA A05;
    public static final CKA A06;

    static {
        CKA cka = new CKA("SUCCESS", 0);
        A06 = cka;
        CKA cka2 = new CKA("PENDING", 1);
        A05 = cka2;
        CKA cka3 = new CKA("FAILURE", 2);
        A03 = cka3;
        CKA cka4 = new CKA("CANCEL", 3);
        A02 = cka4;
        CKA cka5 = new CKA("NONE", 4);
        A04 = cka5;
        CKA[] ckaArr = {cka, cka2, cka3, cka4, cka5};
        A01 = ckaArr;
        A00 = AbstractC269016z.A00(ckaArr);
    }

    public CKA(String str, int i) {
    }

    @NeverInline
    public static CKA valueOf(String str) {
        return (CKA) Enum.valueOf(CKA.class, str);
    }

    public static CKA[] values() {
        return (CKA[]) A01.clone();
    }
}
