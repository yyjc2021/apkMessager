package p000X;

import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.9m8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203879m8 {
    public static void A00(Spannable spannable, C6E5 c6e5, InterfaceC163867lB interfaceC163867lB, int i) {
        try {
            int length = spannable.length();
            ClickableSpan[] clickableSpanArrAwG = interfaceC163867lB != null ? interfaceC163867lB.AwG(spannable, 0, length) : (ClickableSpan[]) spannable.getSpans(0, length, URLSpan.class);
            for (int length2 = clickableSpanArrAwG.length - 1; length2 >= 0; length2--) {
                spannable.removeSpan(clickableSpanArrAwG[length2]);
            }
            ArrayList arrayListA01 = AnonymousClass529.A01(spannable, c6e5, i);
            if (arrayListA01.isEmpty()) {
                return;
            }
            Iterator it = arrayListA01.iterator();
            while (it.hasNext()) {
                C52A c52a = (C52A) it.next();
                AnonymousClass529.A04(spannable, interfaceC163867lB, c52a.A02, c52a.A01, c52a.A00);
            }
        } catch (RuntimeException e) {
            e.getMessage();
        }
    }
}
