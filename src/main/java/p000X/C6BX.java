package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.Deprecated;

@Deprecated(message = "\n      This API is only necessary if your transport does not properly provide the needed text.  \n      If your transport is MSYS, instead of implementing the API, you should be having MSYS provide \n      the snippet, like they did for replies. (T107741875 for cleanup)\n      ")
/* renamed from: X.6BX */
/* loaded from: classes4.dex */
public final class C6BX {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public C6BX(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(65574);
        this.A02 = C273318u.A00(68352);
        this.A03 = C273318u.A00(68351);
    }
}
