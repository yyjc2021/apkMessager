package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.musicpicker.model.MusicData;

/* renamed from: X.BdY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24299BdY extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public BW8 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6A0N);
        c22594AoDA05.A2R(8.0f);
        c22594AoDA05.A2P();
        C22594AoD.A07(c22594AoDA05, this.A01);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0j, 0, Double.doubleToRawLongBits(170.0d));
        long jA0A = AbstractC22357AkI.A0A();
        Integer num = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jA0A);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2T("NoteCreationInspirationMusicComponent");
        c53eA06.A0p(40.0f);
        c53eA06.A0a(40.0f);
        AbstractC22354AkF.A1E(c53eA06, this.A02.A00.A09);
        AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0P());
        AbstractC49322Fi.A00(c53eA06, C61672qw.A00(null, num, 0.0f, 1));
        c53eA06.A28("android.view.View");
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        C29X c29xA0J = AbstractC22363AkO.A0J(AbstractC22362AkN.A0f(null, C0RG.A00, this.A01.BCJ()), EnumC45451zD.A05, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        MigColorScheme migColorScheme = this.A01;
        c2heA05.A2p(migColorScheme);
        MusicData musicData = this.A02.A00;
        c2heA05.A2q(musicData.A0C);
        C29T c29t = C29T.A05;
        c2heA05.A2o(c29t);
        c2heA05.A2U();
        c2heA05.A2R();
        c2heA05.A2g(1);
        AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
        if (musicData.A0E) {
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s63, migColorScheme, 0);
            c2heA0n.A2q(AbstractC127215z2.A00(migColorScheme, null, "", AbstractC49822Hj.A03(c29t).textSizeSp, true, false));
            c2heA0n.A2o(c29t);
            c2heA0n.A2U();
            AbstractC49322Fi.A00(c2heA0n, AbstractC165647oU.A0Q(null, C0RG.A01, num, 0.0f, 1));
            AbstractC93744aC.A1H(c2h4A0V3, c2heA0n);
        }
        C2HE c2heA0e = AbstractC22353AkE.A0e(C2H5.A0T(c41681s62, c2h4A0V3), c41681s62, c2h4A0V2, 0);
        c2heA0e.A2p(this.A01);
        c2heA0e.A2q(this.A02.A00.A0B);
        c2heA0e.A2o(C29T.A0B);
        c2heA0e.A2V();
        c2heA0e.A2R();
        c2heA0e.A2g(1);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0e);
        return C22594AoD.A06(c22594AoDA05, AbstractC165617oR.A0J(C2H5.A0C(c41681s6, c2h4A0V2, c29xA0J), c41681s6A0N, c2h4A0V, c29xA002));
    }
}
