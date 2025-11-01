package p000X;

import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.text.util.Linkify;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.9ve */
/* loaded from: classes5.dex */
public final class C208579ve {
    public final C0M4 A00 = C271818c.A00(66526);

    public Spannable A00(MigColorScheme migColorScheme, CharSequence charSequence) {
        Spannable spannableA0A = charSequence instanceof Spannable ? (Spannable) charSequence : AbstractC165607oQ.A0A(charSequence);
        this.A00.get();
        try {
            Object[] objArr = (ClickableSpan[]) spannableA0A.getSpans(0, spannableA0A.length(), C99o.class);
            for (int length = objArr.length - 1; length >= 0; length--) {
                spannableA0A.removeSpan(objArr[length]);
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            AnonymousClass529.A02(spannableA0A, Linkify.sUrlMatchFilter, null, arrayListA0t, AbstractC177608Vy.A00, AnonymousClass529.A03);
            AnonymousClass529.A02(spannableA0A, null, null, arrayListA0t, AbstractC10580Ql.A00, AnonymousClass529.A01);
            AnonymousClass529.A02(spannableA0A, Linkify.sPhoneNumberMatchFilter, Linkify.sPhoneNumberTransformFilter, arrayListA0t, AbstractC18600mW.A00, AnonymousClass529.A02);
            AnonymousClass529.A05(arrayListA0t);
            if (!arrayListA0t.isEmpty()) {
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    C52A c52a = (C52A) it.next();
                    String str = c52a.A02;
                    int i = c52a.A01;
                    int i2 = c52a.A00;
                    C99o c99o = new C99o(str);
                    c99o.A03 = true;
                    c99o.A00 = migColorScheme.B7S();
                    c99o.A02 = false;
                    spannableA0A.setSpan(c99o, i, i2, 33);
                }
            }
            return spannableA0A;
        } catch (RuntimeException e) {
            e.getMessage();
            return spannableA0A;
        }
    }
}
