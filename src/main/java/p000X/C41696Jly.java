package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.Jly, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41696Jly {
    public static final Map A07;
    public View A00;
    public View A01;
    public ImageView A02;
    public ImageView A03;
    public C42566KCm A04;
    public C41860Jqg A05;
    public boolean A06;

    static {
        ImmutableMap immutableMapM427of = ImmutableMap.m427of((Object) AbstractC93734aB.A10(), (Object) Float.valueOf(0.6f), (Object) AbstractC36436HSr.A0m(), (Object) Float.valueOf(0.8f), (Object) AbstractC22354AkF.A0s(), (Object) Float.valueOf(1.0f), (Object) AbstractC165607oQ.A11(), (Object) Float.valueOf(1.1f));
        C24750yX.A0C(immutableMapM427of);
        A07 = immutableMapM427of;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C41696Jly c41696Jly, boolean z) {
        float f;
        Number number;
        C41860Jqg c41860Jqg = c41696Jly.A05;
        if (c41860Jqg != null) {
            if (c41860Jqg.A06) {
                c41696Jly.A02.setImageResource(C01892.msgr_ic_rainbow_brush);
            } else if (c41860Jqg.A00 != -1) {
                Drawable drawableMutate = c41696Jly.A02.getDrawable().mutate();
                C41860Jqg c41860Jqg2 = c41696Jly.A05;
                C24750yX.A0K(c41860Jqg2, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.doodle.ColorViewModel");
                drawableMutate.setColorFilter(c41860Jqg2.A06 ? 0 : c41860Jqg2.A00, PorterDuff.Mode.SRC_IN);
            }
        }
        C41860Jqg c41860Jqg3 = c41696Jly.A05;
        if (c41860Jqg3 != null) {
            float fFloatValue = 1.0f;
            if (c41860Jqg3.A07 && (number = (Number) AbstractC93744aC.A0h(A07, c41860Jqg3.A01)) != null) {
                fFloatValue = number.floatValue();
            }
            AbstractC36439HSu.A1C(c41696Jly.A00, fFloatValue, z ? 1 : 0);
        }
        C41860Jqg c41860Jqg4 = c41696Jly.A05;
        if (c41860Jqg4 != null) {
            boolean z2 = c41860Jqg4.A06;
            if ((z2 ? 0 : c41860Jqg4.A00) == -1) {
                boolean z3 = !z2;
                c41696Jly.A02.setVisibility(z3 ? 8 : 0);
                c41696Jly.A03.setVisibility(z3 ? 0 : 8);
            }
        }
        C41860Jqg c41860Jqg5 = c41696Jly.A05;
        if (c41860Jqg5 != null) {
            if (c41860Jqg5.A05) {
                f = 0.75f;
            } else {
                f = 1.0f;
                if (c41860Jqg5.A07) {
                    f = 1.25f;
                }
            }
            View view = c41696Jly.A01;
            AbstractC36439HSu.A1C(view, f, z ? 1 : 0);
            C41860Jqg c41860Jqg6 = c41696Jly.A05;
            view.setSelected(c41860Jqg6 != null && c41860Jqg6.A07);
        }
    }

    public final void A01(C41860Jqg c41860Jqg) {
        String str;
        C41860Jqg c41860Jqg2 = this.A05;
        if (c41860Jqg2 != null) {
            C42566KCm c42566KCm = this.A04;
            C24750yX.A0G(c42566KCm, 0);
            c41860Jqg2.A04.remove(c42566KCm);
        }
        this.A05 = null;
        this.A05 = c41860Jqg;
        if (c41860Jqg != null) {
            C41860Jqg.A01(c41860Jqg, this.A04);
        }
        A00(this, false);
        C41860Jqg c41860Jqg3 = this.A05;
        if (c41860Jqg3 == null || (str = c41860Jqg3.A03) == null) {
            return;
        }
        View view = this.A01;
        view.setContentDescription(str);
        AbstractC36435HSq.A1S(view);
    }
}
