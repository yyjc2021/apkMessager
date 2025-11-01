package p000X;

/* loaded from: classes8.dex */
public class JS4 {
    public int A00;
    public String A01;
    public String A02;

    public JS4(C58462jc c58462jc) throws J05 {
        this.A00 = c58462jc.getIntValue(1406122869);
        HT4 ht4A0J = C18N.A0J(c58462jc, I8F.class, -358451529, -1548508359);
        if (ht4A0J != null) {
            String strA0t = c58462jc.A0t(1774620967);
            if (!AbstractC29281Ij.A0A(strA0t)) {
                String strA0k = ht4A0J.A0k();
                if (!AbstractC29281Ij.A0A(strA0k)) {
                    this.A02 = strA0t;
                    this.A01 = strA0k;
                    return;
                }
            }
        }
        throw new J05("Invalid Option Text");
    }
}
