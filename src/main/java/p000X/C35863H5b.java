package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.H5b */
/* loaded from: classes7.dex */
public final class C35863H5b implements InterfaceC36363HPo {
    public static final Set A02;
    public static final Set A03 = C27C.A05("LowlightRenderer");
    public C1Ae A00;
    public InterfaceC12750aj A01;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A02 = hashSetA0x;
        hashSetA0x.add(C197869Vi.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public /* bridge */ /* synthetic */ InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C24750yX.A0G(persistedGLRenderer, 1);
        C32964Fg8 c32964Fg8 = (C32964Fg8) this.A01.get();
        String str = persistedGLRenderer.A00;
        C24750yX.A0C(str);
        A27 a27 = (A27) c32964Fg8.A01(str, A27.class);
        C24750yX.A0G(a27, 1);
        return new C197869Vi(a27);
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A03;
    }
}
