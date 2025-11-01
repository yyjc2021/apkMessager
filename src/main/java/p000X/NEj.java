package p000X;

/* loaded from: classes9.dex */
public final class NEj {
    public int A00;
    public String A01;

    public static NEj A00(String str, int i) {
        NEj nEj = new NEj();
        nEj.A00 = i;
        nEj.A01 = str;
        return nEj;
    }

    public String toString() {
        return AbstractC10760Rg.A0x("Response Code: ", NQ8.A06(this.A00), ", Debug Message: ", this.A01);
    }
}
