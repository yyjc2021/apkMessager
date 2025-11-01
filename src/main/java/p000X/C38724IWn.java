package p000X;

import android.widget.ArrayAdapter;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.IWn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38724IWn extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public int A01;

    @Comparable(type = 13)
    public ArrayAdapter A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            this.A00 = AbstractC36437HSs.A0N(objArr, 0);
        } else if (i == -2147483647) {
            this.A01 = AbstractC36437HSs.A0N(objArr, 0);
        }
    }
}
