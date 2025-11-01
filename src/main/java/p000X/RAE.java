package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.collect.SingletonImmutableSet;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class RAE implements InterfaceC36363HPo {
    public static final Set A02;
    public static final Set A03 = new SingletonImmutableSet("SwipeableFrame");
    public C1Ae A00;
    public InterfaceC12750aj A01;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A02 = hashSetA0x;
        hashSetA0x.add(RA8.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C24750yX.A0G(persistedGLRenderer, 1);
        C32964Fg8 c32964Fg8 = (C32964Fg8) this.A01.get();
        String str = persistedGLRenderer.A00;
        C24750yX.A0C(str);
        return new RA8((C23861BOo) c32964Fg8.A01(str, C23861BOo.class));
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A03;
    }
}
