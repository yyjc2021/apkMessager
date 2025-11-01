package p000X;

/* renamed from: X.NKo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48688NKo {
    public final Integer A00;
    public final Integer A01;
    public final Integer A02;

    public C48688NKo(Integer num, Integer num2, Integer num3) {
        C18Q.A0W(num, num2, num3);
        this.A02 = num;
        this.A01 = num2;
        this.A00 = num3;
    }

    public static String A00(C48688NKo c48688NKo) {
        return 3 - c48688NKo.A00.intValue() != 0 ? "default" : "none";
    }

    public static String A01(C48688NKo c48688NKo) {
        return 2 - c48688NKo.A02.intValue() != 0 ? "default" : C18M.A00(250);
    }
}
