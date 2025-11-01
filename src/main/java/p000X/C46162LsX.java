package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.LsX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46162LsX extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object obj;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            obj = objArr[0];
        } else if (i != 0) {
            return;
        } else {
            obj = (Integer) objArr[0];
        }
        this.A00 = AnonymousClass001.A01(obj);
    }
}
