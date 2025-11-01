package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6BM */
/* loaded from: classes4.dex */
public final class C6BM implements InterfaceC163227k6 {
    public InterfaceC164647mX A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final EnumC93794aH A03;

    public C6BM(FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH) {
        C24750yX.A0G(enumC93794aH, 1);
        C24750yX.A0G(fbUserSession, 3);
        this.A03 = enumC93794aH;
        this.A02 = threadKey;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC163227k6
    public void CBk(View view, String str) {
        if (str != null) {
            C187228rQ c187228rQ = (C187228rQ) AbstractC272018e.A05(66261);
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    FbUserSession fbUserSession = this.A01;
                    c187228rQ.A03(AbstractC93734aB.A0B(view), uriA04, fbUserSession, this.A02, this.A03, this.A00, null);
                    return;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            C18960nH.A0G("LinkClickHandler", "Unable to parse URI");
            AbstractC40470JFp.A00(null, view, AbstractC93744aC.A0k(view.getResources(), 2132024695), -1).A01();
        }
    }
}
