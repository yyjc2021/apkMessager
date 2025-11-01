package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: X.524 */
/* loaded from: classes4.dex */
public final class AnonymousClass524 {
    public C157177Yq A00;
    public C157177Yq A01;
    public C157177Yq A02;
    public final View A03;
    public final AnonymousClass525 A04 = AnonymousClass525.A01();

    public AnonymousClass524(View view) {
        this.A03 = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00() {
        C157177Yq c157177Yq;
        View view = this.A03;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.A01 == null) {
                c157177Yq = this.A00;
                if (c157177Yq == null && (c157177Yq = this.A01) == null) {
                    return;
                }
            } else {
                c157177Yq = this.A02;
                if (c157177Yq == null) {
                    c157177Yq = new C157177Yq();
                    this.A02 = c157177Yq;
                }
                c157177Yq.A00 = null;
                c157177Yq.A02 = false;
                c157177Yq.A01 = null;
                c157177Yq.A03 = false;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    c157177Yq.A02 = true;
                    c157177Yq.A00 = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    c157177Yq.A03 = true;
                    c157177Yq.A01 = backgroundTintMode;
                }
                if (!c157177Yq.A02 && !c157177Yq.A03) {
                }
            }
            C1072551z.A03(background, c157177Yq, view.getDrawableState());
        }
    }

    public void A01() {
        this.A01 = null;
        A00();
        A00();
    }

    public void A02(int i) {
        ColorStateList colorStateListA03;
        AnonymousClass525 anonymousClass525 = this.A04;
        if (anonymousClass525 == null || (colorStateListA03 = anonymousClass525.A03(this.A03.getContext(), i)) == null) {
            this.A01 = null;
        } else {
            C157177Yq c157177Yq = this.A01;
            if (c157177Yq == null) {
                c157177Yq = new C157177Yq();
                this.A01 = c157177Yq;
            }
            c157177Yq.A00 = colorStateListA03;
            c157177Yq.A02 = true;
        }
        A00();
        A00();
    }

    public void A03(AttributeSet attributeSet, int i) {
        View view = this.A03;
        Context context = view.getContext();
        int[] iArr = AbstractC1072351x.A0Q;
        C1072451y c1072451y = new C1072451y(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
        TypedArray typedArray = c1072451y.A02;
        C0AH.A07(context, typedArray, attributeSet, view, iArr, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                ColorStateList colorStateListA03 = this.A04.A03(context, typedArray.getResourceId(0, -1));
                if (colorStateListA03 != null) {
                    C157177Yq c157177Yq = this.A01;
                    if (c157177Yq == null) {
                        c157177Yq = new C157177Yq();
                        this.A01 = c157177Yq;
                    }
                    c157177Yq.A00 = colorStateListA03;
                    c157177Yq.A02 = true;
                    A00();
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(c1072451y.A00(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(AnonymousClass521.A00(null, typedArray.getInt(2, -1)));
            }
        } finally {
            typedArray.recycle();
        }
    }
}
