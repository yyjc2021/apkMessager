package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.H5d */
/* loaded from: classes7.dex */
public final class C35865H5d implements InterfaceC36363HPo {
    public static final Set A01;
    public static final Set A02 = C27C.A05("colorfilterrenderer");
    public final C273418w A00 = C273318u.A00(98420);

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A01 = hashSetA0x;
        hashSetA0x.add(C197879Vj.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public /* bridge */ /* synthetic */ InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C24750yX.A0G(persistedGLRenderer, 1);
        try {
            Object objA0S = ((C47P) C273418w.A0D(this.A00)).A0S(persistedGLRenderer.A00, A27.class);
            if (objA0S != null) {
                return new C197879Vj((A27) objA0S);
            }
            throw AnonymousClass001.A0O();
        } catch (IOException e) {
            throw new RuntimeException("Error recreating ColorFilterRenderer", e);
        }
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A02;
    }
}
