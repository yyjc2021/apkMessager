package p000X;

import android.graphics.Point;
import com.facebook.litho.annotations.Comparable;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.8aI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178508aI extends AbstractC64162vT {

    @Comparable(type = 13)
    public Point A00;

    @Comparable(type = 13)
    public C178178Zh A01;

    @Comparable(type = 13)
    public Sticker A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == Integer.MIN_VALUE) {
            this.A00 = (Point) objArr[0];
        } else {
            if (i == 0 || i != 1) {
                return;
            }
            this.A02 = (Sticker) objArr[0];
        }
    }
}
