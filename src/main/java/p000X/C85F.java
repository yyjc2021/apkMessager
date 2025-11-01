package p000X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.85F */
/* loaded from: classes5.dex */
public final class C85F {
    public final SpannableStringBuilder A00(Context context, FbUserSession fbUserSession, String str, int i) {
        C24750yX.A0G(context, 0);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(context.getString(2132026866));
        spannableStringBuilderA0A.setSpan(new C25830CFy(context, fbUserSession, this, str, context.getString(2132034506), i), 0, spannableStringBuilderA0A.length(), 33);
        return spannableStringBuilderA0A;
    }
}
