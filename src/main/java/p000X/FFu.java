package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class FFu extends AbstractC30254EFd {
    public final Context A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ View.OnClickListener A02;
    public final /* synthetic */ U9Q A03;
    public final /* synthetic */ MigColorScheme A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FFu(Context context, View.OnClickListener onClickListener, U9Q u9q, MigColorScheme migColorScheme, String str, String str2) {
        super(str, str2);
        this.A01 = context;
        this.A02 = onClickListener;
        this.A04 = migColorScheme;
        this.A03 = u9q;
        this.A00 = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        this.A02.onClick(view);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        MigColorScheme migColorScheme = this.A04;
        U9Q u9q = this.A03;
        textPaint.linkColor = migColorScheme.CsG(u9q);
        Context context = this.A01;
        textPaint.setColor(migColorScheme.CsG(u9q));
        textPaint.setUnderlineText(false);
        C2I4 c2i4 = C2I4.A02;
        textPaint.setTypeface(c2i4.A00(context));
        if (super.A03) {
            textPaint.setColor(C41601rw.A02.A01(this.A00));
            textPaint.bgColor = -6473869;
        }
        textPaint.setTypeface(Typeface.defaultFromStyle(1));
        textPaint.setUnderlineText(false);
        textPaint.setTypeface(c2i4.A00(context));
    }
}
