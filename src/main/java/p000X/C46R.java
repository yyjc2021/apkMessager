package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* renamed from: X.46R, reason: invalid class name */
/* loaded from: classes3.dex */
public class C46R extends ViewGroup.MarginLayoutParams {
    public C44C A00;
    public boolean A01;
    public boolean A02;
    public final Rect A03;

    public C46R(C46R c46r) {
        super((ViewGroup.LayoutParams) c46r);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public int A00() {
        C44C c44c = this.A00;
        int i = c44c.A05;
        return i == -1 ? c44c.A04 : i;
    }

    public boolean A01() {
        return (this.A00.A00 & 2) != 0;
    }

    public C46R(int i, int i2) {
        super(i, i2);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C46R(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C46R(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C46R(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }
}
