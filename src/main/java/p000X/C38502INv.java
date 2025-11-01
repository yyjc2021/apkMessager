package p000X;

import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.INv */
/* loaded from: classes8.dex */
public final class C38502INv extends C1H4 {
    public C29X A00;
    public J5Q A01;
    public String A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;
    public Function2 A06;
    public Function2 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0q;
        C24750yX.A0G(c479229a, 0);
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "overlay-appear-transition-key");
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932RwA00.A03(anonymousClass488);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02(0.0f);
        AbstractC22358AkJ.A14(new LinearInterpolator(), c479229a, c51932RwA00, 200);
        C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "scrim-disappear-transition-key");
        c51932RwA002.A03(anonymousClass488);
        c51932RwA002.A01(0.0f);
        c51932RwA002.A02(0.0f);
        AbstractC22358AkJ.A14(new LinearInterpolator(), c479229a, c51932RwA002, 200);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43588Kht.A00);
        J5Q j5q = this.A01;
        String str = j5q.A02;
        InterfaceC162197iL interfaceC162197iLA02 = str != null ? C5LL.A02(str, null) : null;
        long jA04 = AbstractC42038JuL.A04(c479229a, EnumC40024Iyo.A0B);
        if (this.A08) {
            C29Y c29y = C29X.A02;
            C29X c29xA0Q = AbstractC165637oT.A0Q(AbstractC165627oS.A0Y(C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A01, 1, AbstractC165617oR.A04()), C0RG.A0u, new C70173Jq(AbstractC36437HSs.A05(AbstractC165627oS.A1Y(c2jgA00) ? 1 : 0))), C0RG.A15, AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A2z, null), 2);
            C41681s6 c41681s6 = c479229a.A06;
            C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165627oS.A0X(c41681s6, c29xA0Q, EnumC51922Rv.LOCAL, "scrim-disappear-transition-key"), C0RG.A0N, 2, true);
            int iA02 = this.A0B ? AbstractC165617oR.A02(c479229a, jA04) : 0;
            anonymousClass271A0q = C2H5.A0q(c41681s6, C61692qy.A01(c29xA0R, C0RG.A05, new C37262Hm3(iA02, iA02, iA02, iA02), 2));
        } else {
            C1GB c1gb = j5q.A01;
            if (c1gb != null) {
                C29Y c29y2 = C29X.A02;
                C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A01, 1, AbstractC165617oR.A04());
                C41681s6 c41681s62 = c479229a.A06;
                anonymousClass271A0q = C2H5.A0Y(c41681s62, AbstractC22360AkL.A0O(c1gb, c41681s62), AbstractC165627oS.A0X(c41681s62, c29xA00, EnumC51922Rv.LOCAL, "overlay-appear-transition-key"));
            } else {
                anonymousClass271A0q = null;
            }
        }
        C43987Koe c43987KoeA00 = C43987Koe.A00(c2jgA00, this, 6);
        K7Z k7z = new K7Z();
        k7z.A00 = c43987KoeA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41744Jmp c41744Jmp = (C41744Jmp) C2J4.A00(c479229a, C43750KkY.A00(this, 37), new Object[]{j5q});
        long jA06 = AbstractC165617oR.A06();
        String str2 = this.A02;
        C2JI.A00(c479229a, new C29120DnT(AbstractC22359AkK.A00(c479229a, new C29105DnE(c479229a, jA06, 13), new Object[]{str2}), 1, jA06, this, c2jgA00, c479229a, c41744Jmp), new Object[]{str2, c2jgA00.A00()});
        C57162hE c57162hE = c41744Jmp.A00;
        Integer num = this.A0A ? 400 : null;
        int i = this.A09 ? MapboxConstants.ANIMATION_DURATION_SHORT : 0;
        boolean z = this.A0B;
        C29Y c29y3 = C29X.A02;
        IR8 ir8 = new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, anonymousClass271A0q, C61692qy.A01(null, C0RG.A0D, c41744Jmp.A01, 2).A00(this.A00), interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, null, k7z, num, C43750KkY.A00(this, 35), C43753Kkb.A00(this, c41744Jmp, 1), C43750KkY.A00(this, 36), C43992Kon.A01(this, 30), i, jA04, z, false);
        AbstractC138016dJ.A00(ir8, c57162hE);
        return ir8;
    }
}
