package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class FgH {
    public C1Ae A00;
    public Set A01;

    public final InterfaceC22245AiP A00(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C24750yX.A0I(fbUserSession, persistedGLRenderer);
        for (InterfaceC36363HPo interfaceC36363HPo : this.A01) {
            if (interfaceC36363HPo.DEA().contains(persistedGLRenderer.A01)) {
                return interfaceC36363HPo.ALY(fbUserSession, persistedGLRenderer);
            }
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("PersistedGLRendererRegistry: factory not found for ", persistedGLRenderer.A01, " - did you forget to multi-bind it?"));
    }

    public final ImmutableList A01(FbUserSession fbUserSession, List list) {
        ImmutableList.Builder builderA0j = ECG.A0j(list, 1);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builderA0j.add((Object) A00(fbUserSession, (PersistedGLRenderer) it.next()));
        }
        return C1C4.A01(builderA0j);
    }
}
