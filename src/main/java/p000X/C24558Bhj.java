package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bhj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24558Bhj extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public MigColorScheme A02;
    public MusicData A03;
    public Integer A04;

    /* JADX WARN: Removed duplicated region for block: B:11:0x00af  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0Y;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA0P = AbstractC22359AkK.A0P("notes_song_information");
        AbstractC22358AkJ.A1J(c51932RwA0P);
        AbstractC22358AkJ.A14(new C43511vg(), c479229a, c51932RwA0P, 350);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        int iA00 = enumC45451zD.A00();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0m(0, AbstractC22352AkD.A05(iA00 + enumC45451zD2.A00())), 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Integer num = this.A04;
        Integer num2 = C0RG.A0C;
        if (num == num2 || AbstractC22361AkM.A1T()) {
            C29X c29xA0J = AbstractC22361AkM.A0J(AbstractC165637oT.A0O(null, num2, 96.0d, 0), 147.0d, 0);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            String str = this.A03.A09;
            C24750yX.A0G(str, 1);
            C24557Bhi c24557Bhi = new C24557Bhi();
            c24557Bhi.A04 = str;
            c24557Bhi.A00 = 96.0f;
            c24557Bhi.A03 = 96.0f;
            c24557Bhi.A02 = 50.0f;
            c24557Bhi.A01 = 51.0f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V3.A00(c24557Bhi);
            c1gbA0Y = AbstractC165607oQ.A0Y(new C24920BnZ(str, Float.valueOf(96.0f)), c41681s63, c2h4A0V3, c29xA0J);
        } else {
            c1gbA0Y = new C24920BnZ(this.A03.A09, null);
        }
        AbstractC22359AkK.A1K(c1gbA0Y, c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y);
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, null, EnumC51922Rv.LOCAL, "notes_song_information");
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        Integer num3 = C0RG.A00;
        C29X c29xA0N = AbstractC22361AkM.A0N(C61692qy.A01(null, num3, c28u, 1), c2h4A0V4, num3, C01882._name_removed__res_0x7f1900b5, 0);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V5, 0);
        MusicData musicData = this.A03;
        String str2 = musicData.A0C;
        boolean z2 = musicData.A0E;
        C29T c29t = C29T.A0D;
        int i = AbstractC49822Hj.A03(c29t).textSizeSp;
        MigColorScheme migColorScheme = this.A02;
        if (this.A04 != num2) {
            z = AbstractC22361AkM.A1T();
        }
        c2heA0p.A2q(AbstractC127215z2.A00(migColorScheme, null, str2, i, z2, z));
        c2heA0p.A2o(c29t);
        c2heA0p.A2U();
        c2heA0p.A2p(migColorScheme);
        c2heA0p.A2Q();
        AbstractC165617oR.A1G(c2heA0p, enumC45451zD2);
        c2heA0p.A2R();
        c2heA0p.A2g(1);
        AbstractC22361AkM.A1E(c41681s64, c2h4A0V5, c2h4A0V4, c29xA0N, c2heA0p);
        C2HE c2heA05 = C2H9.A05(c41681s64, 0);
        AbstractC165627oS.A1O(c2heA05, this.A03.A0B);
        c2heA05.A2p(this.A02);
        c2heA05.A2Q();
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V4, c2h4A0V, c29xA0X, c2heA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29x);
    }
}
