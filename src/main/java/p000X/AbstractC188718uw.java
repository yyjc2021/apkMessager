package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.8uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC188718uw {
    public static final CharSequence A00(final Context context, final FbUserSession fbUserSession, String str, final String str2) {
        C18P.A1I(str, str2);
        final C273418w c273418wA00 = C273518x.A00(68126);
        final C273418w c273418wA002 = C273518x.A00(3);
        C113755Vh c113755Vh = (C113755Vh) AbstractC272018e.A05(68352);
        C271918d c271918dA00 = C271918d.A00(67537);
        final C273418w c273418wA01 = C273318u.A01(context, 114940);
        if (!c113755Vh.A03(str, str2)) {
            return "";
        }
        AnonymousClass975 anonymousClass975 = (AnonymousClass975) c271918dA00.get();
        if (str.length() > 20) {
            str = AbstractC10760Rg.A0Z(C24750yX.A05(str, 0, 20), "...");
        }
        SpannableString spannableString = new SpannableString(AbstractC10760Rg.A0b(AbstractC93744aC.A06(anonymousClass975.A01).getString(2132025809), str, ' '));
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.99l
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                C273418w.A0G(c273418wA00);
                C22369AkV.A06(null, 232, 123, 3);
                Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str2);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                intentA08.setData(uriA04);
                intentA08.setComponent((ComponentName) C273418w.A0D(c273418wA01));
                AbstractC93754aD.A0c(c273418wA002).A0B(context, intentA08);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                C24750yX.A0G(textPaint, 0);
                MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
                textPaint.setUnderlineText(false);
                textPaint.setColor(migColorScheme.AwF());
            }
        };
        int length = spannableString.length();
        String strA0M = AbstractC10760Rg.A0M(AbstractC93744aC.A06(((AnonymousClass975) c271918dA00.get()).A01).getString(2132025809), ' ');
        spannableString.setSpan(clickableSpan, strA0M != null ? strA0M.length() : 0, length, 33);
        return spannableString;
    }
}
