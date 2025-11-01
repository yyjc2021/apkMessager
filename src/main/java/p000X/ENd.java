package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class ENd extends AbstractC30254EFd {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View.OnClickListener A01;
    public final /* synthetic */ U9Q A02;
    public final /* synthetic */ MigColorScheme A03;

    public ENd(Context context, View.OnClickListener onClickListener, U9Q u9q, MigColorScheme migColorScheme, String str, String str2) {
        this.A01 = onClickListener;
        this.A03 = migColorScheme;
        this.A02 = u9q;
        this.A00 = context;
        super.A00 = str;
        super.A01 = "android.widget.Button";
        super.A02 = str2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        this.A01.onClick(view);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.linkColor = this.A03.CsG(this.A02);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setTypeface(C2I4.A02.A00(this.A00));
    }
}
