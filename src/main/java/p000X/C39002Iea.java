package p000X;

import android.graphics.Rect;

/* renamed from: X.Iea, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39002Iea extends C37091HiO {
    @Override // p000X.C37091HiO, android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        int i5 = rectA0J.left + rectA0J.right;
        int i6 = rectA0J.bottom;
        int i7 = this.A01.A01;
        int i8 = (i6 - i7) / 2;
        this.A00.setBounds(i5, i8, i7 + i5, i7 + i8);
    }
}
