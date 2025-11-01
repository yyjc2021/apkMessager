package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.1ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC44221ww {
    public int A00 = Integer.MIN_VALUE;
    public final Rect A01 = new Rect();
    public final AbstractC882949k A02;

    public AbstractC44221ww(AbstractC882949k abstractC882949k) {
        this.A02 = abstractC882949k;
    }

    public static AbstractC44221ww A00(AbstractC882949k abstractC882949k, int i) {
        if (i == 0) {
            return new C2Sl(abstractC882949k);
        }
        if (i == 1) {
            return new C44231wx(abstractC882949k);
        }
        throw AnonymousClass001.A0L("invalid orientation");
    }

    public int A01() {
        return this instanceof C44231wx ? this.A02.A00 : this.A02.A03;
    }

    public int A02() {
        return this instanceof C44231wx ? this.A02.A04 : this.A02.A01;
    }

    public abstract int A03();

    public abstract int A04();

    public abstract int A05();

    public abstract int A06();

    public abstract int A07();

    public int A08(View view) {
        return this.A02.A0d(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
    }

    public int A09(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return AbstractC882949k.A03(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    public int A0A(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        Rect rect = ((C46R) view.getLayoutParams()).A03;
        return view.getMeasuredHeight() + rect.top + rect.bottom + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public int A0B(View view) {
        return this.A02.A0c(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
    }

    public int A0C(View view) {
        boolean z = this instanceof C44231wx;
        AbstractC882949k abstractC882949k = this.A02;
        if (z) {
            Rect rect = this.A01;
            abstractC882949k.A0m(rect, view);
            return rect.bottom;
        }
        Rect rect2 = this.A01;
        abstractC882949k.A0m(rect2, view);
        return rect2.right;
    }

    public int A0D(View view) {
        boolean z = this instanceof C44231wx;
        AbstractC882949k abstractC882949k = this.A02;
        if (z) {
            Rect rect = this.A01;
            abstractC882949k.A0m(rect, view);
            return rect.top;
        }
        Rect rect2 = this.A01;
        abstractC882949k.A0m(rect2, view);
        return rect2.left;
    }

    public void A0E(int i) {
        if (this instanceof C44231wx) {
            this.A02.A1R(i);
        } else {
            this.A02.A1Q(i);
        }
    }
}
