package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.9zO */
/* loaded from: classes5.dex */
public abstract class AbstractC210139zO {
    public static final int A00(Context context, Integer num) {
        C24750yX.A0G(num, 1);
        AbstractC272018e.A05(147512);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C33331bj c33331bj = C5NW.A01;
        C24750yX.A0G(migColorSchemeA0Y, 0);
        return new C5NW(migColorSchemeA0Y).CsH(num);
    }

    public static final void A01(TextView textView, Integer num, Integer num2, boolean z) {
        AbstractC93764aE.A13(textView, num, num2);
        Context context = textView.getContext();
        AbstractC165637oT.A12(context);
        AbstractC272018e.A05(147512);
        C29T c29tA00 = AbstractC204019mM.A00(num);
        float fA03 = AbstractC165607oQ.A03(c29tA00);
        Typeface typefaceA00 = AbstractC49822Hj.A04(c29tA00).A00(context);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C33331bj c33331bj = C5NW.A01;
        C24750yX.A0G(migColorSchemeA0Y, 0);
        int iCsH = new C5NW(migColorSchemeA0Y).CsH(num2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        textView.setTypeface(typefaceA00);
        textView.setTextSize(fA03);
        textView.setTextColor(iCsH);
        C0AH.A0I(textView, z);
    }
}
