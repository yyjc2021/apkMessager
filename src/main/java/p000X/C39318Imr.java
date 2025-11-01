package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Imr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39318Imr extends AbstractC40250J6n {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ InterfaceC164647mX A02;
    public final /* synthetic */ Function1 A03;
    public final /* synthetic */ C0BN A04;

    public C39318Imr(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX, Function1 function1, C0BN c0bn) {
        this.A04 = c0bn;
        this.A03 = function1;
        this.A01 = threadKey;
        this.A02 = interfaceC164647mX;
        this.A00 = fbUserSession;
    }

    public void A01(C39319Imt c39319Imt, int i) {
        C24750yX.A0G(c39319Imt, 0);
        if (i != 3 || this.A04.element) {
            return;
        }
        ((InterfaceC164337lz) this.A03.invoke(this.A01)).CvF(this.A00, null, this.A02, AbstractC147366u7.A00(C0RG.A00), null);
    }

    public C39318Imr() {
    }
}
