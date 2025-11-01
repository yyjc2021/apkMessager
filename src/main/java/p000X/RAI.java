package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class RAI implements InterfaceC36363HPo {
    public static final Set A03;
    public static final Set A04 = C27C.A05(RA7.__redex_internal_original_name);
    public C1Ae A00;
    public C273418w A01;
    public InterfaceC12750aj A02;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A03 = hashSetA0x;
        hashSetA0x.add(RA7.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public /* bridge */ /* synthetic */ InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C24750yX.A0G(persistedGLRenderer, 1);
        C32964Fg8 c32964Fg8 = (C32964Fg8) this.A02.get();
        String str = persistedGLRenderer.A00;
        C24750yX.A0C(str);
        return ((HTL) C273418w.A0D(this.A01)).A1U((C53908QiQ) c32964Fg8.A01(str, C53908QiQ.class), true);
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A04;
    }
}
