package com.facebook.messaging.threadview.overscroll.p069ui;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC36435HSq;
import p000X.AnonymousClass438;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2IH;
import p000X.C46253Lv3;
import p000X.C47779Mo3;
import p000X.ECG;
import p000X.N0G;

/* loaded from: classes9.dex */
public final class OverScrollIndicator extends FbLinearLayout {
    public N0G A00;
    public MigColorScheme A01;
    public FbTextView A02;
    public Integer A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverScrollIndicator(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        String str;
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e05ce, this);
        setOrientation(1);
        setGravity(1);
        this.A00 = new N0G();
        FbTextView fbTextViewA0z = AbstractC36435HSq.A0z(this, R.id._name_removed__res_0x7f0b1047);
        this.A02 = fbTextViewA0z;
        if (fbTextViewA0z == null) {
            str = "text";
        } else {
            fbTextViewA0z.setTextSize(C2IH.A04.textSizeSp);
            N0G n0g = this.A00;
            str = "indicatorDrawable";
            if (n0g != null) {
                n0g.A00 = new C47779Mo3(this);
                ImageView imageViewA0k = AbstractC36435HSq.A0k(this, R.id._name_removed__res_0x7f0b1045);
                if (imageViewA0k != null) {
                    N0G n0g2 = this.A00;
                    if (n0g2 != null) {
                        imageViewA0k.setImageDrawable(n0g2.A01);
                    }
                }
                A01(this);
                A03(0.0f);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A01(OverScrollIndicator overScrollIndicator) {
        overScrollIndicator.A02();
        N0G n0g = overScrollIndicator.A00;
        if (n0g == null) {
            C24750yX.A0O("indicatorDrawable");
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorScheme = overScrollIndicator.A01;
        if (migColorScheme != null) {
            int iAbE = migColorScheme.AbE();
            AnonymousClass438 anonymousClass438 = n0g.A03;
            Paint paint = anonymousClass438.A04;
            if (paint.getColor() != iAbE) {
                paint.setColor(iAbE);
                anonymousClass438.invalidateSelf();
            }
        }
    }

    public final void A02() {
        String str;
        MigColorScheme migColorScheme = this.A01;
        if (migColorScheme != null) {
            FbTextView fbTextView = this.A02;
            if (fbTextView == null) {
                str = "text";
            } else {
                ECG.A1B(fbTextView, migColorScheme);
                N0G n0g = this.A00;
                if (n0g != null) {
                    n0g.A00(migColorScheme.BCT());
                    return;
                }
                str = "indicatorDrawable";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public final void A03(float f) {
        N0G n0g = this.A00;
        if (n0g == null) {
            C24750yX.A0O("indicatorDrawable");
            throw C0RU.createAndThrow();
        }
        C46253Lv3 c46253Lv3 = n0g.A02;
        int i = ((int) (360.0f * f)) - 90;
        if (((AnonymousClass438) c46253Lv3).A01 != i) {
            ((AnonymousClass438) c46253Lv3).A01 = i;
            c46253Lv3.invalidateSelf();
        }
        int i2 = (int) ((-360.0f) * f);
        if (c46253Lv3.A02 != i2) {
            c46253Lv3.A02 = i2;
            c46253Lv3.invalidateSelf();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverScrollIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverScrollIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }
}
