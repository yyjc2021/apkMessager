package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* renamed from: X.DWz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28374DWz implements InterfaceC164347m0 {
    public final List A00;
    public final C0K4 A01;

    public C28374DWz(Context context, FbUserSession fbUserSession, List list) {
        this.A00 = list;
        this.A01 = AnonymousClass016.A01(new C187438rn(2, context, fbUserSession));
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return ECE.A00(388);
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        interfaceC164647mX.B09(C148626wL.A00);
        return false;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) {
        C24750yX.A0I(threadKey, interfaceC164647mX);
        C24750yX.A0G(fbUserSession, 3);
        interfaceC164647mX.B09(C148626wL.A00);
    }
}
