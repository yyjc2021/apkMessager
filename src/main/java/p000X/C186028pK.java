package p000X;

import android.content.Context;
import android.text.Spannable;
import com.facebook.xapp.messaging.mentions.model.TextMentionRange;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8pK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186028pK extends AbstractC187958sr {
    public final Context A00;
    public final C186018pJ A01;
    public final C6BA A02;
    public final InterfaceC22290AjA A03;
    public final C166007pD A04;
    public final Integer A05;

    @NeverInline
    public C186028pK(Context context, C186018pJ c186018pJ, C6BA c6ba, InterfaceC22290AjA interfaceC22290AjA, Integer num) {
        AbstractC93764aE.A0k(2, c6ba, context, interfaceC22290AjA);
        C24750yX.A0G(num, 5);
        this.A01 = c186018pJ;
        this.A02 = c6ba;
        this.A00 = context;
        this.A03 = interfaceC22290AjA;
        this.A05 = num;
        this.A04 = new C166007pD();
    }

    public static final void A00(Spannable spannable, TextMentionRange textMentionRange, Object obj) {
        int i;
        int i2 = textMentionRange.A01;
        if (i2 < 0 || (i = textMentionRange.A00) < 0 || i2 > spannable.length() || i > spannable.length()) {
            C18960nH.A0G("MentionsTextSpannableManager", "Invalid mention metadata");
            return;
        }
        int i3 = i + i2;
        int length = spannable.length();
        if (i3 > length) {
            i3 = length;
        }
        spannable.setSpan(obj, i2, i3, 33);
    }
}
