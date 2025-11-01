package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* renamed from: X.IRo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38597IRo extends C4DG implements InterfaceC44137Krh {
    public C6I3 A00;
    public PlayerOrigin A01;
    public C167227rv A02;
    public C6J9 A03;
    public C6IC A04;
    public L6Q A05;
    public AnonymousClass899 A06;

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        C6J9 c6j9 = this.A03;
        C24750yX.A0G(c6j9, 1);
        DVQ dvq = new DVQ();
        dvq.A00 = c6j9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G1(null, dvq, AbstractC22358AkJ.A0o(c49352Fl, AbstractC22358AkJ.A0p(KGA.A00, false), new C36872Heh(this, 11)));
    }
}
