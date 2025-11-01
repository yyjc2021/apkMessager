package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ArB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22760ArB implements InterfaceC30531Og {
    public final C273418w A00;
    public final InterfaceC162617j1 A01;
    public final Context A02;

    @NeverInline
    public C22760ArB(Context context, InterfaceC162617j1 interfaceC162617j1) {
        C24750yX.A0G(interfaceC162617j1, 2);
        this.A02 = context;
        this.A01 = interfaceC162617j1;
        this.A00 = C273518x.A00(82551);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (AbstractC22353AkE.A1b(str)) {
            OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
            C24750yX.A0G(onThreadOpened, 0);
            ThreadKey threadKey = onThreadOpened.A01;
            if (threadKey.A17() && C18N.A1X(C22937Au9.A00(this.A00.A00), 36314786019287880L)) {
                EnumC28021Bz enumC28021Bz = (EnumC28021Bz) onThreadOpened.A02.A01(EnumC28021Bz.class);
                C27112Cp3 c27112Cp3 = (C27112Cp3) AbstractC22358AkJ.A0u(this.A01.BJK(), 83161);
                c27112Cp3.A00 = threadKey;
                c27112Cp3.A01 = enumC28021Bz;
                return;
            }
        } else if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            throw C18P.A0c(str);
        }
        C27112Cp3 c27112Cp32 = (C27112Cp3) AbstractC22358AkJ.A0u(this.A01.BJK(), 83161);
        c27112Cp32.A00 = null;
        c27112Cp32.A01 = null;
    }
}
