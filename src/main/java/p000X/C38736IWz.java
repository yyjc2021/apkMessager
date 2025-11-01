package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.List;

/* renamed from: X.IWz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38736IWz extends AbstractC64162vT {

    @Comparable(type = 13)
    public C118825ig A00;

    @Comparable(type = 5)
    public List A01;

    @Comparable(type = 3)
    public boolean A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            C118825ig c118825ig = this.A00;
            Boolean bool = (Boolean) AbstractC36435HSq.A1I(objArr);
            Boolean bool2 = (Boolean) objArr[1];
            List list = (List) objArr[2];
            this.A02 = bool.booleanValue();
            this.A03 = bool2.booleanValue();
            this.A01 = list;
            this.A00 = c118825ig;
        }
    }
}
