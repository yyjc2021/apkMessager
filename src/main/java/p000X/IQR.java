package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQR extends C1H4 {
    public final int A00;
    public final Drawable A01;
    public final DAK A02;
    public final C27806D5g A03;
    public final C39457IpL A04;
    public final String A05;
    public final Function1 A06;
    public final Function1 A07;
    public final boolean A08;
    public final C29X A09;
    public final C29X A0A;
    public final boolean A0B;

    public IQR(Drawable drawable, C29X c29x, C29X c29x2, DAK dak, C27806D5g c27806D5g, C39457IpL c39457IpL, String str, Function1 function1, Function1 function12, int i, boolean z, boolean z2) {
        AbstractC93764aE.A0k(1, c39457IpL, drawable, c29x);
        AbstractC93744aC.A1L(function1, 7, c27806D5g);
        this.A04 = c39457IpL;
        this.A08 = z;
        this.A01 = drawable;
        this.A09 = c29x;
        this.A05 = str;
        this.A0A = c29x2;
        this.A06 = function1;
        this.A0B = z2;
        this.A00 = i;
        this.A03 = c27806D5g;
        this.A02 = dak;
        this.A07 = function12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        KQA kqa;
        C29X c29x;
        C2H4 c2h4A0V;
        IR8 ir8;
        String str;
        C24750yX.A0G(c479229a, 0);
        C39457IpL c39457IpL = this.A04;
        String str2 = c39457IpL.A07;
        C29X c29xA0Y = null;
        InterfaceC162197iL interfaceC162197iLA02 = str2 != null ? C5LL.A02(str2, null) : null;
        DAK dak = this.A02;
        if (dak != null && (str = c39457IpL.A0A) != null && str.length() != 0) {
            z = true;
            Integer num = c39457IpL.A02;
            if (num != null) {
                int iIntValue = num.intValue();
                int i = this.A00;
                kqa = new KQA();
                kqa.A01 = i;
                kqa.A00 = iIntValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            C2JG c2jgA00 = C2JB.A00(c479229a, C43538Kh5.A00);
            C2JG c2jgA002 = C2JB.A00(c479229a, C43539Kh6.A00);
            Object objA00 = C2J4.A00(c479229a, new C22413AlD(6, this, kqa, c2jgA00, c2jgA002, C2JB.A00(c479229a, C43537Kh4.A00), z), new Object[]{((JSK) c39457IpL).A00, Integer.valueOf(this.A00), c39457IpL.A02});
            C2JI.A00(c479229a, new C36642Har(7, kqa, objA00, this, z), new Object[]{Boolean.valueOf(z), dak, kqa, objA00});
            c29x = this.A0A;
            if (c29x != null) {
                C50192Ix c50192Ix = new C50192Ix(C0RG.A00, new C36486HVd(6, kqa, objA00, this));
                if (c29x == C29X.A02) {
                    c29x = null;
                }
                c29xA0Y = AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(c29x, c50192Ix), C0RG.A01, new C22419AlJ(49, this, kqa, objA00, c2jgA00, c2jgA002));
            }
            C41681s6 c41681s6 = c479229a.A06;
            c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            if (z || AbstractC165627oS.A1Y(c2jgA002) || !AbstractC165627oS.A1Y(c2jgA00)) {
                long jA04 = AbstractC42038JuL.A04(c2h4A0V, EnumC40024Iyo.A0B);
                ir8 = new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, AbstractC41946JsF.A01(this.A01, c479229a, c39457IpL, this.A08), this.A09, interfaceC162197iLA02 == null ? KP0.A00 : C42877KOz.A00, null, null, null, C43757Kkf.A01(this, 13), null, null, C43868Kme.A00, this.A0B ? MapboxConstants.ANIMATION_DURATION_SHORT : 0, jA04, true, false);
            } else {
                long jA042 = AbstractC42038JuL.A04(c2h4A0V, EnumC40024Iyo.A0B);
                C29X c29x2 = this.A09;
                C43757Kkf c43757KkfA01 = C43757Kkf.A01(this, 12);
                C22552AnX c22552AnX = new C22552AnX(21, c2h4A0V, c479229a, c2jgA002, this, objA00, c2jgA00);
                C24750yX.A0G(c29x2, 2);
                IMS ims = new IMS();
                ims.A00 = jA042;
                ims.A01 = c29x2;
                ims.A03 = c43757KkfA01;
                ims.A02 = c22552AnX;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ir8 = ims;
            }
            return AbstractC22354AkF.A0b(ir8, c41681s6, c2h4A0V, c29xA0Y);
        }
        z = false;
        kqa = null;
        C2JG c2jgA003 = C2JB.A00(c479229a, C43538Kh5.A00);
        C2JG c2jgA0022 = C2JB.A00(c479229a, C43539Kh6.A00);
        Object objA002 = C2J4.A00(c479229a, new C22413AlD(6, this, kqa, c2jgA003, c2jgA0022, C2JB.A00(c479229a, C43537Kh4.A00), z), new Object[]{((JSK) c39457IpL).A00, Integer.valueOf(this.A00), c39457IpL.A02});
        C2JI.A00(c479229a, new C36642Har(7, kqa, objA002, this, z), new Object[]{Boolean.valueOf(z), dak, kqa, objA002});
        c29x = this.A0A;
        if (c29x != null) {
        }
        C41681s6 c41681s62 = c479229a.A06;
        c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (z) {
            long jA043 = AbstractC42038JuL.A04(c2h4A0V, EnumC40024Iyo.A0B);
            if (this.A0B) {
            }
            ir8 = new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, AbstractC41946JsF.A01(this.A01, c479229a, c39457IpL, this.A08), this.A09, interfaceC162197iLA02 == null ? KP0.A00 : C42877KOz.A00, null, null, null, C43757Kkf.A01(this, 13), null, null, C43868Kme.A00, this.A0B ? MapboxConstants.ANIMATION_DURATION_SHORT : 0, jA043, true, false);
        }
        return AbstractC22354AkF.A0b(ir8, c41681s62, c2h4A0V, c29xA0Y);
    }
}
