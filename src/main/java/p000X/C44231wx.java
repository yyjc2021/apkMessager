package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.1wx */
/* loaded from: classes2.dex */
public final class C44231wx extends AbstractC44221ww {
    public C44231wx(AbstractC882949k abstractC882949k) {
        super(abstractC882949k);
    }

    @Override // p000X.AbstractC44221ww
    public int A03() {
        AbstractC882949k abstractC882949k = this.A02;
        return abstractC882949k.A00 - abstractC882949k.A0X();
    }

    @Override // p000X.AbstractC44221ww
    public int A04() {
        return this.A02.A0X();
    }

    @Override // p000X.AbstractC44221ww
    public int A05() {
        return this.A02.A01;
    }

    @Override // p000X.AbstractC44221ww
    public int A06() {
        return this.A02.A0a();
    }

    @Override // p000X.AbstractC44221ww
    public int A07() {
        AbstractC882949k abstractC882949k = this.A02;
        return (abstractC882949k.A00 - abstractC882949k.A0a()) - abstractC882949k.A0X();
    }

    @Override // p000X.AbstractC44221ww
    public int A08(View view) {
        return this.A02.A0b(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
    }

    @Override // p000X.AbstractC44221ww
    public int A09(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        Rect rect = ((C46R) view.getLayoutParams()).A03;
        return view.getMeasuredHeight() + rect.top + rect.bottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    @Override // p000X.AbstractC44221ww
    public int A0A(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return AbstractC882949k.A03(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    @Override // p000X.AbstractC44221ww
    public int A0B(View view) {
        return this.A02.A0e(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
    }
}
