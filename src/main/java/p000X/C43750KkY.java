package p000X;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImagineEditParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkY */
/* loaded from: classes8.dex */
public final class C43750KkY extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2566$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43750KkY(Object obj, int i) {
        super(0);
        this.f2566$t = i;
        this.A00 = obj;
    }

    public static C43750KkY A00(Object obj, int i) {
        return new C43750KkY(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        boolean zA03;
        AbstractC41978Jt9 abstractC41978Jt9;
        Function1 function1;
        ArrayList arrayListA1R;
        C29Y c29y;
        C29X c29xA00;
        Paint paintA0T;
        Shader radialGradient;
        C29Y c29y2;
        C29X c29xA002;
        Window window;
        View decorView;
        C0A1 c0a1A00;
        C2JG c2jg;
        Function1 function12;
        CanvasCreationViewModel canvasCreationViewModel;
        CanvasCreationViewModel canvasCreationViewModel2;
        Function1 function13;
        Object obj;
        Function0 function0;
        switch (this.f2566$t) {
            case 0:
            case 1:
            case 2:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    return AbstractC22353AkE.A0t(this.A00);
                }
                throw AbstractC36439HSu.A0m(threadCurrentThread);
            case 3:
                zA03 = C42031JuB.A03(((AbstractC41978Jt9) this.A00).A01);
                return Boolean.valueOf(zA03);
            case 4:
                C39656Isk.A04((C39656Isk) this.A00, null, true, false);
                return C0Es.A00;
            case 5:
                C39656Isk.A04((C39656Isk) this.A00, null, false, true);
                return C0Es.A00;
            case 6:
                C39656Isk c39656Isk = (C39656Isk) this.A00;
                Application applicationA08 = c39656Isk.A08();
                AnonymousClass473 anonymousClass473 = ((AbstractC41978Jt9) c39656Isk).A01;
                ImagineCreateParams imagineCreateParams = c39656Isk.A0C;
                C41805Jnw c41805Jnw = c39656Isk.A06;
                C42000JtW c42000JtW = c39656Isk.A08;
                C41854JqZ c41854JqZ = c39656Isk.A07;
                JTa jTa = c39656Isk.A0H;
                if (jTa != null) {
                    InterfaceC17500kW interfaceC17500kW = jTa.A03;
                    J66 j66 = c39656Isk.A03;
                    C24750yX.A0G(applicationA08, 1);
                    AbstractC22363AkO.A0u(3, imagineCreateParams, c41805Jnw, c42000JtW, c41854JqZ);
                    C24750yX.A0G(interfaceC17500kW, 7);
                    C37472HrN c37472HrN = new C37472HrN(applicationA08);
                    c37472HrN.A00 = applicationA08;
                    c37472HrN.A02 = anonymousClass473;
                    c37472HrN.A06 = imagineCreateParams;
                    c37472HrN.A03 = c41805Jnw;
                    c37472HrN.A05 = c42000JtW;
                    c37472HrN.A04 = c41854JqZ;
                    c37472HrN.A07 = interfaceC17500kW;
                    c37472HrN.A01 = j66;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c37472HrN;
                }
                str = "keyboardVisibilityChangeDetector";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                C39656Isk c39656Isk2 = (C39656Isk) this.A00;
                Application applicationA082 = c39656Isk2.A08();
                AnonymousClass473 anonymousClass4732 = ((AbstractC41978Jt9) c39656Isk2).A01;
                ImagineEditParams imagineEditParams = c39656Isk2.A0D;
                C42000JtW c42000JtW2 = c39656Isk2.A08;
                JTa jTa2 = c39656Isk2.A0H;
                if (jTa2 != null) {
                    InterfaceC17500kW interfaceC17500kW2 = jTa2.A03;
                    C43991Kom c43991KomA01 = C43991Kom.A01(c39656Isk2, 44);
                    C43991Kom c43991KomA012 = C43991Kom.A01(c39656Isk2, 45);
                    AbstractC93764aE.A0k(1, applicationA082, imagineEditParams, c42000JtW2);
                    C24750yX.A0G(interfaceC17500kW2, 5);
                    C37471HrM c37471HrM = new C37471HrM(applicationA082);
                    c37471HrM.A00 = applicationA082;
                    c37471HrM.A01 = anonymousClass4732;
                    c37471HrM.A03 = imagineEditParams;
                    c37471HrM.A02 = c42000JtW2;
                    c37471HrM.A06 = interfaceC17500kW2;
                    c37471HrM.A05 = c43991KomA01;
                    c37471HrM.A04 = c43991KomA012;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c37471HrM;
                }
                str = "keyboardVisibilityChangeDetector";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 8:
                C39656Isk c39656Isk3 = (C39656Isk) this.A00;
                Application applicationA083 = c39656Isk3.A08();
                AnonymousClass473 anonymousClass4733 = ((AbstractC41978Jt9) c39656Isk3).A01;
                ImagineCreateParams imagineCreateParams2 = c39656Isk3.A0C;
                EnumC39908Iwr enumC39908Iwr = imagineCreateParams2.A0B;
                if (enumC39908Iwr == null) {
                    int iOrdinal = imagineCreateParams2.A05.ordinal();
                    enumC39908Iwr = (iOrdinal == 4 || iOrdinal == 3) ? EnumC39908Iwr.A07 : EnumC39908Iwr.A05;
                }
                return new C42316K2v(applicationA083, new Bundle(0), anonymousClass4733, c39656Isk3.A05, imagineCreateParams2.A0A, enumC39908Iwr, C0RG.A00, imagineCreateParams2.A06.toString(), imagineCreateParams2.A0L, true, false, false, c39656Isk3.A0Q, AbstractC26615Cgf.A00(((AbstractC41978Jt9) c39656Isk3).A00));
            case 9:
                abstractC41978Jt9 = (AbstractC41978Jt9) this.A00;
                function1 = C43895Kn5.A00;
                abstractC41978Jt9.A0D(function1);
                zA03 = true;
                return Boolean.valueOf(zA03);
            case 10:
                C37455Hqz c37455Hqz = ((C39656Isk) this.A00).A0A;
                if (c37455Hqz != null) {
                    zA03 = c37455Hqz.A0G();
                    return Boolean.valueOf(zA03);
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 11:
                abstractC41978Jt9 = (AbstractC41978Jt9) this.A00;
                function1 = C43900KnA.A00;
                abstractC41978Jt9.A0D(function1);
                zA03 = true;
                return Boolean.valueOf(zA03);
            case 12:
                C37455Hqz c37455Hqz2 = ((C39656Isk) this.A00).A0A;
                if (c37455Hqz2 != null) {
                    InterfaceC22272Ais.A00.A00(AbstractC22353AkE.A08(c37455Hqz2.A01), c37455Hqz2.A03, C0RG.A01, C0RG.A0C, "https://www.facebook.com/privacy/guide/generative-ai/");
                    return C0Es.A00;
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                C37465HrF c37465HrF = ((C39656Isk) this.A00).A0G;
                if (c37465HrF == null) {
                    str = "nuxViewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c37465HrF.A0G(false);
                zA03 = true;
                return Boolean.valueOf(zA03);
            case 14:
                C479229a c479229a = (C479229a) this.A00;
                int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A2Q, null);
                int iA032 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A0G, null);
                C29Y c29y3 = C29X.A02;
                Integer num = C0RG.A00;
                C29X c29xA003 = C61672qw.A00(null, num, 100.0f, 0);
                Integer num2 = C0RG.A01;
                C29X c29xA0Q = AbstractC165637oT.A0Q(C61672qw.A00(c29xA003, num2, 100.0f, 0), num, iA032, 2);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                Drawable drawableA09 = AbstractC42038JuL.A09(c2h4A0V, EnumC40032Iyw.A1d, null, Integer.valueOf(iA03));
                C24750yX.A0G(drawableA09, 0);
                return AbstractC165607oQ.A0a(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, null, new C5M2(drawableA09), null, AbstractC165647oU.A0Q(null, num, num2, 50.0f, 0), "CameraRollOpenGalleryItem", 0, false, true), c41681s6, c2h4A0V, c29xA0Q);
            case 15:
            case 17:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                AbstractC22352AkD.A1T(this.A00);
                return C0Es.A00;
            case 16:
                c2jg = (C2JG) this.A00;
                function12 = C43901KnB.A00;
                c2jg.A05(function12);
                return C0Es.A00;
            case 18:
                c2jg = (C2JG) this.A00;
                function12 = C43904KnE.A00;
                c2jg.A05(function12);
                return C0Es.A00;
            case 19:
                IRA ira = (IRA) this.A00;
                int iA06 = IRA.A06(ira);
                List list = ira.A04;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next() instanceof C39500Iq3) {
                                iA06++;
                            }
                        }
                    }
                }
                List list2 = ira.A04;
                arrayListA1R = AnonymousClass177.A1R(list2);
                int i = 0;
                for (Object obj2 : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    JWN jwn = (JWN) obj2;
                    C29X c29x = null;
                    if (jwn instanceof C39502Iq5) {
                        c29y = C29X.A02;
                        c29xA00 = c29y;
                    } else {
                        int i3 = (i - iA06) % 2;
                        c29y = C29X.A02;
                        c29xA00 = C61682qx.A00(null, i3 == 0 ? C0RG.A1G : C0RG.A02, 0, AbstractC165627oS.A0B());
                    }
                    C61672qw c61672qwA0q = AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0);
                    if (c29xA00 != c29y) {
                        c29x = c29xA00;
                    }
                    AbstractC22356AkH.A1V(Integer.valueOf(jwn.A00), AbstractC165607oQ.A0d(c29x, c61672qwA0q), arrayListA1R);
                    i = i2;
                }
                return C05A.A08(arrayListA1R);
            case 20:
                canvasCreationViewModel = ((C38523IOq) this.A00).A01;
                canvasCreationViewModel.A06(((C40963JZs) canvasCreationViewModel.A0L.getValue()).A03);
                return C0Es.A00;
            case 21:
                canvasCreationViewModel2 = ((C38523IOq) this.A00).A01;
                canvasCreationViewModel2.A05(C42782KLf.A00);
                return C0Es.A00;
            case 22:
                C40955JZk c40955JZk = (C40955JZk) this.A00;
                return c40955JZk != null ? c40955JZk.A01 : EnumC39811IvI.A03;
            case 23:
                return AbstractC480029j.A08((C479229a) this.A00, 2132026530);
            case 24:
                canvasCreationViewModel = null;
                canvasCreationViewModel.A06(((C40963JZs) canvasCreationViewModel.A0L.getValue()).A03);
                return C0Es.A00;
            case 25:
                throw AnonymousClass001.A0R("generateImagesJob");
            case 26:
                canvasCreationViewModel2 = null;
                canvasCreationViewModel2.A05(C42782KLf.A00);
                return C0Es.A00;
            case 27:
                function13 = ((C38482INb) this.A00).A04;
                obj = C42793KLq.A00;
                function13.invoke(obj);
                return C0Es.A00;
            case 28:
                function13 = ((C38482INb) this.A00).A04;
                obj = C42794KLr.A00;
                function13.invoke(obj);
                return C0Es.A00;
            case 29:
                function13 = ((C38482INb) this.A00).A04;
                obj = C42797KLu.A00;
                function13.invoke(obj);
                return C0Es.A00;
            case 30:
                function13 = ((C38482INb) this.A00).A04;
                obj = C42796KLt.A00;
                function13.invoke(obj);
                return C0Es.A00;
            case 31:
            case 47:
                Activity activityA00 = AbstractC460220k.A00(AbstractC22353AkE.A0A(this.A00));
                return AbstractC22352AkD.A0f((activityA00 == null || (window = activityA00.getWindow()) == null || (decorView = window.getDecorView()) == null || (c0a1A00 = AbstractC09630Lu.A00(decorView)) == null) ? AbstractC165627oS.A0E() : AbstractC165617oR.A07(AbstractC36435HSq.A0o(c0a1A00, 2).A00));
            case 32:
                Bitmap bitmap = ((C38439ILk) this.A00).A01.A01;
                float width = bitmap.getWidth() / 2.0f;
                float height = bitmap.getHeight() / 2.0f;
                float fMin = Math.min(width, height);
                paintA0T = AbstractC36437HSs.A0T();
                AbstractC36435HSq.A1R(paintA0T);
                AbstractC36437HSs.A1E(paintA0T, PorterDuff.Mode.DST_OUT);
                radialGradient = new RadialGradient(width, height, fMin, new int[]{0, 0, -1}, new float[]{0.0f, 0.25f, 1.0f}, Shader.TileMode.CLAMP);
                paintA0T.setShader(radialGradient);
                return paintA0T;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                int height2 = ((C38439ILk) this.A00).A01.A01.getHeight();
                paintA0T = AbstractC36437HSs.A0T();
                AbstractC36435HSq.A1R(paintA0T);
                AbstractC36437HSs.A1E(paintA0T, PorterDuff.Mode.DST_OUT);
                radialGradient = new LinearGradient(0.0f, 0.0f, 0.0f, height2 / 8.0f, new int[]{-1, 0, 0, 0, -1}, new float[]{0.0f, 0.33f, 0.5f, 0.66f, 1.0f}, Shader.TileMode.CLAMP);
                paintA0T.setShader(radialGradient);
                return paintA0T;
            case 34:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A00((C479229a) this.A00, EnumC40024Iyo.A05));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C38502INv c38502INv = (C38502INv) this.A00;
                function13 = c38502INv.A04;
                obj = c38502INv.A01;
                function13.invoke(obj);
                return C0Es.A00;
            case 36:
                C38502INv c38502INv2 = (C38502INv) this.A00;
                function13 = c38502INv2.A05;
                obj = c38502INv2.A01;
                function13.invoke(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return C41744Jmp.A00(AbstractC10760Rg.A0V("meta_ai_imagine_generated_image_", ((C38502INv) this.A00).A01.A00));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = ((INN) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c2jg = (C2JG) this.A00;
                function12 = C43910KnK.A00;
                c2jg.A05(function12);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c2jg = (C2JG) this.A00;
                function12 = C43913KnN.A00;
                c2jg.A05(function12);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                function0 = ((IRN) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 44:
                IRN irn = (IRN) this.A00;
                boolean zA06 = IRN.A06(irn);
                List list3 = irn.A04;
                arrayListA1R = AnonymousClass177.A1R(list3);
                int i4 = 0;
                for (Object obj3 : list3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    JWN jwn2 = (JWN) obj3;
                    C29X c29x2 = null;
                    if (jwn2 instanceof C39502Iq5) {
                        c29y2 = C29X.A02;
                        c29xA002 = c29y2;
                    } else {
                        int i6 = (i4 - (zA06 ? 1 : 0)) % 2;
                        c29y2 = C29X.A02;
                        c29xA002 = C61682qx.A00(null, i6 == 0 ? C0RG.A1G : C0RG.A02, 0, AbstractC165627oS.A0B());
                    }
                    C61672qw c61672qwA0q2 = AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0);
                    if (c29xA002 != c29y2) {
                        c29x2 = c29xA002;
                    }
                    AbstractC22356AkH.A1V(Integer.valueOf(jwn2.A00), AbstractC165607oQ.A0d(c29x2, c61672qwA0q2), arrayListA1R);
                    i4 = i5;
                }
                return C05A.A08(arrayListA1R);
            case 45:
                function13 = ((IQX) this.A00).A09;
                obj = C42809KMg.A00;
                function13.invoke(obj);
                return C0Es.A00;
            case 46:
                function13 = ((IQX) this.A00).A09;
                obj = C42807KMe.A00;
                function13.invoke(obj);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new PopupWindow(((C479229a) this.A00).A06.A0C);
            case 49:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
        }
    }
}
