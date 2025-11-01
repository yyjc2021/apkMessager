package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeM */
/* loaded from: classes8.dex */
public final class C43374KeM extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2545$t;
    public final float A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43374KeM(Object obj, Object obj2, float f, int i) {
        super(0);
        this.f2545$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        EnumC41571rt enumC41571rt;
        EnumC41571rt enumC41571rt2;
        EnumC40033Iyx enumC40033Iyx;
        Canvas canvas;
        AbstractC37238Hl8 abstractC37238Hl8;
        float f;
        float[] fArr;
        char c;
        switch (this.f2545$t) {
            case 0:
                C38461IMg c38461IMg = (C38461IMg) this.A02;
                C41681s6 c41681s6 = ((C479229a) this.A01).A06;
                float f2 = this.A00;
                EnumC39730Itz enumC39730Itz = c38461IMg.A00;
                Context contextA00 = C41681s6.A00(c41681s6);
                C62O c62oA0j = AbstractC36438HSt.A0j();
                c62oA0j.setShape(1);
                int iIntValue = c38461IMg.A02.intValue();
                if (iIntValue == 0) {
                    int iOrdinal = enumC39730Itz.ordinal();
                    if (iOrdinal == 0) {
                        enumC41571rt = EnumC41571rt.A13;
                    } else {
                        if (iOrdinal != 1) {
                            throw C18N.A16();
                        }
                        enumC41571rt = EnumC41571rt.A0i;
                    }
                } else if (iIntValue == 1) {
                    int iOrdinal2 = enumC39730Itz.ordinal();
                    if (iOrdinal2 != 0 && iOrdinal2 != 1) {
                        throw C18N.A16();
                    }
                    enumC41571rt = EnumC41571rt.A1W;
                } else {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                    int iOrdinal3 = enumC39730Itz.ordinal();
                    if (iOrdinal3 != 0 && iOrdinal3 != 1) {
                        throw C18N.A16();
                    }
                    enumC41571rt = EnumC41571rt.A1V;
                }
                C41611rx c41611rx = C41601rw.A02;
                AbstractC36436HSr.A0x(contextA00, c62oA0j, enumC41571rt, c41611rx);
                int iIntValue2 = c38461IMg.A02.intValue();
                if (iIntValue2 == 0) {
                    enumC41571rt2 = EnumC41571rt.A29;
                } else if (iIntValue2 == 1) {
                    enumC41571rt2 = EnumC41571rt.A25;
                } else {
                    if (iIntValue2 != 2) {
                        throw C18N.A16();
                    }
                    enumC41571rt2 = EnumC41571rt.A04;
                }
                c62oA0j.setStroke(c41681s6.A0E.A01(f2), c41611rx.A03(contextA00, enumC41571rt2));
                return c62oA0j;
            case 1:
                canvas = (Canvas) this.A01;
                abstractC37238Hl8 = (AbstractC37238Hl8) this.A02;
                int[] iArr = AbstractC37238Hl8.A0d;
                f = 0.0f;
                canvas.rotate(abstractC37238Hl8.A01, 0.0f, 0.0f);
                fArr = abstractC37238Hl8.A0U;
                c = 0;
                break;
            case 2:
                canvas = (Canvas) this.A01;
                abstractC37238Hl8 = (AbstractC37238Hl8) this.A02;
                int[] iArr2 = AbstractC37238Hl8.A0d;
                f = 0.0f;
                canvas.rotate(abstractC37238Hl8.A01 + 90.0f, 0.0f, 0.0f);
                fArr = abstractC37238Hl8.A0U;
                c = 1;
                break;
            case 3:
                canvas = (Canvas) this.A01;
                abstractC37238Hl8 = (AbstractC37238Hl8) this.A02;
                int[] iArr3 = AbstractC37238Hl8.A0d;
                f = 0.0f;
                canvas.rotate(-abstractC37238Hl8.A01, 0.0f, 0.0f);
                fArr = abstractC37238Hl8.A0U;
                c = 2;
                break;
            case 4:
                C479229a c479229a = (C479229a) this.A01;
                C29Y c29y = C29X.A02;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0Y, 1.0f, 1));
                long jA04 = AbstractC22352AkD.A04(this.A00);
                C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA0d, C0RG.A0j, 0, jA04), C0RG.A15, 0, jA04);
                ILC ilc = (ILC) this.A02;
                C29X c29xA002 = c29xA00.A00(ilc.A01);
                C41681s6 c41681s62 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                InterfaceC162197iL interfaceC162197iL = ilc.A00;
                return AbstractC165607oQ.A0Y(new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iL, null, null, interfaceC162197iL != null ? KP0.A00 : C42877KOz.A00, null, null, null, null, null, null, C43956Ko4.A00, MapboxConstants.ANIMATION_DURATION_SHORT, AbstractC165627oS.A0E(), true, false), c41681s62, c2h4A0V, c29xA002);
            case 5:
                C38581IQx c38581IQx = (C38581IQx) this.A02;
                C479229a c479229a2 = (C479229a) this.A01;
                float f3 = this.A00;
                C40949JZe c40949JZe = c38581IQx.A02;
                if (c40949JZe != null && !c40949JZe.A06) {
                    return null;
                }
                GradientDrawable gradientDrawableA0Q = AbstractC36438HSt.A0Q();
                if (c40949JZe == null || (enumC40033Iyx = c40949JZe.A01) == null) {
                    enumC40033Iyx = EnumC40033Iyx.A0D;
                }
                AbstractC42038JuL.A0C(gradientDrawableA0Q, c479229a2, enumC40033Iyx);
                gradientDrawableA0Q.setStroke(AbstractC165637oT.A05(c479229a2, 1.0d), AbstractC42038JuL.A03(c479229a2, EnumC40033Iyx.A2p, null));
                gradientDrawableA0Q.setCornerRadius(AbstractC165637oT.A05(c479229a2, f3));
                return gradientDrawableA0Q;
            default:
                C066307b c066307bA1J = AbstractC16250gj.A1J(((IM8) this.A02).A00);
                C2JG c2jg = (C2JG) this.A01;
                float f4 = this.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA1J);
                Iterator it = c066307bA1J.iterator();
                while (it.hasNext()) {
                    float f5 = 1.0f;
                    if (AbstractC22352AkD.A03(it) == AbstractC165627oS.A08(c2jg)) {
                        f5 = f4;
                    }
                    arrayListA1R.add(new C45441zC(Float.valueOf(f5)));
                }
                return arrayListA1R;
        }
        canvas.scale(fArr[c], this.A00, f, f);
        Paint paint = abstractC37238Hl8.A0J;
        AbstractC36435HSq.A1P(abstractC37238Hl8.A0P.A00, 255.0f, paint);
        canvas.drawCircle(f, f, 50.0f, paint);
        return C0Es.A00;
    }
}
