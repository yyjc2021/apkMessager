package p000X;

import android.text.TextPaint;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class FFt extends AbstractC30254EFd {
    public final /* synthetic */ MigColorScheme A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Function1 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FFt(MigColorScheme migColorScheme, String str, String str2, Function1 function1) {
        super(str, "android.widget.Button");
        this.A02 = function1;
        this.A01 = str2;
        this.A00 = migColorScheme;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.A02.invoke(this.A01);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.A00.AwF());
    }
}
