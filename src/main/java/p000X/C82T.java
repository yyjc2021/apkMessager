package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.82T */
/* loaded from: classes5.dex */
public final class C82T extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C82T[] A01;
    public static final C82T A02;
    public static final C82T A03 = new C82T("DP32", new short[]{33, 26, 34, 97, 129}, 0, 32);

    /* renamed from: dp */
    public final int f394dp;
    public final short[] wwwSizeLkp;

    static {
        C82T c82t = new C82T("DP128", new short[]{129, 98, 130, 131, 131}, 1, 128);
        A02 = c82t;
        C82T[] c82tArr = {A03, c82t};
        A01 = c82tArr;
        A00 = AbstractC269016z.A00(c82tArr);
    }

    public C82T(String str, short[] sArr, int i, int i2) {
        super(str, i);
        this.f394dp = i2;
        this.wwwSizeLkp = sArr;
    }

    public static C82T valueOf(String str) {
        return (C82T) Enum.valueOf(C82T.class, str);
    }

    public static C82T[] values() {
        return (C82T[]) A01.clone();
    }
}
