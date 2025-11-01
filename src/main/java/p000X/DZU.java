package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;

/* loaded from: classes6.dex */
public final class DZU implements InterfaceC60152UAw {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C137236bs A01;
    public final /* synthetic */ C71I A02;

    public DZU(FbUserSession fbUserSession, C137236bs c137236bs, C71I c71i) {
        this.A02 = c71i;
        this.A01 = c137236bs;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC60152UAw
    public void Bw4() {
        this.A02.A0B.C5s(false, 0);
    }

    @Override // p000X.InterfaceC60152UAw
    public void BwB() {
        C52052Sj c52052Sj = this.A02.A0C.A00;
        C27066CoJ c27066CoJ = new C27066CoJ();
        c27066CoJ.A00 = false;
        AbstractC22352AkD.A1J(c52052Sj, c27066CoJ);
        AbstractC167517se.A02(this.A01, DrawerExpandStatusChangedEvent.A03);
    }

    @Override // p000X.InterfaceC60152UAw
    public void C44() {
        C52052Sj c52052Sj = this.A02.A0C.A00;
        C27066CoJ c27066CoJ = new C27066CoJ();
        c27066CoJ.A00 = true;
        AbstractC165617oR.A1N(c52052Sj, c27066CoJ);
        AbstractC167517se.A02(this.A01, DrawerExpandStatusChangedEvent.A04);
    }

    @Override // p000X.InterfaceC60152UAw
    public void C8K(int i) {
        this.A02.A0B.C26(i);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CIV(int i) {
        C71I c71i = this.A02;
        c71i.A09.get();
        c71i.A0B.C5s(true, i);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CLj(boolean z) {
        this.A02.A0B.CLn(z);
    }

    @Override // p000X.InterfaceC60152UAw
    public void CQb(boolean z) {
    }
}
