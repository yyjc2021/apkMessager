package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: X.84E, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84E implements InterfaceC22350AkB {
    public static final Set A05;
    public final Context A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final FbUserSession A03;
    public final InterfaceC90084Ig A04;

    static {
        Set setSingleton = Collections.singleton("xma_shared_album_viewer");
        C24750yX.A0C(setSingleton);
        A05 = setSingleton;
    }

    @NeverInline
    public C84E(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0J(1, fbUserSession, context, threadKey, interfaceC90084Ig);
        this.A03 = fbUserSession;
        this.A00 = context;
        this.A02 = threadKey;
        this.A04 = interfaceC90084Ig;
        this.A01 = C273318u.A00(83174);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C0X0 c0x0BjJ;
        Long lA0g;
        C194929Hh c194929Hh;
        InterfaceC1519178w interfaceC1519178w;
        C24750yX.A0G(view, 0);
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (A05.contains(c130906Du.A06) && (c0x0BjJ = this.A04.BjJ()) != null) {
            ThreadKey threadKey = this.A02;
            if (threadKey.A15()) {
                C9IU c9iu = (C9IU) c113955Wf.B09(C68U.A00);
                if (c9iu != null && (c194929Hh = (C194929Hh) AbstractC12100Xa.A0V((List) c9iu.A00)) != null && (interfaceC1519178w = (InterfaceC1519178w) c194929Hh.A02) != null) {
                    lA0g = ((C130906Du) interfaceC1519178w).A05;
                }
            } else {
                lA0g = AbstractC18180ln.A0g(c113955Wf.A0F);
            }
            if (lA0g != null) {
                SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(threadKey, C0RG.A01, "", lA0g.longValue());
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                FbUserSession fbUserSession = this.A03;
                C22470AmA.A08(threadKey, (C22470AmA) C273418w.A0D(this.A01), "click", "photo_pile", sharedAlbumArgs.A00);
                AbstractC26507Ceg.A00(this.A00, c0x0BjJ, fbUserSession, interfaceC875145mA00, sharedAlbumArgs);
                return true;
            }
        }
        return false;
    }
}
