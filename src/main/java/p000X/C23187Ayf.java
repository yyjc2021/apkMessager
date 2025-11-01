package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Ayf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23187Ayf extends C4CK {
    public int A00;
    public int A01;
    public int A02;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    @Override // p000X.C4CK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        C51541Ov7 c51541Ov7;
        C24750yX.A0I(rect, view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C51541Ov7) || (c51541Ov7 = (C51541Ov7) layoutParams) == null) {
            return;
        }
        int iA00 = c51541Ov7.A00();
        C54002QlP c54002QlP = c51541Ov7.A00;
        int i = c54002QlP == null ? -1 : c54002QlP.A04;
        int i2 = iA00 / this.A02;
        if (this.A00 % 2 == 0) {
            if (i2 == 0) {
                rect.right = this.A01 / 2;
            } else {
                rect.left = this.A01 / 2;
            }
        } else if (iA00 > 0) {
            if (iA00 % 2 == 0) {
            }
        }
        int i3 = this.A01 / 2;
        if (i == 0) {
            rect.bottom = i3;
        } else {
            rect.top = i3;
        }
    }
}
