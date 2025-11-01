package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KDZ implements InterfaceC44451Kwt {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C42348K4b A01;

    public KDZ(FbUserSession fbUserSession, C42348K4b c42348K4b) {
        this.A01 = c42348K4b;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44451Kwt
    public void Bzr() {
        this.A01.A0J();
    }

    @Override // p000X.InterfaceC44451Kwt
    public void CAB(boolean z) {
        EnumC39851Ivw enumC39851Ivw;
        C40911JXo c40911JXo = this.A01.A0Q;
        if (c40911JXo != null) {
            C42041JuR c42041JuR = c40911JXo.A01;
            if (z) {
                enumC39851Ivw = EnumC39851Ivw.A0L;
            } else if (c42041JuR.A0s != EnumC39851Ivw.A0L) {
                return;
            } else {
                enumC39851Ivw = EnumC39851Ivw.A0I;
            }
            C42041JuR.A0H(c42041JuR, enumC39851Ivw);
        }
    }
}
