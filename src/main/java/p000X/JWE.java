package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class JWE {
    public final /* synthetic */ C36597Ha8 A00;
    public final /* synthetic */ List A01;

    public JWE(C36597Ha8 c36597Ha8, List list) {
        this.A00 = c36597Ha8;
        this.A01 = list;
    }

    public boolean A00(L02 l02, C118825ig c118825ig) {
        C24750yX.A0G(l02, 0);
        if (C41967Jsc.A01(l02.BGX())) {
            J2G j2gA0X = AbstractC22363AkO.A0X(l02, c118825ig);
            Object[] objArr = j2gA0X.A00;
            if (objArr[0] != null && objArr[1] != null) {
                this.A01.add(j2gA0X);
            }
        }
        return false;
    }
}
