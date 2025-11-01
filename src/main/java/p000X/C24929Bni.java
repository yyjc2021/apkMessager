package p000X;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.StickerTag;

/* renamed from: X.Bni, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24929Bni extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("StickerSearchTagComponent");
    public FbUserSession A00;
    public C29X A01;
    public StickerTag A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        int iA03 = c41681s6.A0E.A03(C01872._name_removed__res_0x7f1800ed);
        StickerTag stickerTag = this.A02;
        String str = stickerTag.A01;
        if (str.length() == 0) {
            ((C0NH) C272118f.A01(65727)).DBI("StickerSearchTagComponentSpec", AbstractC10760Rg.A0Z("colorCode is empty for ", stickerTag.A03));
        } else {
            iA03 = Color.parseColor(AbstractC10760Rg.A0N(str, '#'));
        }
        C64X c64x = new C64X(iA03);
        c64x.D3p(AbstractC480329m.A00(c479229a).getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001f));
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = AbstractC22362AkN.A0e(AbstractC22362AkN.A0a(null, AbstractC165617oR.A0S(num, c64x), num, 0), new C479229a(c41681s6), C01882._name_removed__res_0x7f190091, 0).A00(this.A01);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(stickerTag.A04);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s62).getDimensionPixelSize(C01882._name_removed__res_0x7f19000b);
        C53E c53eA06 = C53C.A06(c41681s62);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A1z(AnonymousClass277.START, C01882._name_removed__res_0x7f190058);
        c53eA06.A1P(2132344832);
        c53eA06.A2T(A03);
        C2F8 c2f8A01 = C2F8.A01(uriA04);
        c2f8A01.A06 = new C78303kQ(dimensionPixelSize, dimensionPixelSize, 2048.0f, 0.6666667f);
        c53eA06.A2S(C53Y.A01(c2f8A01.A04()));
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2q(AbstractC29281Ij.A04(D28.A00(AbstractC480329m.A00(c2h4A0V), stickerTag.A02)));
        c2heA05.A2T();
        c2heA05.A2Z();
        c2heA05.A2p(LightColorScheme.A00());
        c2heA05.A1L(C01882._name_removed__res_0x7f190058);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        return AbstractC22352AkD.A0V(C2H5.A0W(c41681s6, c2h4A0V, c29xA00), null, c03rArrA1R);
    }
}
