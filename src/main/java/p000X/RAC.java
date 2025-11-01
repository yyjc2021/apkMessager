package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class RAC implements InterfaceC36363HPo {
    public static final Set A01;
    public static final Set A02;
    public C1Ae A00;

    static {
        ImmutableSet immutableSetA03 = ImmutableSet.A03("RelativeImageOverlayRenderer", "RelativeImageOverlay");
        C24750yX.A0C(immutableSetA03);
        A02 = immutableSetA03;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A01 = hashSetA0x;
        hashSetA0x.add(RA6.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C24750yX.A0G(persistedGLRenderer, 1);
        return new RA6(AbstractC50867Og2.A0Q(this.A00.A00.A00, persistedGLRenderer, 1));
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A02;
    }
}
