package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class CG2 extends C99o {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C27335Cst A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CG2(FbUserSession fbUserSession, C27335Cst c27335Cst, String str) {
        super(str);
        this.A01 = c27335Cst;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C99o, android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        ((C187228rQ) C273418w.A0D(this.A01.A05)).A01(AbstractC93734aB.A0B(view), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/1039542879410863"), this.A00);
    }
}
