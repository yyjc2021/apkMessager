package p000X;

import com.facebook.litho.annotations.Comparable;
import com.google.common.base.Preconditions;

/* renamed from: X.Lsa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46165Lsa extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public C47923MqY A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (c52122Sr.A00 == 0) {
            Integer numValueOf = Integer.valueOf(this.A00);
            Preconditions.checkNotNull(numValueOf);
            this.A00 = numValueOf.intValue() + 1;
        }
    }
}
