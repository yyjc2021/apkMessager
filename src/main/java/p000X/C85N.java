package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.85N, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85N extends AbstractC64162vT {

    @Comparable(type = 13)
    public Boolean A00;

    @Comparable(type = 13)
    public String A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A00 = (Boolean) objArr[0];
        } else if (i == 1) {
            this.A01 = (String) objArr[0];
        }
    }
}
