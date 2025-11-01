package p000X;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnD */
/* loaded from: classes6.dex */
public final class C29104DnD extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1486$t;
    public final float A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29104DnD(Object obj, float f, int i) {
        super(0);
        this.f1486$t = i;
        this.A00 = f;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        float f;
        int iBCJ;
        switch (this.f1486$t) {
            case 0:
                return new C64X(this.A00, ((C25222BsZ) this.A01).A06.B7V());
            case 1:
                C29Y c29y = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA0R = AbstractC22362AkN.A0R(C61692qy.A01(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0), num, C28u.CENTER, 1), AbstractC165617oR.A0S(num, AbstractC22352AkD.A06(-16777216)));
                C479229a c479229a = (C479229a) this.A01;
                float f2 = this.A00;
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                D50 d50A01 = D50.A04.A01(0);
                EnumC25909CJh enumC25909CJh = EnumC25909CJh.A05;
                I1H i1h = HTO.A00;
                Resources resourcesA0E = AbstractC22358AkJ.A0E(c2h4A0V.A00);
                c2h4A0V.A00(new C38590IRg(i1h.A0T(AbstractC22352AkD.A05(AbstractC81593qX.A05(resourcesA0E, f2))).A0U(AbstractC22352AkD.A05(AbstractC81593qX.A05(resourcesA0E, f2))), d50A01, enumC25909CJh, 0));
                return C2H5.A08(c41681s6, c2h4A0V, c29xA0R);
            case 2:
                C24420BfV c24420BfV = (C24420BfV) this.A01;
                f = this.A00;
                iBCJ = c24420BfV.A01.BCJ();
                break;
            case 3:
                C24420BfV c24420BfV2 = (C24420BfV) this.A01;
                f = this.A00;
                iBCJ = c24420BfV2.A01.AeB();
                break;
            case 4:
            case 5:
            default:
                return Float.valueOf(((InterfaceC60178UCi) this.A01).DFA(this.A00));
            case 6:
                return Float.valueOf(this.A00 - AbstractC165637oT.A05((C479229a) this.A01, 8.0d));
            case 7:
                InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(((IPB) this.A01).A01.A01, null);
                long jA04 = AbstractC22352AkD.A04(this.A00);
                C29Y c29y2 = C29X.A02;
                return new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, null, AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0), interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, null, null, null, null, null, null, null, MapboxConstants.ANIMATION_DURATION_SHORT, jA04, true, false);
            case 8:
                C479229a c479229a2 = (C479229a) this.A01;
                C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c479229a2.A06, 0);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
                c1287564uA0K.A07(anonymousClass277, 1.5f);
                c1287564uA0K.A08(anonymousClass277, AbstractC42038JuL.A03(c479229a2, EnumC40033Iyx.A2E, null));
                c1287564uA0K.A02(this.A00);
                return c1287564uA0K.A01();
            case 9:
                return AbstractC22352AkD.A0f(AbstractC165617oR.A07((int) (this.A00 / Math.min(((IRM) this.A01).A01, r0.A0B.size()))));
        }
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = f;
            i++;
        } while (i < 8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(fArr);
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(iBCJ);
        return gradientDrawable;
    }
}
