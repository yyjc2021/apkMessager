package p000X;

import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.8Vw, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8Vw {
    public static boolean A00(Spannable spannable, C6E5 c6e5, C6E6 c6e6, InterfaceC163867lB interfaceC163867lB, int i) {
        try {
            int length = spannable.length();
            ClickableSpan[] clickableSpanArrAwG = interfaceC163867lB != null ? interfaceC163867lB.AwG(spannable, 0, length) : (ClickableSpan[]) spannable.getSpans(0, length, URLSpan.class);
            for (int length2 = clickableSpanArrAwG.length - 1; length2 >= 0; length2--) {
                spannable.removeSpan(clickableSpanArrAwG[length2]);
            }
            ArrayList arrayList = new ArrayList();
            AnonymousClass529.A02(spannable, Linkify.sUrlMatchFilter, null, arrayList, AbstractC177608Vy.A00, AnonymousClass529.A03);
            if ((i & 2) != 0) {
                AnonymousClass529.A02(spannable, null, null, arrayList, AbstractC10580Ql.A00, AnonymousClass529.A01);
            }
            if (AnonymousClass529.A06(spannable, c6e5, arrayList, i)) {
                AnonymousClass529.A02(spannable, Linkify.sPhoneNumberMatchFilter, Linkify.sPhoneNumberTransformFilter, arrayList, AbstractC18600mW.A00, AnonymousClass529.A02);
            }
            if ((i & 8) != 0) {
                AnonymousClass529.A03(spannable, c6e6, arrayList);
            }
            AnonymousClass529.A05(arrayList);
            if (arrayList.isEmpty()) {
                return false;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C52A c52a = (C52A) it.next();
                AnonymousClass529.A04(spannable, interfaceC163867lB, c52a.A02, c52a.A01, c52a.A00);
            }
            return true;
        } catch (RuntimeException e) {
            e.getMessage();
            return false;
        }
    }
}
