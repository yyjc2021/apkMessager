package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.EwR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31961EwR extends C1H4 {
    public static final CallerContext A04 = CallerContext.A0B("MontageViewerWarningScreenComponentSpec");
    public FbUserSession A00;
    public InterfaceC36408HRi A01;
    public C33833FwZ A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        HT4 ht4A0J;
        String strA0t;
        MontageMetadata montageMetadata;
        HT4 ht4A0J2;
        String strA0t2;
        MontageMetadata montageMetadata2;
        String str;
        MontageMetadata montageMetadata3;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA0M = AbstractC165607oQ.A0M();
        C273418w c273418wA00 = C273518x.A00(101164);
        InterfaceC36408HRi interfaceC36408HRi = this.A01;
        if (interfaceC36408HRi == null) {
            return null;
        }
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(C61692qy.A01(null, num, c28u, 1), new C61672qw(num, 100.0f, 0), 100.0f, 0);
        MontageCard montageCard = ((EIG) interfaceC36408HRi).A01;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0T(c29xA0S, num, HXL.A00((montageCard == null || (montageMetadata3 = montageCard.A0A) == null) ? null : montageMetadata3.A03)), C0RG.A0N, AbstractC480029j.A08(c479229a, 2132017757), 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        G1W g1w = (G1W) C273418w.A0D(c273418wA00);
        EIM eimAyG = interfaceC36408HRi.AyG();
        C53C c53c = null;
        if (eimAyG != null && (str = eimAyG.A04) != null) {
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    C2F8 c2f8A01 = C2F8.A01(uriA04);
                    c2f8A01.A0C = g1w.A00;
                    C112745Qc c112745Qc = new C112745Qc();
                    c112745Qc.A08 = true;
                    c112745Qc.A0A = true;
                    c2f8A01.A04 = new C82713sZ(c112745Qc);
                    c2f8A01.A0J = true;
                    C2CD c2cdA04 = c2f8A01.A04();
                    C53E c53eA06 = C53C.A06(c2h4A00.A00);
                    c53eA06.A0q(100.0f);
                    c53eA06.A0b(100.0f);
                    c53eA06.A2S(C53Y.A01(c2cdA04));
                    c53eA06.A2T(A04);
                    c53eA06.A0D();
                    c53c = c53eA06.A00;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        c2h4A00.A00(c53c);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C31442Emh c31442Emh = (montageCard == null || (montageMetadata2 = montageCard.A0A) == null) ? null : montageMetadata2.A06;
        C2H9 c2h9A2N = null;
        if (c31442Emh != null && (ht4A0J2 = C18N.A0J(c31442Emh, C58462jc.class, -1881759102, -750386191)) != null && (strA0t2 = ht4A0J2.A0t(-1038316416)) != null) {
            C2HE c2heA0i = AbstractC22359AkK.A0i(c2h4A00.A00, strA0t2, false);
            c2heA0i.A0R();
            c2heA0i.A1w(AnonymousClass277.TOP, 50.0f);
            c2heA0i.A23(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190057);
            c2heA0i.A23(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f190057);
            c2heA0i.A1o(c28u);
            c2heA0i.A2Q();
            c2heA0i.A2c();
            c2heA0i.A2U();
            c2heA0i.A01.A00 = ((AbstractC88894Cm) c2heA0i).A02.A02(3.0f);
            c2heA0i.A2p(migColorScheme);
            c2h9A2N = c2heA0i.A2N();
        }
        c2h4A00.A00(c2h9A2N);
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(c273418wA0M);
        C31442Emh c31442Emh2 = (montageCard == null || (montageMetadata = montageCard.A0A) == null) ? null : montageMetadata.A06;
        C26T c26tA0O = null;
        if (c31442Emh2 != null && (ht4A0J = C18N.A0J(c31442Emh2, C58462jc.class, -1881759102, -750386191)) != null && (strA0t = ht4A0J.A0t(146300310)) != null) {
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
            C29X c29xA0T = AbstractC165637oT.A0T(C61692qy.A01(C61682qx.A00(C61682qx.A00(C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A0j, 1, AbstractC480029j.A05(c2h4A00, 2132344901)), C0RG.A0u, 1, AbstractC480029j.A05(c2h4A00, C01882._name_removed__res_0x7f19005b)), C0RG.A15, 1, AbstractC480029j.A05(c2h4A00, C01882._name_removed__res_0x7f19005b)), num, c28u, 1), C0RG.A1G, new C22549AnT(32, fbUserSession, c2h4A00, this));
            C41681s6 c41681s62 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            C41681s6 c41681s63 = c2h4A002.A00;
            C2GG c2ggA05 = C2GF.A05(c41681s63);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A30, c45761zkA0D);
            c2ggA05.A2P(-1);
            c2ggA05.A0D();
            c2h4A002.A00(c2ggA05.A00);
            C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s63, strA0t, false);
            c2heA0i2.A1o(c28u);
            c2heA0i2.A2Q();
            c2heA0i2.A2d();
            c2heA0i2.A2U();
            AbstractC22358AkJ.A1H(c2h4A002, migColorScheme, c2heA0i2);
            c26tA0O = C2H5.A0O(c41681s62, c2h4A002, c29xA0T, enumC49622Gn);
        }
        return AbstractC165607oQ.A0Z(c26tA0O, c41681s6, c2h4A00, c29xA01);
    }
}
