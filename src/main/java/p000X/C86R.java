package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;

/* renamed from: X.86R */
/* loaded from: classes5.dex */
public final class C86R implements InterfaceC22181AhA {
    public final ThreadKey A00;

    public C86R(ThreadKey threadKey) {
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 0;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (interfaceC164647mX instanceof C113955Wf) {
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
            if (c113955Wf != null) {
                InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
                if ((interfaceC1519178w instanceof C130906Du) && C24750yX.areEqual(((C130906Du) interfaceC1519178w).A06, "xma_shared_album_viewer")) {
                    return true;
                }
            }
        } else if (interfaceC164647mX.B09(C1298069f.A00) != null) {
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) throws NumberFormatException {
        String str;
        AbstractC93764aE.A13(context, view, interfaceC21908AcS);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (interfaceC164647mX instanceof C113955Wf) {
            C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
            str = ((C113955Wf) interfaceC164647mX).A0F;
        } else {
            str = ((AbstractC187088rA) interfaceC164647mX).A08;
        }
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        AbstractC93754aD.A13(context);
        SharedAlbumArgs sharedAlbumArgs = new SharedAlbumArgs(this.A00, C0RG.A01, "", Long.parseLong(str));
        if (interfaceC875145mA00.Baj()) {
            B5W.A0C.A00(interfaceC875145mA00, sharedAlbumArgs);
        }
    }
}
