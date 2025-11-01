package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import android.widget.TextView;
import com.facebook.orca.R$drawable.C01903;

/* loaded from: classes11.dex */
public abstract class T9F {
    public static CaptioningManager A00;
    public static C58402TDf A01;
    public static C58402TDf A02;

    public static final C58402TDf A00(TextView textView) {
        C24750yX.A0G(textView, 0);
        if (A02 == null) {
            C58402TDf c58402TDf = new C58402TDf();
            A02 = c58402TDf;
            c58402TDf.A02 = textView.getTextSize();
            c58402TDf.A01 = textView.getTextScaleX();
            c58402TDf.A00 = textView.getLineSpacingExtra();
            Context context = textView.getContext();
            c58402TDf.A03 = C41601rw.A02.A03(context, EnumC41571rt.A1Z);
            c58402TDf.A05 = Typeface.DEFAULT;
            c58402TDf.A06 = context.getDrawable(C01903.subtitle_view_huddle_bg);
            c58402TDf.A04 = 5;
        }
        return A02;
    }
}
