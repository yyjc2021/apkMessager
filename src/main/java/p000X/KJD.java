package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class KJD implements InterfaceC878647k {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C38823Iad A03;
    public final /* synthetic */ String A04;

    public KJD(Context context, FbUserSession fbUserSession, C38823Iad c38823Iad, String str, int i) {
        this.A03 = c38823Iad;
        this.A04 = str;
        this.A00 = i;
        this.A01 = context;
        this.A02 = fbUserSession;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        InterfaceC44515Kxx interfaceC44515Kxx;
        int i;
        J3T j3t = (J3T) obj;
        C38823Iad c38823Iad = this.A03;
        int i2 = this.A00;
        Context context = this.A01;
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKey = j3t.A00;
        if (threadKey == null) {
            return C1E6.A09(GSH.error(FN3.A0T));
        }
        threadKey.A0z();
        if (j3t.A01) {
            interfaceC44515Kxx = (InterfaceC44515Kxx) C1C7.A04(fbUserSession, 100930);
            i = 100924;
        } else {
            interfaceC44515Kxx = (InterfaceC44515Kxx) C1C7.A04(fbUserSession, 82897);
            i = 82899;
        }
        InterfaceC44516Kxy interfaceC44516Kxy = (InterfaceC44516Kxy) C1C7.A04(fbUserSession, i);
        try {
            C119495kE c119495kEALp = ((C119475kC) C1C7.A04(fbUserSession, 82895)).ALp();
            String strA0z = threadKey.A0z();
            SettableFuture settableFutureA0f = C18N.A0f();
            new C119525kH(new KAR(), c119495kEALp).A00(new C42332K3l(c38823Iad, settableFutureA0f, strA0z, 1));
            return C2AA.A00(new KJE(context, fbUserSession, interfaceC44515Kxx, c119495kEALp, interfaceC44516Kxy, c38823Iad, j3t, i2), settableFutureA0f, C18N.A14(c38823Iad.A01));
        } catch (Exception e) {
            C18960nH.A0Q("ShareLocationRequestHandler", e, "Error in location sharing orchestration");
            return C1E6.A09(GSH.error(FN3.A0T));
        }
    }
}
