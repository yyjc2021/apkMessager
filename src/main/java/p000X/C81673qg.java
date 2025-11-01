package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.3qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81673qg {
    public static final C81673qg A00 = new C81673qg();

    public final float A00(C41681s6 c41681s6, String str, float f) {
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(str, 1);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        int iA02 = C0CS.A02(context, context.getResources().getDimension(C01882._name_removed__res_0x7f190034));
        int iA00 = C0CS.A00(context, f);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(iA02);
        textPaint.setTypeface(Typeface.defaultFromStyle(0));
        double dCeil = Math.ceil(textPaint.measureText(str));
        double d = iA00;
        int i = C01882._name_removed__res_0x7f19000d;
        if (dCeil > d) {
            i = C01882._name_removed__res_0x7f19001b;
        }
        return context.getResources().getDimension(i);
    }
}
