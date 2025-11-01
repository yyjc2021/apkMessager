package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.view.View;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import com.meta.metaai.customization.service.MetaAiCustomizationNetworkService;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkZ */
/* loaded from: classes8.dex */
public final class C43751KkZ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2567$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43751KkZ(int i, Object obj, Object obj2) {
        super(0);
        this.f2567$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C43751KkZ A00(Object obj, Object obj2, int i) {
        return new C43751KkZ(i, obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x049e  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        View viewA04;
        C45251ym c45251ym;
        boolean z;
        String str;
        Function1 function1;
        Function0 function0;
        Object c25875CHv;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        switch (this.f2567$t) {
            case 3:
                function1 = ((C38506INz) this.A01).A06;
                c25875CHv = this.A00;
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 4:
                int i = ((C38506INz) this.A01).A01;
                List list = (List) this.A00;
                if (i < list.size()) {
                    return list.get(i);
                }
                return null;
            case 5:
                int i2 = ((C38506INz) this.A01).A01;
                List list2 = (List) this.A00;
                return Integer.valueOf(i2 < list2.size() ? ((C39451IpF) list2.get(i2)).A01.size() : 0);
            case 6:
                return AbstractC12100Xa.A0a((List) this.A00, ((C38490INj) this.A01).A00);
            case 7:
                List<C39456IpK> list3 = (List) this.A00;
                C38490INj c38490INj = (C38490INj) this.A01;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (C39456IpK c39456IpK : list3) {
                    C37448Hqp c37448Hqp = c38490INj.A03;
                    String str2 = c39456IpK.A05;
                    C24750yX.A0G(str2, 0);
                    C40355JAy c40355JAyA08 = c37448Hqp.A01.A08(str2);
                    if (c40355JAyA08 != null) {
                        String str3 = c40355JAyA08.A03;
                        if (str3 == null && (str3 = c40355JAyA08.A05) == null) {
                            str3 = c40355JAyA08.A0A;
                        }
                        AbstractC22356AkH.A1V(str2, new C41769JnE(str3, c40355JAyA08.A04, null, null, false, true, false, false), arrayListA0t);
                    }
                }
                return C05A.A08(arrayListA0t);
            case 8:
                ((IQR) this.A01).A02.A03((KQA) this.A00);
                return C0Es.A00;
            case 9:
                AbstractC22352AkD.A1T(this.A01);
                C27320Csa c27320Csa = (C27320Csa) this.A00;
                if (c27320Csa != null && (function0 = (Function0) c27320Csa.A04.element) != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 10:
                return Float.valueOf(AbstractC165637oT.A05((C479229a) this.A00, ((IO4) this.A01).A02 + 92.0f));
            case 11:
                C120855mo c120855mo = (C120855mo) this.A00;
                boolean z2 = ((IO5) this.A01).A0F;
                C873844v c873844v = c120855mo.A00;
                if (z2) {
                    if (c873844v != null && (c45251ym = c873844v.A01) != null && !c45251ym.A0E) {
                        AbstractC42311tU.A00();
                        c45251ym.A08(true);
                    }
                } else if (c873844v != null) {
                    c873844v.A03();
                }
                return AbstractC165627oS.A0S(46);
            case 12:
                return AbstractC42038JuL.A0B((C479229a) this.A00, ((IN7) this.A01).A05 ? EnumC40033Iyx.A03 : EnumC40033Iyx.A3f, null);
            case 13:
                if (((C38501INu) this.A01).A02.length() == 0) {
                    z = false;
                    if (!AbstractC18130li.A0Q(AbstractC18130li.A0A(((C36894Hf4) this.A00).A01()))) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 14:
                return Integer.valueOf(AbstractC165637oT.A05((C479229a) this.A00, 92.0d));
            case 15:
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                c36894Hf4.A03();
                c36894Hf4.A02();
                function0 = ((C38501INu) this.A01).A04;
                function0.invoke();
                return C0Es.A00;
            case 16:
                ((C36894Hf4) this.A00).A02();
                function0 = ((C38501INu) this.A01).A07;
                function0.invoke();
                return C0Es.A00;
            case 17:
                Cxg cxg = ((C23058AwG) this.A01).A06;
                if (cxg != null) {
                    cxg.A00();
                }
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 18:
                ((InterfaceC30153EAn) this.A00).Chp(new RunnableC28677Df0((C27204CqZ) this.A01));
                return C0Es.A00;
            case 19:
                function1 = ((C37307Hn3) this.A01).A0B;
                c25875CHv = this.A00;
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case 20:
                if (((C41769JnE) this.A00).A04) {
                    C37307Hn3 c37307Hn3 = (C37307Hn3) this.A01;
                    Runnable runnable = c37307Hn3.A07;
                    if (runnable != null) {
                        c37307Hn3.A00.removeCallbacks(runnable);
                    }
                    RunnableC42990KTq runnableC42990KTq = new RunnableC42990KTq(c37307Hn3);
                    c37307Hn3.A00.post(runnableC42990KTq);
                    c37307Hn3.A07 = runnableC42990KTq;
                }
                return C0Es.A00;
            case 21:
                ((C41768JnD) this.A01).A03((KLM) this.A00);
                return C0Es.A00;
            case 22:
                Canvas canvas = (Canvas) this.A00;
                AbstractC37241HlX abstractC37241HlX = (AbstractC37241HlX) this.A01;
                RadialGradient radialGradient = AbstractC37241HlX.A0R;
                canvas.scale(1.0f, abstractC37241HlX.A01, AbstractC36435HSq.A01(abstractC37241HlX.getWidth()), AbstractC36435HSq.A05(abstractC37241HlX));
                abstractC37241HlX.A08.setAlpha(abstractC37241HlX.A05);
                RectF rectF = abstractC37241HlX.A0E;
                AbstractC37241HlX.A00(canvas, AbstractC37241HlX.A0Q, abstractC37241HlX, rectF.centerX(), rectF.centerY(), rectF.width() / 200.0f, abstractC37241HlX.A02 * (rectF.height() / 200.0f));
                RectF rectF2 = abstractC37241HlX.A0D;
                AbstractC37241HlX.A00(canvas, AbstractC37241HlX.A0P, abstractC37241HlX, rectF2.centerX(), rectF2.centerY(), rectF2.width() / 200.0f, (rectF2.height() / 200.0f) * abstractC37241HlX.A00);
                RectF rectF3 = abstractC37241HlX.A0F;
                AbstractC37241HlX.A00(canvas, AbstractC37241HlX.A0R, abstractC37241HlX, rectF3.centerX(), rectF3.centerY(), rectF3.width() / 200.0f, abstractC37241HlX.A03 * (rectF3.height() / 200.0f));
                RectF rectF4 = abstractC37241HlX.A09;
                AbstractC37241HlX.A00(canvas, AbstractC37241HlX.A0L, abstractC37241HlX, rectF4.centerX(), rectF4.centerY(), rectF4.width() / 200.0f, rectF4.height() / 200.0f);
                RectF rectF5 = abstractC37241HlX.A0C;
                AbstractC37241HlX.A00(canvas, AbstractC37241HlX.A0O, abstractC37241HlX, rectF5.centerX(), rectF5.centerY(), rectF5.width() / 200.0f, rectF5.height() / 200.0f);
                RectF rectF6 = abstractC37241HlX.A0B;
                AbstractC37241HlX.A00(canvas, AbstractC37241HlX.A0N, abstractC37241HlX, rectF6.centerX(), rectF6.centerY(), rectF6.width() / 200.0f, rectF6.height() / 200.0f);
                RectF rectF7 = abstractC37241HlX.A0A;
                AbstractC37241HlX.A00(canvas, AbstractC37241HlX.A0M, abstractC37241HlX, rectF7.centerX(), rectF7.centerY(), rectF7.width() / 200.0f, rectF7.height() / 200.0f);
                return C0Es.A00;
            case 23:
                Canvas canvas2 = (Canvas) this.A00;
                AbstractC37238Hl8 abstractC37238Hl8 = (AbstractC37238Hl8) this.A01;
                int[] iArr = AbstractC37238Hl8.A0d;
                canvas2.rotate(abstractC37238Hl8.A0D, 0.0f, 0.0f);
                Paint paint = abstractC37238Hl8.A0J;
                AbstractC36435HSq.A1P(abstractC37238Hl8.A0P.A05, 255.0f, paint);
                float fMax = Math.max(abstractC37238Hl8.A0B * 0.02f, 0.0f);
                Matrix matrix = abstractC37238Hl8.A0I;
                float f = fMax + 2.3f;
                matrix.setScale(f, f, 0.0f, 0.0f);
                matrix.preTranslate(abstractC37238Hl8.A06 - 50.0f, -50.0f);
                LinearGradient linearGradient = abstractC37238Hl8.A0G;
                if (linearGradient != null) {
                    linearGradient.setLocalMatrix(matrix);
                }
                canvas2.drawCircle(0.0f, 0.0f, 50.0f, paint);
                return C0Es.A00;
            case 24:
                AbstractC37238Hl8 abstractC37238Hl82 = (AbstractC37238Hl8) this.A01;
                int[] iArr2 = AbstractC37238Hl8.A0d;
                Paint paint2 = abstractC37238Hl82.A0J;
                paint2.setShader(abstractC37238Hl82.A0M);
                Canvas canvas3 = (Canvas) this.A00;
                canvas3.drawCircle(0.0f, 0.0f, 50.0f, paint2);
                paint2.setShader(abstractC37238Hl82.A0N);
                canvas3.drawCircle(0.0f, 0.0f, 50.0f, paint2);
                return C0Es.A00;
            case 25:
                C29Y c29y = C29X.A02;
                C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A01, "android.widget.ImageView", 0);
                String strA08 = AbstractC480029j.A08((C479229a) this.A00, 2132026696);
                IQO iqo = (IQO) this.A01;
                float[] fArr = IQO.A0M;
                String strA0P = AbstractC10760Rg.A0P(strA08, ' ', iqo.A03 + 1);
                if (strA0P != null) {
                    c29xA0V = AbstractC165637oT.A0U(c29xA0V, strA0P, 0);
                }
                return AbstractC22362AkN.A0b(c29xA0V, EnumC49692Gu.A06, C0RG.A0j, 0);
            case 26:
                C479229a c479229a = (C479229a) this.A00;
                IMM imm = (IMM) this.A01;
                C29X c29x = imm.A00;
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                boolean z3 = imm.A03;
                String strA082 = AbstractC480029j.A08(c2h4A0V, 2132026343);
                EnumC40028Iys enumC40028Iys = EnumC40028Iys.A09;
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A1l;
                C29Y c29y2 = C29X.A02;
                IQY iqy = new IQY(null, AbstractC165627oS.A0Y(AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A1G, 0, AbstractC165627oS.A0F()), 0, AbstractC165627oS.A0B()), C0RG.A0u, new C70173Jq(AbstractC36437HSs.A05(z3 ? 1 : 0))), EnumC65342xb.TEXT_START, null, enumC40033Iyx, enumC40028Iys, C39687ItF.A00, strA082, null, null, null, 1, 0, false);
                Integer num = C0RG.A01;
                return AbstractC165607oQ.A0Y(AbstractC36435HSq.A16(iqy, c29y2, new KKZ(num, num, num), new C43749KkX(imm, 1), null), c41681s6, c2h4A0V, c29x);
            case 27:
                if (((IN8) this.A01).A01 != null) {
                    ((C2JG) this.A00).A00();
                }
                return C43742KkQ.A00(0);
            case 28:
                C38557IPy c38557IPy = (C38557IPy) this.A01;
                AnonymousClass473 anonymousClass473 = c38557IPy.A00;
                InterfaceC44493Kxa interfaceC44493Kxa = c38557IPy.A01;
                AbstractC189058vW abstractC189058vW = c38557IPy.A03;
                C41780JnQ c41780JnQ = c38557IPy.A04;
                InterfaceC44640Kzz interfaceC44640Kzz = c38557IPy.A02;
                C479229a c479229a2 = (C479229a) this.A00;
                C24750yX.A0G(c479229a2, 0);
                JPD jpd = (JPD) c479229a2.AgU().A0M(JPD.class);
                AbstractC22360AkL.A1N(anonymousClass473, c41780JnQ);
                C41691Jls c41691Jls = new C41691Jls();
                c41691Jls.A00 = anonymousClass473;
                c41691Jls.A02 = interfaceC44493Kxa;
                c41691Jls.A04 = abstractC189058vW;
                c41691Jls.A05 = c41780JnQ;
                c41691Jls.A03 = interfaceC44640Kzz;
                c41691Jls.A01 = jpd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41691Jls;
            case 29:
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A01;
                Context context = (Context) this.A00;
                C79W c79wA00 = AbstractC99564kv.A00(context, anonymousClass4732, C0RG.A00);
                MetaAiCustomizationNetworkService metaAiCustomizationNetworkService = new MetaAiCustomizationNetworkService();
                metaAiCustomizationNetworkService.A00 = c79wA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MetaAiCustomizationRepository metaAiCustomizationRepository = new MetaAiCustomizationRepository();
                metaAiCustomizationRepository.A01 = metaAiCustomizationNetworkService;
                metaAiCustomizationRepository.A00 = context;
                C17700kr c17700kr = C17700kr.A00;
                C0VW c0vwA00 = AbstractC07270Ab.A00(c17700kr);
                metaAiCustomizationRepository.A04 = c0vwA00;
                metaAiCustomizationRepository.A09 = c0vwA00;
                C0VW c0vwA002 = AbstractC07270Ab.A00(null);
                metaAiCustomizationRepository.A03 = c0vwA002;
                metaAiCustomizationRepository.A08 = c0vwA002;
                C0VW c0vwA003 = AbstractC07270Ab.A00(c17700kr);
                metaAiCustomizationRepository.A02 = c0vwA003;
                metaAiCustomizationRepository.A07 = c0vwA003;
                C0VW c0vwA004 = AbstractC07270Ab.A00(null);
                metaAiCustomizationRepository.A06 = c0vwA004;
                metaAiCustomizationRepository.A0B = c0vwA004;
                C0VW c0vwA005 = AbstractC07270Ab.A00(null);
                metaAiCustomizationRepository.A05 = c0vwA005;
                metaAiCustomizationRepository.A0A = c0vwA005;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return metaAiCustomizationRepository;
            case 30:
                Object obj = this.A01;
                Function1 function12 = (Function1) this.A00;
                C24750yX.A0I(obj, function12);
                C39569IrJ c39569IrJ = new C39569IrJ();
                AbstractC22362AkN.A19(c39569IrJ, "fragment_props", obj);
                c39569IrJ.A00 = function12;
                return c39569IrJ;
            case 31:
            case 32:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            default:
                Function0 function02 = (Function0) this.A00;
                if (function02 == null || (objInvoke = function02.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC22356AkH.A1S(this.A00);
                function0 = ((C39646Isa) this.A01).A02;
                if (function0 == null) {
                    str = "onCloseContainer";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                function0.invoke();
                return C0Es.A00;
            case 34:
                AbstractC22356AkH.A1S(this.A00);
                function0 = ((C39570IrK) this.A01).A01;
                if (function0 == null) {
                }
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Object obj2 = this.A00;
                Function0 function03 = (Function0) this.A01;
                C24750yX.A0I(obj2, function03);
                C39638IsS c39638IsS = new C39638IsS();
                AbstractC22362AkN.A19(c39638IsS, "fragment_props", obj2);
                c39638IsS.A00 = function03;
                return c39638IsS;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                function1 = ((C39656Isk) this.A01).A0M;
                JYZ jyz = ((C39515IqI) ((AbstractC40110J0z) this.A00)).A00;
                if (jyz == null) {
                    throw AnonymousClass001.A0O();
                }
                c25875CHv = new C25875CHv(jyz);
                function1.invoke(c25875CHv);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C39656Isk c39656Isk = (C39656Isk) this.A01;
                C37455Hqz c37455Hqz = c39656Isk.A0A;
                if (c37455Hqz == null) {
                    str = "viewModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                z = true;
                if (this.A00 == null) {
                    c37455Hqz.A0D();
                } else {
                    c39656Isk.A0D(C43897Kn7.A00);
                    if (C41969Jsg.A02(c39656Isk)) {
                        c39656Isk.A0D(C43898Kn8.A00);
                    }
                }
                return Boolean.valueOf(z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                boolean z4 = ((C39524IqR) this.A00).A01;
                str = "editViewModel";
                C37454Hqy c37454Hqy = ((C39656Isk) this.A01).A0B;
                if (z4) {
                    if (c37454Hqy != null) {
                        c37454Hqy.A08();
                        return C0Es.A00;
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                if (c37454Hqy != null) {
                    c37454Hqy.A09();
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 44:
                if (((C40963JZs) this.A01).A09 || (viewA04 = ((C479229a) this.A00).A06.A04("CanvasPromptInput")) == null) {
                    return null;
                }
                viewA04.clearFocus();
                return null;
            case 45:
                C38523IOq c38523IOq = (C38523IOq) this.A01;
                C40955JZk c40955JZk = (C40955JZk) this.A00;
                String strValueOf = String.valueOf(c40955JZk != null ? c40955JZk.A06 : null);
                CanvasCreationViewModel canvasCreationViewModel = c38523IOq.A01;
                C24750yX.A0G(strValueOf, 1);
                C41789Jna c41789Jna = canvasCreationViewModel.A02;
                C41789Jna.A00(c41789Jna);
                Map map = c41789Jna.A03;
                map.put("suggestion_section", strValueOf);
                map.put("suggestion_type", "tile");
                map.put(TraceFieldType.ContentType, "suggestion");
                map.put("current_screen", "results");
                C41789Jna.A01(c41789Jna, "scroll_content", false);
                return C0Es.A00;
            case 46:
                List list4 = ((C40963JZs) this.A01).A06;
                C2JG c2jg = (C2JG) this.A00;
                for (Object objInvoke : list4) {
                    if (((C40955JZk) objInvoke).A02 == c2jg.A00()) {
                        return objInvoke;
                    }
                }
                return null;
        }
    }
}
