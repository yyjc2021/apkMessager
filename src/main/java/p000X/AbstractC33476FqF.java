package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.facebook.rapidreporting.util.Range;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FqF */
/* loaded from: classes7.dex */
public abstract class AbstractC33476FqF {
    public static void A00(Context context, TextView textView, ImmutableList immutableList, String str, int i) {
        if (immutableList == null || immutableList.isEmpty()) {
            textView.setText(str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            Range range = (Range) it.next();
            if (range != null) {
                int i2 = range.A01;
                int i3 = range.A00;
                String str2 = range.A02;
                EOE eoe = new EOE();
                eoe.A02 = str2;
                eoe.A01 = context;
                eoe.A00 = i;
                spannableString.setSpan(eoe, i2, i3 + i2, 33);
            }
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }
}
