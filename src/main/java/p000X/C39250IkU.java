package p000X;

import android.text.TextPaint;
import android.view.View;

/* renamed from: X.IkU */
/* loaded from: classes8.dex */
public final class C39250IkU extends AbstractC30254EFd {
    public final /* synthetic */ AbstractC41993JtO A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39250IkU(AbstractC41993JtO abstractC41993JtO, String str, String str2) {
        super(str, str2);
        this.A00 = abstractC41993JtO;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        this.A00.A06();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
    }
}
