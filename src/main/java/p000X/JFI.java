package p000X;

import android.content.Context;
import android.widget.TextView;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public abstract class JFI {
    public static final void A00(TextView textView, TextView textView2) {
        C24750yX.A0G(textView, 0);
        Context contextA0B = AbstractC93734aB.A0B(textView);
        textView.setTextColor(AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b98));
        textView.setTextSize(0, AbstractC41984JtF.A00(contextA0B, R.attr._name_removed__res_0x7f040bfd));
        if (textView2 != null) {
            Context contextA0B2 = AbstractC93734aB.A0B(textView2);
            textView2.setTextColor(AbstractC41984JtF.A01(contextA0B2, R.attr._name_removed__res_0x7f040ba0));
            textView2.setTextSize(0, AbstractC41984JtF.A00(contextA0B2, R.attr._name_removed__res_0x7f040bfc));
        }
    }
}
