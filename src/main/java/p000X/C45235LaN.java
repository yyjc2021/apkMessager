package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* renamed from: X.LaN, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C45235LaN extends AbstractC48709NLw implements OZO {
    public ViewGroup A00;
    public AbstractC48709NLw A01;

    @Override // p000X.OZO
    public BTN Avt() {
        boolean zA1Z = C18P.A1Z(this.A08);
        ViewGroup viewGroup = this instanceof C45232LaK ? ((C45232LaK) this).A00 : this.A00;
        int[] iArr = AbstractC48709NLw.A0C;
        viewGroup.getLocationOnScreen(iArr);
        Rect bounds = ((Drawable) this.A03).getBounds();
        C24750yX.A0C(bounds);
        Rect rect = new Rect(bounds);
        rect.offset(iArr[0], iArr[1]);
        return new BTN(4, rect, zA1Z);
    }
}
