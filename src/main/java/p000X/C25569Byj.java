package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Byj */
/* loaded from: classes6.dex */
public final class C25569Byj extends AbstractC64162vT {

    @Comparable(type = 5)
    public List A00;

    @Comparable(type = 5)
    public List A01;

    @Comparable(type = 5)
    public List A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            int iA07 = AbstractC22360AkL.A07(objArr);
            ArrayList arrayListA0u = AnonymousClass001.A0u(6);
            int i = 0;
            do {
                arrayListA0u.add(Boolean.valueOf(AbstractC93754aD.A1U(i, iA07)));
                i++;
            } while (i < 6);
            this.A01 = arrayListA0u;
        }
    }
}
