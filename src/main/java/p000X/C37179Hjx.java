package p000X;

import android.content.res.Resources;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.Hjx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37179Hjx extends ClickableSpan {
    public final /* synthetic */ Resources A00;
    public final /* synthetic */ InterfaceC187048r6 A01;
    public final /* synthetic */ JQK A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ boolean A04;

    public C37179Hjx(Resources resources, InterfaceC187048r6 interfaceC187048r6, JQK jqk, Integer num, boolean z) {
        this.A02 = jqk;
        this.A03 = num;
        this.A00 = resources;
        this.A01 = interfaceC187048r6;
        this.A04 = z;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        JQK jqk = this.A02;
        if (jqk != null) {
            C6TN c6tn = jqk.A01.A00;
            if (c6tn == null) {
                throw AnonymousClass001.A0O();
            }
            Message message = jqk.A00;
            C6TK c6tk = c6tn.A00;
            InterfaceC22325Ajm interfaceC22325Ajm = c6tk.A02;
            if (interfaceC22325Ajm != null) {
                interfaceC22325Ajm.CIy(c6tk.A06, message);
            }
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int iBOV;
        super.updateDrawState(textPaint);
        Integer num = this.A03;
        if (num != null) {
            iBOV = num.intValue();
        } else {
            InterfaceC187048r6 interfaceC187048r6 = this.A01;
            iBOV = interfaceC187048r6 != null ? interfaceC187048r6.BOV() : -16089857;
        }
        textPaint.setColor(iBOV);
        textPaint.setUnderlineText(this.A04);
    }
}
