package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DP0 implements InterfaceC21956AdF {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C187228rQ A02;
    public final /* synthetic */ B4X A03;
    public final /* synthetic */ EnumC93794aH A04;
    public final /* synthetic */ C113955Wf A05;

    public DP0(Context context, ThreadKey threadKey, C187228rQ c187228rQ, B4X b4x, EnumC93794aH enumC93794aH, C113955Wf c113955Wf) {
        this.A02 = c187228rQ;
        this.A03 = b4x;
        this.A00 = context;
        this.A04 = enumC93794aH;
        this.A05 = c113955Wf;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC21956AdF
    public final void BQP(Uri uri) {
        C24750yX.A0G(uri, 0);
        C187228rQ c187228rQ = this.A02;
        FbUserSession fbUserSession = this.A03.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c187228rQ.A03(this.A00, uri, fbUserSession, this.A01, this.A04, this.A05, C18O.A0e());
    }
}
