package p000X;

import android.graphics.BlurMaskFilter;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43757Kkf extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2573$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43757Kkf(Object obj, int i) {
        super(0);
        this.f2573$t = i;
        this.A00 = obj;
    }

    public static Object A00(C479229a c479229a, Object obj, Object[] objArr, int i) {
        return C2J4.A00(c479229a, new C43757Kkf(obj, i), objArr);
    }

    public static C43757Kkf A01(Object obj, int i) {
        return new C43757Kkf(obj, i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalStateException, NumberFormatException {
        GradientDrawable gradientDrawableA0Q;
        float[] fArr;
        int iA03;
        float f;
        InterfaceC60216UDy interfaceC60216UDy;
        Number number;
        InterfaceC60216UDy interfaceC60216UDy2;
        InterfaceC60214UDw interfaceC60214UDwA01;
        JZP jzp;
        JZP jzp2;
        Function1 function1;
        Object obj;
        Function0 function0;
        C2JG c2jg;
        boolean z;
        C27806D5g c27806D5g;
        String str;
        String str2;
        String strValueOf;
        Integer num;
        String str3;
        switch (this.f2573$t) {
            case 0:
                InterfaceC60216UDy interfaceC60216UDy3 = ((C38490INj) this.A00).A08;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj2 : interfaceC60216UDy3) {
                    if (obj2 instanceof C39450IpE) {
                        arrayListA0t.add(obj2);
                    }
                }
                return AbstractC12100Xa.A0V(arrayListA0t);
            case 1:
                C39450IpE c39450IpE = (C39450IpE) this.A00;
                return Boolean.valueOf((c39450IpE == null || (jzp2 = c39450IpE.A00) == null) ? false : jzp2.A03);
            case 2:
                C39450IpE c39450IpE2 = (C39450IpE) this.A00;
                return (c39450IpE2 == null || (jzp = c39450IpE2.A00) == null) ? EnumC39956Ixd.A04 : jzp.A00;
            case 3:
                C39450IpE c39450IpE3 = (C39450IpE) this.A00;
                return (c39450IpE3 == null || (interfaceC60216UDy2 = c39450IpE3.A01) == null || (interfaceC60214UDwA01 = TSj.A01(interfaceC60216UDy2)) == null) ? U5H.A01 : interfaceC60214UDwA01;
            case 4:
                return Integer.valueOf(((C38490INj) this.A00).A00);
            case 5:
                iA03 = AbstractC42038JuL.A03((C479229a) this.A00, EnumC40033Iyx.A41, null);
                f = 100.0f;
                ShapeDrawable shapeDrawable = new ShapeDrawable();
                shapeDrawable.setShape(new OvalShape());
                shapeDrawable.getPaint().setMaskFilter(new BlurMaskFilter(f, BlurMaskFilter.Blur.INNER));
                shapeDrawable.getPaint().setColor(iA03);
                return shapeDrawable;
            case 6:
                C39456IpK c39456IpK = (C39456IpK) this.A00;
                if (c39456IpK == null || (interfaceC60216UDy = c39456IpK.A0B) == null || (number = (Number) AbstractC12100Xa.A0V(interfaceC60216UDy)) == null) {
                    return null;
                }
                return JGY.A00(number.intValue());
            case 7:
                IO8 io8 = (IO8) this.A00;
                Iterator<E> it = io8.A0H.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                    } else if (!C24750yX.areEqual(((JSK) it.next()).A00, io8.A09)) {
                        i++;
                    }
                }
                return Integer.valueOf(i);
            case 8:
            case 17:
            case 21:
            case 28:
            default:
                c2jg = (C2JG) this.A00;
                z = true;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 9:
                return Integer.valueOf(((IO8) this.A00).A04);
            case 10:
                return AbstractC41946JsF.A02(((IO8) this.A00).A0H);
            case 11:
            case 31:
                return AbstractC41946JsF.A00((C479229a) this.A00);
            case 12:
            case 13:
                IQR iqr = (IQR) this.A00;
                Function1 function12 = iqr.A06;
                C39457IpL c39457IpL = iqr.A04;
                function12.invoke(c39457IpL);
                c27806D5g = iqr.A03;
                str = ((JSK) c39457IpL).A00;
                String str4 = c39457IpL.A06;
                if (str4 != null) {
                    Long.parseLong(str4);
                }
                str2 = c39457IpL.A04;
                strValueOf = String.valueOf(c39457IpL.A01);
                num = c39457IpL.A02;
                str3 = iqr.A05;
                c27806D5g.A02(num, str, str2, strValueOf, str3);
                return C0Es.A00;
            case 14:
                IPU ipu = (IPU) this.A00;
                Function1 function13 = ipu.A02;
                C39457IpL c39457IpL2 = ipu.A01;
                function13.invoke(c39457IpL2);
                c27806D5g = ipu.A00;
                str = ((JSK) c39457IpL2).A00;
                String str5 = c39457IpL2.A06;
                if (str5 != null) {
                    Long.parseLong(str5);
                }
                str2 = c39457IpL2.A04;
                strValueOf = String.valueOf(c39457IpL2.A01);
                num = c39457IpL2.A02;
                str3 = null;
                c27806D5g.A02(num, str, str2, strValueOf, str3);
                return C0Es.A00;
            case 15:
                IPU ipu2 = (IPU) this.A00;
                function1 = ipu2.A03;
                obj = ipu2.A01;
                function1.invoke(obj);
                return C0Es.A00;
            case 16:
                C24569Bhu c24569Bhu = (C24569Bhu) this.A00;
                function1 = c24569Bhu.A04;
                obj = c24569Bhu.A03;
                function1.invoke(obj);
                return C0Es.A00;
            case 18:
                C38522IOp c38522IOp = (C38522IOp) this.A00;
                function1 = c38522IOp.A01;
                obj = c38522IOp.A00;
                function1.invoke(obj);
                return C0Es.A00;
            case 19:
            case 26:
                ((C40907JXk) this.A00).A01((short) 4);
                return C0Es.A00;
            case 20:
            case 24:
            case 25:
                C37448Hqp c37448Hqp = ((IO4) this.A00).A07;
                AbstractC42681u7.A02(null, null, new C22438Alc(c37448Hqp, null, 21, true), ViewModelKt.getViewModelScope(c37448Hqp), 3);
                return C0Es.A00;
            case 22:
                c2jg = (C2JG) this.A00;
                z = false;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 23:
                ((IO4) this.A00).A08.A00("");
                return C0Es.A00;
            case 27:
                function0 = ((C38415IKm) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 29:
                return Integer.valueOf(((IO5) this.A00).A03);
            case 30:
                return AbstractC41946JsF.A02(((IO5) this.A00).A0D);
            case 32:
                ((C2JG) this.A00).A05(C43873Kmj.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                String str6 = ((C38416IKn) this.A00).A00.A04;
                if (str6 == null) {
                    str6 = "";
                }
                return C5LL.A02(str6, null);
            case 34:
                return AbstractC42038JuL.A07((C479229a) this.A00, EnumC40033Iyx.A3J);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C38543IPk c38543IPk = (C38543IPk) this.A00;
                Function1 function14 = c38543IPk.A05;
                C39458IpM c39458IpM = c38543IPk.A03;
                function14.invoke(c39458IpM);
                String.valueOf(c39458IpM.A01);
                return C0Es.A00;
            case 36:
                iA03 = AbstractC42038JuL.A03((C479229a) this.A00, EnumC40033Iyx.A3M, null);
                f = 40.0f;
                ShapeDrawable shapeDrawable2 = new ShapeDrawable();
                shapeDrawable2.setShape(new OvalShape());
                shapeDrawable2.getPaint().setMaskFilter(new BlurMaskFilter(f, BlurMaskFilter.Blur.INNER));
                shapeDrawable2.getPaint().setColor(iA03);
                return shapeDrawable2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function0 = ((C38501INu) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = ((C38501INu) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return JGY.A00(AbstractC42038JuL.A03((C479229a) this.A00, EnumC40033Iyx.A3M, null));
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC42038JuL.A0A((C479229a) this.A00, EnumC40032Iyw.A1u, EnumC40033Iyx.A2u);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                D8V d8v = (D8V) this.A00;
                ConcurrentLinkedQueue concurrentLinkedQueue = d8v.A06;
                if (!concurrentLinkedQueue.isEmpty()) {
                    concurrentLinkedQueue.remove();
                }
                D8V.A00(d8v);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Cxg cxg = ((C23057AwF) this.A00).A00;
                if (cxg != null) {
                    cxg.A00();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C27530Cwm) this.A00).A00();
                return C0Es.A00;
            case 44:
                C41768JnD c41768JnD = (C41768JnD) this.A00;
                return AbstractC36435HSq.A1K(!AnonymousClass001.A1P(c41768JnD.A03.getStreamVolume(3), c41768JnD.A03.getStreamMinVolume(3)));
            case 45:
                C41897JrI c41897JrI = (C41897JrI) this.A00;
                c41897JrI.A08 = true;
                C41897JrI.A00(c41897JrI).start();
                function1 = c41897JrI.A05;
                obj = c41897JrI.A01;
                function1.invoke(obj);
                return C0Es.A00;
            case 46:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                AnonymousClass473 anonymousClass473 = ((C42769KKq) abstractC37438Hqe.A07()).A00.A00;
                List list = ((C42769KKq) abstractC37438Hqe.A07()).A00.A01.A03;
                boolean z2 = false;
                boolean z3 = true;
                IOZ ioz = new IOZ(new C42023Ju0(null, 0 == true ? 1 : 0, EnumC39955Ixc.A02, new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A2O, null, null, null, EnumC40028Iys.A02, "Cancel", C0RG.A00, C43983Koa.A00(abstractC37438Hqe, 46), 2132026375), C39672It0.A00, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, C18N.A0t(abstractC37438Hqe.requireContext(), 2132026582), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 16641710, z3, z3, z2, z2, z2), new KP2(abstractC37438Hqe, 0));
                C38436ILh c38436ILh = new C38436ILh();
                c38436ILh.A00 = anonymousClass473;
                c38436ILh.A01 = ioz;
                c38436ILh.A02 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38436ILh;
            case 47:
                IQO iqo = (IQO) this.A00;
                float[] fArr2 = IQO.A0M;
                function1 = iqo.A09;
                obj = iqo.A07;
                function1.invoke(obj);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                IQO iqo2 = (IQO) this.A00;
                float[] fArr3 = IQO.A0M;
                gradientDrawableA0Q = AbstractC36438HSt.A0Q();
                gradientDrawableA0Q.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                gradientDrawableA0Q.setColors(IQO.A0N);
                int i2 = iqo2.A03;
                boolean zA1O = AnonymousClass001.A1O(i2);
                int i3 = iqo2.A02;
                boolean z4 = i2 == i3 + (-1);
                fArr = null;
                if (i3 == 1) {
                    fArr = IQO.A0K;
                } else if (zA1O) {
                    fArr = IQO.A0E;
                } else if (z4) {
                    fArr = IQO.A0H;
                }
                gradientDrawableA0Q.setCornerRadii(fArr);
                return gradientDrawableA0Q;
            case 49:
                IQO iqo3 = (IQO) this.A00;
                float[] fArr4 = IQO.A0M;
                gradientDrawableA0Q = AbstractC36438HSt.A0Q();
                gradientDrawableA0Q.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                gradientDrawableA0Q.setColors(IQO.A0N);
                int i4 = iqo3.A03;
                boolean zA1O2 = AnonymousClass001.A1O(i4);
                int i5 = iqo3.A02;
                boolean z5 = i4 == i5 + (-1);
                fArr = null;
                if (i5 == 1) {
                    fArr = IQO.A0M;
                } else if (zA1O2) {
                    fArr = IQO.A0G;
                } else if (z5) {
                    fArr = IQO.A0J;
                }
                gradientDrawableA0Q.setCornerRadii(fArr);
                return gradientDrawableA0Q;
        }
    }
}
