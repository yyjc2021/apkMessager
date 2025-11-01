package p000X;

import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.videocodec.effects.model.SolidColorData;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class RAG implements InterfaceC36363HPo {
    public static final Set A02;
    public static final Set A03 = C27C.A05("SolidColorRenderer");
    public C1Ae A00;
    public InterfaceC12750aj A01;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A02 = hashSetA0x;
        hashSetA0x.add(P62.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public /* bridge */ /* synthetic */ InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C24750yX.A0G(persistedGLRenderer, 1);
        C32964Fg8 c32964Fg8 = (C32964Fg8) this.A01.get();
        String str = persistedGLRenderer.A00;
        C24750yX.A0C(str);
        SolidColorData solidColorData = (SolidColorData) c32964Fg8.A01(str, SolidColorData.class);
        C24750yX.A0G(solidColorData, 1);
        P62 p62 = new P62();
        p62.A04 = solidColorData;
        int i = solidColorData.A00;
        p62.A03 = Color.red(i);
        p62.A02 = Color.green(i);
        p62.A01 = Color.blue(i);
        p62.A00 = Color.alpha(i);
        return p62;
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A03;
    }
}
