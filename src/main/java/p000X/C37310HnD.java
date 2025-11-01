package p000X;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import androidx.appcompat.widget.SwitchCompat;
import redex.C$StoreFenceHelper;

/* renamed from: X.HnD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37310HnD extends FrameLayout implements EAR {
    public SwitchCompat A00;

    @Override // p000X.EAR
    public void D5V(float f) {
        Drawable drawable;
        C37112Hij c37112Hij;
        Drawable drawable2;
        SwitchCompat switchCompat = this.A00;
        Drawable drawable3 = switchCompat.A0D;
        if (f == 1.0f || (drawable3 instanceof C37112Hij)) {
            if (f == 1.0f && (drawable3 instanceof C37112Hij)) {
                drawable2 = ((C37112Hij) drawable3).A02;
            }
            drawable = switchCompat.A0D;
            if ((drawable instanceof C37112Hij) || (c37112Hij = (C37112Hij) drawable) == null) {
            }
            boolean zA1O = AnonymousClass001.A1O((c37112Hij.A00 > f ? 1 : (c37112Hij.A00 == f ? 0 : -1)));
            c37112Hij.A00 = f;
            if (zA1O) {
                return;
            }
            c37112Hij.onBoundsChange(AbstractC36436HSr.A0J(c37112Hij));
            return;
        }
        AbstractC22357AkI.A1P(drawable3);
        C37112Hij c37112Hij2 = new C37112Hij();
        c37112Hij2.A02 = drawable3;
        c37112Hij2.A01 = AbstractC36435HSq.A0Y();
        c37112Hij2.A00 = 1.0f;
        drawable3.setCallback(c37112Hij2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        drawable2 = c37112Hij2;
        AbstractC36437HSs.A1G(switchCompat.A0D);
        switchCompat.A0D = drawable2;
        if (drawable2 != null) {
            drawable2.setCallback(switchCompat);
        }
        switchCompat.requestLayout();
        drawable = switchCompat.A0D;
        if (drawable instanceof C37112Hij) {
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.A00.setEnabled(z);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.A00.setTag(i, obj);
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        this.A00.setTag(obj);
    }
}
