package p000X;

import android.net.Uri;
import android.text.TextPaint;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.FFs */
/* loaded from: classes7.dex */
public final class C32402FFs extends AbstractC30254EFd {
    public final Uri A00;
    public final FbUserSession A01;
    public final /* synthetic */ GPe A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C32402FFs(Uri uri, FbUserSession fbUserSession, GPe gPe) {
        super(null, null);
        this.A02 = gPe;
        this.A01 = fbUserSession;
        this.A00 = uri;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Uri uri = this.A00;
        boolean zAreEqual = C24750yX.areEqual(uri, GPe.A03);
        GPe gPe = this.A02;
        if (zAreEqual) {
            AbstractC93754aD.A0c((C273418w) gPe.A02.getValue()).A0B(gPe.A00, AbstractC76803hP.A03().setData(uri));
        } else {
            ((GTB) gPe.A01.getValue()).A0D(gPe.A00, uri, this.A01, EnumC93794aH.A0G);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
