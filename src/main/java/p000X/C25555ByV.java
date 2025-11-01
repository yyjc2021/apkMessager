package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.List;

/* renamed from: X.ByV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25555ByV extends AbstractC64162vT {

    @Comparable(type = 5)
    public List A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            List list = (List) objArr[0];
            C24750yX.A0G(list, 2);
            this.A00 = list;
            this.A01 = false;
        }
    }
}
