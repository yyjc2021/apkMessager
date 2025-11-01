package p000X;

import com.facebook.litho.annotations.Comparable;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Eyv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32097Eyv extends AbstractC64162vT {

    @Comparable(type = 5)
    public ImmutableList A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Boolean bool;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            bool = (Boolean) objArr[0];
        } else {
            if (i != 1) {
                return;
            }
            bool = false;
            this.A00 = (ImmutableList) objArr[0];
        }
        this.A01 = bool.booleanValue();
    }
}
