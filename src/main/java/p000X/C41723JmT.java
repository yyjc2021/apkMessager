package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.List;
import java.util.Set;

/* renamed from: X.JmT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41723JmT {
    public static final PlayerOrigin A0E = new PlayerOrigin(EnumC131616Hn.A0H, "media_sync");
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public LithoView A04;
    public C40561pr A05;
    public C42589KDj A06;
    public C6J9 A07;
    public List A08;
    public Set A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public static final void A00(C41723JmT c41723JmT) {
        LithoView lithoView = c41723JmT.A04;
        if (lithoView == null || !C18N.A1X(C1CO.A08(), 2342156983473020920L)) {
            return;
        }
        AbstractC93754aD.A0I(c41723JmT.A02).post(new KSG(lithoView.getContext()));
    }

    public final C6IC A01() {
        C6J9 c6j9 = this.A07;
        if (c6j9 != null) {
            C167327sI c167327sIA06 = ((C131276Fw) C273418w.A0D(this.A03)).A06(A0E, c6j9.A03());
            if (c167327sIA06 != null) {
                return c167327sIA06.A14();
            }
        }
        return null;
    }

    public final void A02(FbUserSession fbUserSession) {
        InterfaceC78153k7 interfaceC78153k7;
        C24750yX.A0G(fbUserSession, 0);
        this.A05.A02(this.A06);
        A00(this);
        LithoView lithoView = this.A04;
        if (lithoView != null && !this.A0D) {
            this.A0D = true;
            lithoView.A0y();
            ((BaseMountingView) lithoView).A0J.A0F();
            ComponentTree componentTree = lithoView.A00;
            if (componentTree != null && (interfaceC78153k7 = componentTree.A08) != null) {
                interfaceC78153k7.Bki(C0RG.A0C);
            }
            lithoView.A0m();
            lithoView.A12(null);
            this.A0B = false;
            this.A0D = false;
        }
        this.A0C = false;
    }
}
