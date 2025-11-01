package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;

/* loaded from: classes7.dex */
public final class EOI extends ClickableSpan {

    /* renamed from: $t */
    public final int f1702$t;
    public final Object A00;
    public final String A01;

    public EOI(String str, Object obj, int i) {
        this.f1702$t = i;
        this.A01 = str;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws NumberFormatException {
        if (this.f1702$t != 0) {
            GSA gsa = (GSA) this.A00;
            if (gsa != null) {
                String str = this.A01;
                FeedbackReportFragment feedbackReportFragment = gsa.A09;
                if (feedbackReportFragment == null || str.length() <= 0) {
                    return;
                }
                feedbackReportFragment.A1e(str);
                return;
            }
            return;
        }
        String str2 = this.A01;
        boolean zAreEqual = C24750yX.areEqual(str2, "browser-settings://");
        NG9 ng9 = (NG9) this.A00;
        Intent intentA03 = AbstractC76803hP.A03();
        Context context = ng9.A00;
        if (zAreEqual) {
            intentA03.setClassName(context, "com.facebook.onsitesignals.autofill.AutofillFullScreenActivity");
            intentA03.addFlags(268435456);
            intentA03.putExtra("activity_resource", AbstractC44809L6o.A00(338));
            AbstractC22359AkK.A16(context, intentA03);
            return;
        }
        intentA03.setClassName(context, "com.facebook.onsitesignals.autofill.AutofillFullScreenActivity");
        intentA03.putExtra("activity_resource", "open_link");
        intentA03.putExtra("link_type", FL2.A07);
        intentA03.putExtra("link_url", str2);
        AbstractC10200Or.A09(context, intentA03);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setUnderlineText(false);
    }
}
