package p000X;

import android.graphics.Color;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.StickerTag;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bdg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24307Bdg extends C1H4 {
    public StickerTag A00;
    public InterfaceC22548AnS A01;
    public Function2 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC51922Rv enumC51922Rv = EnumC51922Rv.LOCAL;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "sticker_tag_transition_key");
        c51932RwA00.A03(C2IU.A07);
        AbstractC165607oQ.A1R(c51932RwA00, MapboxConstants.ANIMATION_DURATION_SHORT);
        C2S1.A00(c479229a, c51932RwA00);
        StickerTag stickerTag = this.A00;
        String str = stickerTag.A01;
        C64X c64x = new C64X(str.length() > 0 ? Color.parseColor(AbstractC10760Rg.A0N(str, '#')) : c479229a.A06.A0E.A03(C01872._name_removed__res_0x7f1800ed));
        c64x.D3p(C8t6.A01(C0RG.A0N));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0H = AbstractC22362AkN.A0H(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num, c64x, 2), num, 0), C8t6.A00(num), 0);
        C41681s6 c41681s6 = c479229a.A06;
        C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC22362AkN.A0e(AbstractC165627oS.A0X(c41681s6, c29xA0H, enumC51922Rv, "sticker_tag_transition_key"), c479229a, C01882._name_removed__res_0x7f190091, 0), new C22393Akt(12, c479229a, this), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2IM c2imA05 = C2IK.A05(c41681s62, 0);
        c2imA05.A34(AbstractC29281Ij.A04(D28.A00(c41681s62.A0C, stickerTag.A02)));
        c2imA05.A2o(this.A01.CsH(C0RG.A0l));
        c2imA05.A2t(C01882._name_removed__res_0x7f19000e);
        c2imA05.A1L(C01882._name_removed__res_0x7f190058);
        return AbstractC165607oQ.A0c(c2imA05.A2N(), c41681s6, c2h4A0V, c29xA0W);
    }
}
