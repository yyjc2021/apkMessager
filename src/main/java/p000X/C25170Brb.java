package p000X;

import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25170Brb extends C1H4 {
    public static final C273418w A06 = AbstractC165607oQ.A0M();
    public FbUserSession A00;
    public B5M A01;
    public MigColorScheme A02;
    public BQR A03;
    public boolean A04;
    public boolean A05;

    @NeverInline
    public C25170Brb(FbUserSession fbUserSession, B5M b5m, MigColorScheme migColorScheme, BQR bqr, boolean z, boolean z2) {
        AbstractC165637oT.A1P(fbUserSession, migColorScheme, bqr);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A05 = z;
        this.A03 = bqr;
        this.A04 = z2;
        this.A01 = b5m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        long j;
        int i;
        String strA0f;
        String strA0Z;
        C1GB c1gbA0E;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C6G4 c6g4A05 = C6G3.A05(c41681s6A0N);
        c6g4A05.A0q(100.0f);
        MigColorScheme migColorScheme = this.A02;
        c6g4A05.A2X(migColorScheme.BHB());
        AbstractC22355AkG.A1Q(c6g4A05, migColorScheme);
        c6g4A05.A2U(8.0f);
        c6g4A05.A2S(24.0f);
        FbUserSession fbUserSession = this.A00;
        long jA06 = AbstractC22357AkI.A06();
        long jA0G = AbstractC165627oS.A0G();
        long jA0E = AbstractC165627oS.A0E();
        Integer num = C0RG.A06;
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(num, 0, jA06), 0, jA0G);
        Integer num2 = C0RG.A03;
        C29X c29xA00 = C61682qx.A00(c29xA0W, num2, 0, jA0E);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA002 = C61672qw.A00(C61682qx.A00(null, num2, 0, jA0F), C0RG.A00, 100.0f, 0);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        BQR bqr = this.A03;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(bqr.A05);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C53E c53eA06 = AbstractC22354AkF.A06(uriA04, c41681s62);
        AbstractC22357AkI.A1D(c53eA06);
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        c53gA0Q.A04(AbstractC165617oR.A0D(A06).A04(EnumC34131dQ.A02));
        AbstractC22358AkJ.A19(c53eA06, c53gA0Q, C53V.A05);
        AbstractC22354AkF.A1F(c53eA06, "PromptResponseEntryComponent");
        c53eA06.A1t(AnonymousClass277.END, 8.0f);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V2);
        C29X c29xA003 = C61682qx.A00(null, C0RG.A02, 0, jA0F);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c2h4A0V3.A00, false);
        c2heA0o.A2q(bqr.A06);
        MigColorScheme migColorScheme2 = this.A02;
        c2heA0o.A2p(migColorScheme2);
        C29T c29t = C29T.A05;
        c2heA0o.A2o(c29t);
        c2heA0o.A2U();
        AbstractC165627oS.A1H(c2heA0o.A2N(), c41681s62, c2h4A0V3, c2h4A0V2, c29xA003);
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s62, false);
        if (this.A05) {
            strA0Z = "";
        } else {
            Context contextA00 = C41681s6.A00(c41681s62);
            long jA00 = C273418w.A00(D4E.A00) - this.A03.A00;
            if (jA00 < 60000) {
                strA0f = C18N.A0t(contextA00, 2132031137);
            } else {
                if (jA00 < 3600000) {
                    j = jA00 / 60000;
                    i = 2132031138;
                } else {
                    j = jA00 / 3600000;
                    i = 2132031136;
                }
                strA0f = C18O.A0f(contextA00, Long.valueOf(j), i);
                C24750yX.A0F(strA0f);
            }
            strA0Z = AbstractC10760Rg.A0Z("\u00b7 ", strA0f);
        }
        AbstractC22360AkL.A1I(migColorScheme2, c2heA0o2, strA0Z);
        c2heA0o2.A0K();
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0o2);
        if (this.A04) {
            C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s62, false);
            c2heA0o3.A2h(2132031117);
            c2heA0o3.A2p(this.A02);
            c2heA0o3.A2o(c29t);
            AbstractC22352AkD.A1N(c2heA0o3);
            AbstractC165617oR.A1S(c2heA0o3, C22404Al4.A0B(this, 40));
            c1gbA0E = c2heA0o3.A2N();
        } else if (this.A03.A07) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C2GG c2ggA05 = C2GF.A05(c41681s62);
            c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A2l, c45761zkA0O);
            AbstractC22354AkF.A1D(c2ggA05, this.A02);
            c2ggA05.A0p(20.0f);
            c2ggA05.A0a(20.0f);
            c2ggA05.A17(2132031736);
            AbstractC165617oR.A1L(c2ggA05, C22404Al4.A0B(this, 41));
            c1gbA0E = AbstractC22352AkD.A0E(c2ggA05);
        } else {
            c1gbA0E = null;
        }
        c2h4A0V2.A00(c1gbA0E);
        c2h4A0V.A00(C2H5.A0f(c41681s6, c2h4A0V2, c29xA002));
        C2HE c2heA0o4 = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o4.A2q(this.A03.A03);
        c2heA0o4.A2p(this.A02);
        c2heA0o4.A2b();
        c2heA0o4.A2U();
        AbstractC93744aC.A1H(c2h4A0V, c2heA0o4);
        c6g4A05.A2d(C2H5.A06(c41681s6A0N, c2h4A0V, c29xA00));
        C1GB c1gbA2N = c6g4A05.A2N();
        C29X c29xA004 = C61682qx.A00(null, num, 0, jA0G);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6A0N);
        if (this.A01 != null) {
            C170557xn c170557xn = new C170557xn(c2h4A0V4.A00, new C170547xm());
            c170557xn.A2P(c1gbA2N);
            c170557xn.A01.A02 = AbstractC165607oQ.A0b(C22404Al4.A0B(this, 42));
            c1gbA2N = c170557xn.A2N();
        }
        c2h4A0V4.A00(c1gbA2N);
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
        long jA07 = AbstractC22358AkJ.A07();
        C29X c29xA0V = AbstractC22362AkN.A0V(c29xA01, AbstractC165607oQ.A0s(C0RG.A0C, 1, jA07), 1, AbstractC165617oR.A04());
        C41681s6 c41681s63 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        BQR bqr2 = this.A03;
        C18O.A1L(fbUserSession, 1, bqr2);
        C24263Bcy c24263Bcy = new C24263Bcy();
        c24263Bcy.A00 = fbUserSession;
        c24263Bcy.A01 = migColorScheme;
        c24263Bcy.A02 = bqr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c24263Bcy, c41681s63, c2h4A0V5, c2h4A0V4, c29xA0V);
        return C2H5.A0F(c41681s6A0N, c2h4A0V4, c29xA004);
    }
}
