package p000X;

import android.graphics.Canvas;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import kotlin.Deprecated;

@Deprecated(message = "Please use FDSText instead.")
/* renamed from: X.JaN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40993JaN {
    public int A00;
    public int A01;
    public int A02;
    public Layout A03;
    public C50122Iq A04 = new C50122Iq();

    public final int A00() {
        Layout layout;
        if (this.A02 == 8 || (layout = this.A03) == null) {
            return 0;
        }
        return layout.getHeight();
    }

    public final void A01(int i) {
        Layout layoutA00;
        if (this.A02 != 8) {
            C50122Iq c50122Iq = this.A04;
            int size = View.MeasureSpec.getSize(i);
            c50122Iq.A0B(size, size <= 0 ? 0 : 1);
            layoutA00 = c50122Iq.A00();
        } else {
            layoutA00 = null;
        }
        this.A03 = layoutA00;
    }

    public final void A02(int i) {
        C50122Iq c50122Iq = this.A04;
        c50122Iq.A0I(AbstractC93754aD.A1R(i));
        c50122Iq.A08(i);
        c50122Iq.A0F(TextUtils.TruncateAt.END);
    }

    public final void A03(int i, int i2, int i3, boolean z) {
        if (this.A02 != 8) {
            if (!z) {
                i = i3 - JCA.A00(this.A03);
            }
            this.A00 = i;
            this.A01 = i2;
        }
    }

    public final void A04(Canvas canvas) {
        if (this.A02 != 0 || this.A03 == null) {
            return;
        }
        canvas.translate(this.A00, this.A01);
        Layout layout = this.A03;
        C24750yX.A0F(layout);
        layout.draw(canvas);
        canvas.translate(-this.A00, -this.A01);
    }

    public final void A05(AccessibilityEvent accessibilityEvent) {
        if (A06()) {
            accessibilityEvent.getText().add(this.A04.A06.A0I);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A06() {
        boolean z;
        CharSequence charSequence = this.A04.A06.A0I;
        if (charSequence != null) {
            z = charSequence.length() == 0;
        }
        return !z;
    }
}
