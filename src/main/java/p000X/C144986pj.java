package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144986pj {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final InterfaceC22134AgK A02;
    public final C61Y A03;

    public C144986pj(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22134AgK interfaceC22134AgK, C61Y c61y) {
        C24750yX.A0G(c61y, 3);
        C24750yX.A0G(interfaceC22134AgK, 4);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A03 = c61y;
        this.A02 = interfaceC22134AgK;
    }

    public static final void A00(C144986pj c144986pj, String str) {
        c144986pj.A03.A00(new C6CW(C0RG.A01, str, null, false));
        c144986pj.A02.DHY(str);
    }
}
