package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DX0 implements InterfaceC164347m0 {
    public final Context A00;
    public final FbUserSession A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, C29675DwU.A00(this, 34));

    public DX0(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "ProfileDirectoryMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C9IU c9iu;
        C24750yX.A0G(interfaceC164647mX, 0);
        return (!(interfaceC164647mX instanceof C5W2) || (c9iu = (C9IU) interfaceC164647mX.B09(C148676wQ.A00)) == null || c9iu.A00 == null) ? false : true;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) {
        Object obj;
        C24750yX.A0I(threadKey, interfaceC164647mX);
        C24750yX.A0G(fbUserSession, 3);
        C9IU c9iu = (C9IU) interfaceC164647mX.B09(C148676wQ.A00);
        if (c9iu == null || (obj = c9iu.A00) == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC42681u7.A02(null, null, new C29042Dm4(obj, this, fbUserSession, threadKey, interfaceC164647mX, str2, str, null, 2), AbstractC93754aD.A10(), 3);
    }
}
