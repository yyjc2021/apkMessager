package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class CG3 extends C99o {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CG3(FbUserSession fbUserSession, String str) {
        super(str);
        this.A01 = str;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C99o, android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        D0I.A01(AbstractC93734aB.A0B(view), this.A00, this.A01);
    }
}
