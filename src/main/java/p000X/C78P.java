package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.78P */
/* loaded from: classes4.dex */
public final class C78P {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final C113225St A02;
    public final C143536nK A03;
    public final InterfaceC90084Ig A04;

    public C78P(FbUserSession fbUserSession, ThreadKey threadKey, C143536nK c143536nK, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC90084Ig, 2);
        C24750yX.A0G(threadKey, 3);
        this.A00 = fbUserSession;
        this.A04 = interfaceC90084Ig;
        this.A01 = threadKey;
        this.A03 = c143536nK;
        this.A02 = (C113225St) C272118f.A01(68529);
    }
}
