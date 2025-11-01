package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class FG8 extends C99o {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32772FbK A01;
    public final /* synthetic */ String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public FG8(FbUserSession fbUserSession, C32772FbK c32772FbK, String str, String str2) {
        super(str);
        this.A01 = c32772FbK;
        this.A02 = str2;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C99o, android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) throws NumberFormatException {
        C24750yX.A0G(view, 0);
        super.onClick(view);
        C32772FbK c32772FbK = this.A01;
        String str = this.A02;
        FbUserSession fbUserSession = this.A00;
        ((G7m) C273418w.A0D(c32772FbK.A03)).A00(fbUserSession, EDK.A01(view, c32772FbK, 8), Long.parseLong(str), false);
    }
}
