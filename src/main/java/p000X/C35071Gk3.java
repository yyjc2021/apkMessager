package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.Gk3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35071Gk3 implements InterfaceC36286HMm {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC36265HLr A02;
    public final /* synthetic */ InterfaceC36290HMq A03;
    public final /* synthetic */ FRXParams A04;
    public final /* synthetic */ C6W0 A05;

    public C35071Gk3(C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36265HLr interfaceC36265HLr, InterfaceC36290HMq interfaceC36290HMq, FRXParams fRXParams, C6W0 c6w0) {
        this.A05 = c6w0;
        this.A01 = fbUserSession;
        this.A04 = fRXParams;
        this.A00 = c0x0;
        this.A02 = interfaceC36265HLr;
        this.A03 = interfaceC36290HMq;
    }

    @Override // p000X.InterfaceC36286HMm
    public /* bridge */ /* synthetic */ void onResult(Object obj) {
        C6W0 c6w0 = this.A05;
        FbUserSession fbUserSession = this.A01;
        FRXParams fRXParams = this.A04;
        C35072Gk4 c35072Gk4 = new C35072Gk4(this.A00, fbUserSession, this.A02, this.A03, fRXParams, c6w0, (User) obj);
        ThreadSummary threadSummary = fRXParams.A05;
        if (threadSummary == null) {
            c35072Gk4.onResult(null);
        } else {
            ((C30299EHe) C273418w.A0D(c6w0.A05)).A02(new C35065Gjw(c35072Gk4, 4), threadSummary);
        }
    }
}
