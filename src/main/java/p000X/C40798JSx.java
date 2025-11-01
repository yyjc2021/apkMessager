package p000X;

import java.util.Arrays;

/* renamed from: X.JSx */
/* loaded from: classes8.dex */
public final class C40798JSx {
    public C59564TsT[] A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public C40798JSx(String str, String str2, C59564TsT[] c59564TsTArr, boolean z) {
        C24750yX.A0G(str, 2);
        this.A02 = str;
        this.A03 = z;
        this.A01 = str2;
        if (c59564TsTArr == null) {
            this.A00 = new C59564TsT[0];
            return;
        }
        this.A00 = c59564TsTArr;
        if (c59564TsTArr.length > 1) {
            Arrays.sort(c59564TsTArr);
        }
    }
}
