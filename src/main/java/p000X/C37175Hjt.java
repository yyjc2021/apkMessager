package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.zero.messenger.semi.activity.SemiFreeMessengerOptinPreferenceActivity;
import com.facebook.zero.optin.activity.NativeTermsAndConditionsActivity;

/* renamed from: X.Hjt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37175Hjt extends ClickableSpan {

    /* renamed from: $t */
    public final int f2200$t;

    public C37175Hjt(int i) {
        this.f2200$t = i;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        switch (this.f2200$t) {
            case 0:
                C24750yX.A0G(view, 0);
                Context context = view.getContext();
                AbstractC10200Or.A09(context, C18N.A0E(context, SemiFreeMessengerOptinPreferenceActivity.class));
                break;
            case 1:
                Context context2 = view.getContext();
                Intent intentA0E = C18N.A0E(context2, NativeTermsAndConditionsActivity.class);
                intentA0E.setFlags(268435456);
                AbstractC22359AkK.A16(context2, intentA0E);
                break;
            default:
                super.onClick(view);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        boolean z;
        switch (this.f2200$t) {
            case 0:
                z = false;
                C24750yX.A0G(textPaint, 0);
                break;
            case 1:
                z = false;
                break;
            default:
                super.updateDrawState(textPaint);
                return;
        }
        textPaint.setUnderlineText(z);
    }
}
