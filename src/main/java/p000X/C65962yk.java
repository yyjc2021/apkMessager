package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.2yk */
/* loaded from: classes2.dex */
public final class C65962yk extends TextView {
    public boolean A00;
    public final LinkedList A01;

    public C65962yk(Context context) {
        super(context, null);
        this.A01 = C18N.A11();
        this.A00 = true;
        setTypeface(Typeface.MONOSPACE);
        setBackgroundColor(Color.argb(20, 0, 0, 0));
    }

    public static void A00(C65962yk c65962yk) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = c65962yk.A01.iterator();
        while (it.hasNext()) {
            C3Ao c3Ao = (C3Ao) it.next();
            String str = c3Ao.A01;
            spannableStringBuilder.append((CharSequence) str);
            if (c65962yk.A00) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(c3Ao.A00.A00), spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) "\n");
        }
        if (spannableStringBuilder.length() == 0) {
            spannableStringBuilder.append(' ');
        }
        c65962yk.setText(spannableStringBuilder);
        c65962yk.setVisibility(0);
    }
}
