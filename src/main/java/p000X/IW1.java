package p000X;

import com.facebook.litho.annotations.Comparable;

/* loaded from: classes8.dex */
public final class IW1 extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (c52122Sr.A00 == 0) {
            C0CW c0cwA00 = C0CW.A01.A00(Integer.valueOf(this.A00));
            Object objA10 = AbstractC93734aB.A10();
            Object obj = c0cwA00.A00;
            if (obj != null) {
                objA10 = obj;
            }
            this.A00 = AnonymousClass001.A01(objA10) + 1;
        }
    }
}
