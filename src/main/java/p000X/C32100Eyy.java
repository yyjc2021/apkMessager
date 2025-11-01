package p000X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Eyy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32100Eyy extends AbstractC64162vT {

    @Comparable(type = 13)
    public View.OnFocusChangeListener A00;

    @Comparable(type = 13)
    public InputMethodManager A01;

    @Comparable(type = 3)
    public boolean A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            this.A02 = AbstractC165617oR.A1b(objArr, 0);
        } else if (i == -2147483647) {
            this.A03 = AbstractC165617oR.A1b(objArr, 0);
        }
    }
}
