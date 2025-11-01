package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes7.dex */
public final class EOE extends ClickableSpan {
    public int A00;
    public Context A01;
    public String A02;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Intent intentA0C;
        C10E c10eA0A;
        Context context = this.A01;
        C24750yX.A0G(context, 0);
        if (C0Nt.A04(context.getPackageManager(), "com.facebook.katana")) {
            intentA0C = AbstractC76803hP.A03();
            intentA0C.setData(C0C4.A04(StringFormatUtil.formatStrLocaleSafe(C33651cP.A0D, Uri.encode(this.A02))));
            c10eA0A = C09a.A00().A0E();
        } else {
            intentA0C = AbstractC93734aB.A0C();
            intentA0C.setData(C0C4.A04(this.A02));
            c10eA0A = C09a.A00().A0A();
        }
        c10eA0A.A0B(context, intentA0C);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.A01.getColor(this.A00));
    }
}
