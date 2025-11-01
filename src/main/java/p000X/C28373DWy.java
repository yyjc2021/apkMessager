package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.activation.messagepostauthor.model.MessagePostAuthorItem;

/* renamed from: X.DWy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28373DWy implements InterfaceC164347m0 {
    public final Context A00;
    public final FbUserSession A01;

    public C28373DWy(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "MessagePostAuthorSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C9IU c9iu;
        MessagePostAuthorItem messagePostAuthorItem;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (!(interfaceC164647mX instanceof C5W2) || (c9iu = (C9IU) interfaceC164647mX.B09(C28487Dbd.A00)) == null || (messagePostAuthorItem = (MessagePostAuthorItem) c9iu.A00) == null) {
            return false;
        }
        return messagePostAuthorItem.A0A || messagePostAuthorItem.A00 != null;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) {
        C24750yX.A0I(threadKey, interfaceC164647mX);
        C24750yX.A0G(fbUserSession, 3);
        AbstractC272018e.A05(147594);
    }
}
