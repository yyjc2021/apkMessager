package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Avr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23038Avr extends ClickableSpan implements C65R {
    public final Context A00;
    public final FbUserSession A01;
    public final String A02;
    public final Function0 A03;
    public final C08Q A04;

    public C23038Avr(Context context, FbUserSession fbUserSession, String str, Function0 function0, C08Q c08q) {
        C24750yX.A0J(context, str);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = str;
        this.A03 = function0;
        this.A04 = c08q;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        this.A04.invoke(this.A01, AbstractC93734aB.A0B(view), this.A02, this.A03);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setTypeface(AbstractC49822Hj.A04(C29T.A03).A00(this.A00));
    }
}
