package p000X;

import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class IPB extends C1H4 {
    public final int A00;
    public final C40342JAl A01;
    public final Function2 A02;
    public final Function2 A03;

    public IPB(C40342JAl c40342JAl, Function2 function2, Function2 function22, int i) {
        AbstractC93764aE.A0k(1, c40342JAl, function2, function22);
        this.A01 = c40342JAl;
        this.A00 = i;
        this.A02 = function2;
        this.A03 = function22;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB ir8;
        float fA00 = AbstractC22358AkJ.A00(c479229a, C43746KkU.A00(c479229a, 35), AbstractC22352AkD.A1b(c479229a));
        float fA002 = AbstractC22358AkJ.A00(c479229a, C43746KkU.A00(c479229a, 36), new Object[0]);
        Object objA00 = C2J4.A00(c479229a, new C29104DnD(c479229a, fA002, 8), new Object[0]);
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0Y, 1.0f, 1)), 76.0d, 0);
        C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC22360AkL.A0W(null, C43986Kod.A00(this, 2), 2), C43986Kod.A00(this, 3));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C40342JAl c40342JAl = this.A01;
        if (c40342JAl.A07) {
            ir8 = new IPD(AbstractC22362AkN.A0P(C61692qy.A01(c29xA0J, C0RG.A01, objA00, 1), 2.0d, 0), null, new C29104DnD(this, fA00, 7), AbstractC22352AkD.A04(fA002));
        } else {
            InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(c40342JAl.A01, null);
            long jA04 = AbstractC22352AkD.A04(fA002);
            ir8 = new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, null, c29xA0J, interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, null, null, null, null, null, null, null, MapboxConstants.ANIMATION_DURATION_SHORT, jA04, true, false);
        }
        c2h4A0V.A00(ir8);
        String str = c40342JAl.A00;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0f;
        return AbstractC165607oQ.A0a(new IQY(null, AbstractC22362AkN.A0K(null, 8.0d, 0), EnumC65342xb.CENTER, null, EnumC40033Iyx.A2w, enumC40028Iys, C39687ItF.A00, str, null, null, null, 1, 0, false), c41681s6, c2h4A0V, c29xA0V);
    }
}
