package p000X;

import android.content.Context;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* renamed from: X.IRa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38584IRa extends C4DG {
    public C6I3 A00;
    public PlayerOrigin A01;
    public C6J9 A02;
    public C6IC A03;
    public AnonymousClass899 A04;

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        C49402Fq c49402FqA0o = AbstractC22358AkJ.A0o(c49352Fl, JIE.A00, new L9C(this, 6));
        Context contextA00 = C41681s6.A00(c49352Fl.A06);
        C6J9 c6j9 = this.A02;
        C24750yX.A0G(c6j9, 2);
        KGG kgg = new KGG();
        kgg.A00 = contextA00;
        kgg.A01 = c6j9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G1(C29X.A02, kgg, c49402FqA0o);
    }
}
