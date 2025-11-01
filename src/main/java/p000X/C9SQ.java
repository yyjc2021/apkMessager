package p000X;

import android.view.KeyEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import java.util.List;

/* renamed from: X.9SQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9SQ extends XMALinearLayout {
    public List A00;

    @Override // com.facebook.messaging.xma.p073ui.XMALinearLayout
    public void A0F(FbUserSession fbUserSession, InterfaceC187018r0 interfaceC187018r0) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            C24750yX.A0C(childAt);
            if (childAt instanceof InterfaceC22007Ae4) {
                ((InterfaceC22007Ae4) childAt).D6v(fbUserSession, interfaceC187018r0);
            }
        }
    }
}
