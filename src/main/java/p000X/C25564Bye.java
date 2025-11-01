package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.List;

/* renamed from: X.Bye, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25564Bye extends AbstractC64162vT {

    @Comparable(type = 13)
    public E6S A00;

    @Comparable(type = 5)
    public List A01;

    @Comparable(type = 3)
    public boolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            List list = (List) objArr[0];
            C24750yX.A0G(list, 2);
            this.A01 = list;
            this.A02 = true;
        }
    }
}
