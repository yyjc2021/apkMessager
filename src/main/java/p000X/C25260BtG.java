package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* renamed from: X.BtG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25260BtG extends C4DG {
    public FbUserSession A00;
    public C40901JXe A01;
    public ThreadKey A02;
    public C6I3 A03;
    public PlayerOrigin A04;
    public C167227rv A05;
    public C6J9 A06;
    public C6IC A07;
    public L6Q A08;
    public AnonymousClass899 A09;

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        C6J9 c6j9 = this.A06;
        C24750yX.A0G(c6j9, 1);
        DVM dvm = new DVM();
        dvm.A00 = c6j9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C49402Fq c49402FqA0o = AbstractC22358AkJ.A0o(c49352Fl, AbstractC22358AkJ.A0p(new C28316DUk(this), false), new C22554AnZ(this, 46));
        C29X c29xA0d = null;
        if (this.A01.A01(this.A00, this.A02)) {
            C29Y c29y = C29X.A02;
            c29xA0d = AbstractC165607oQ.A0d(AbstractC22361AkM.A0L(null, 1), AbstractC165607oQ.A0s(C0RG.A01, 1, AbstractC165617oR.A04()));
        }
        return new C2G1(c29xA0d, dvm, c49402FqA0o);
    }
}
