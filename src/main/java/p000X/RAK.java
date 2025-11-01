package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.collect.SingletonImmutableSet;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class RAK implements InterfaceC36363HPo {
    public static final Set A00;
    public static final Set A01 = new SingletonImmutableSet("CopyRenderer");

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A00 = hashSetA0x;
        hashSetA0x.add(C8D8.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C24750yX.A0G(persistedGLRenderer, 1);
        String str = persistedGLRenderer.A01;
        if (str.hashCode() == 1836934008 && str.equals("CopyRenderer")) {
            return new C8D8(false);
        }
        throw AbstractC50864Ofz.A12("No EmptyRenderer with ", str, " key");
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A01;
    }
}
