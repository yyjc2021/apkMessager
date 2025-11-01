package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class M0o extends C9Ue {

    /* renamed from: $t */
    public final int f2782$t;
    public final Object A00;
    public final Object A01;

    public M0o(Object obj, Object obj2, int i) {
        this.f2782$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C9Ue
    public void A00() {
        switch (this.f2782$t) {
            case 0:
                C48639NDr.A00((C48639NDr) this.A00).A02(C0RG.A0C);
                break;
            case 1:
                C8JM.A06((C8JM) C273418w.A0D(AbstractC29061Hl.A02((AnonymousClass473) this.A00, 68187)), "link_call_media_permission_denied");
                ECG.A1S((AbstractC62992t9) this.A01, false);
                break;
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        switch (this.f2782$t) {
            case 0:
                C48639NDr c48639NDr = (C48639NDr) this.A00;
                C48702NLo c48702NLoA00 = C48639NDr.A00(c48639NDr);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                c48702NLoA00.A02(C0RG.A01);
                ListenableFuture listenableFutureA00 = NN4.A00((NN4) C28231Dh.A01(c48639NDr.A00, 132472));
                C1E6.A0C(c48639NDr.A06, L9u.A00(fbUserSession, c48639NDr, 22), listenableFutureA00);
                break;
            case 1:
                C8JM.A06((C8JM) C273418w.A0D(AbstractC29061Hl.A02((AnonymousClass473) this.A00, 68187)), "link_call_media_permission_fulfilled");
                ECG.A1S((AbstractC62992t9) this.A01, true);
                break;
        }
    }
}
