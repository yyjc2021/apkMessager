package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43759Kkh extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2575$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43759Kkh(Object obj, int i) {
        super(0);
        this.f2575$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C43759Kkh(obj, i));
    }

    public static C43759Kkh A01(Object obj, int i) {
        return new C43759Kkh(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e5  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C39640IsU c39640IsUA00;
        C42306K2l c42306K2l;
        Object value;
        J9I j9i;
        Object value2;
        C40314J9j c40314J9j;
        switch (this.f2575$t) {
            case 0:
            case 9:
            case 21:
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return this.A00;
            case 1:
            case 10:
            case 22:
            case 25:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 2:
            case 11:
            case 23:
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC22360AkL.A0I(this.A00);
            case 3:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                C40347JAq c40347JAq = ((C42768KKp) abstractC37438Hqe.A07()).A00.A01;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(abstractC37438Hqe);
                Application application = (Application) AbstractC22361AkM.A04(abstractC37438Hqe);
                AnonymousClass473 anonymousClass473A09 = abstractC37438Hqe.A09();
                C18P.A1J(c40347JAq, application);
                C42306K2l c42306K2l2 = new C42306K2l();
                c42306K2l2.A03 = c40347JAq;
                c42306K2l2.A01 = lifecycleScope;
                c42306K2l2.A00 = application;
                c42306K2l2.A02 = anonymousClass473A09;
                c42306K2l = c42306K2l2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42306K2l;
            case 4:
                C37460Hr5 c37460Hr5 = ((IOP) this.A00).A00;
                C0WC c0wc = c37460Hr5.A08;
                if (!((J9I) c0wc.getValue()).A01) {
                    do {
                        value = c0wc.getValue();
                        String str = ((J9I) value).A00;
                        C24750yX.A0G(str, 1);
                        j9i = new J9I();
                        j9i.A01 = true;
                        j9i.A00 = str;
                    } while (!AbstractC36436HSr.A1Z(value, j9i, c0wc));
                    C0WC c0wc2 = c37460Hr5.A07;
                    do {
                        value2 = c0wc2.getValue();
                        C40314J9j c40314J9j2 = (C40314J9j) value2;
                        String str2 = c40314J9j2.A00;
                        String str3 = c40314J9j2.A01;
                        C18P.A1I(str2, str3);
                        c40314J9j = new C40314J9j();
                        c40314J9j.A02 = false;
                        c40314J9j.A00 = str2;
                        c40314J9j.A01 = str3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } while (!c0wc2.AH4(value2, c40314J9j));
                    C43334Kdb.A04(c37460Hr5, c37460Hr5.A00, 4);
                }
                return C0Es.A00;
            case 5:
                C37460Hr5 c37460Hr52 = ((IOP) this.A00).A00;
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(c37460Hr52.A04.A01);
                c141626jvA00.A04(EnumC40018Iyh.A09, "102");
                c141626jvA00.A04(EnumC40018Iyh.A05, "image_viewer");
                c141626jvA00.A03();
                LifecycleCoroutineScope lifecycleCoroutineScope = c37460Hr52.A00;
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C43334Kdb.A03(c37460Hr52, AbstractC42631u1.A00, lifecycleCoroutineScope, 5);
                c37460Hr52.A02.A07.invoke(((J9I) c37460Hr52.A0A.getValue()).A00);
                return C0Es.A00;
            case 6:
            case 7:
                GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                C479229a c479229a = (C479229a) this.A00;
                gradientDrawableA0c.setShape(0);
                AbstractC42038JuL.A0C(gradientDrawableA0c, c479229a, EnumC40033Iyx.A2q);
                gradientDrawableA0c.setCornerRadius(AbstractC22358AkJ.A01(c479229a, IOP.A06));
                return gradientDrawableA0c;
            case 8:
                AbstractC37438Hqe abstractC37438Hqe2 = (AbstractC37438Hqe) this.A00;
                abstractC37438Hqe2.A07();
                AbstractC99564kv.A00(abstractC37438Hqe2.requireContext(), abstractC37438Hqe2.A09(), C0RG.A0C);
                throw AnonymousClass001.A0R("threadIdentifier");
            case 12:
                C41610JkQ c41610JkQ = (C41610JkQ) this.A00;
                C42021Jtx c42021Jtx = new C42021Jtx();
                c42021Jtx.A00 = c41610JkQ;
                int i = 7;
                C0VW c0vwA10 = AbstractC22352AkD.A10(new C41904JrQ(null, false ? 1 : 0, i));
                c42021Jtx.A03 = c0vwA10;
                C0VW c0vwA102 = AbstractC22352AkD.A10(new C41974Jss(EnumC39956Ixd.A03, "RECENTS_SECTION_ID"));
                c42021Jtx.A02 = c0vwA102;
                C0VW c0vwA00 = AbstractC07270Ab.A00(null);
                c42021Jtx.A01 = c0vwA00;
                c42021Jtx.A04 = AbstractC07350Aj.A02(new C41904JrQ(false ? 1 : 0, false ? 1 : 0, i), AbstractC42831uN.A02(AbstractC42501to.A00), C0BB.A00(new C29058DmQ(c42021Jtx, null, 1), c0vwA10, c0vwA102, c0vwA00), C07320Ag.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42021Jtx;
            case 13:
                InterfaceC44563Kyj interfaceC44563Kyj = AbstractC41134Jcj.A00((Fragment) this.A00).A00;
                if (interfaceC44563Kyj != null) {
                    interfaceC44563Kyj.BPj();
                }
                return C0Es.A00;
            case 14:
                InterfaceC44563Kyj interfaceC44563Kyj2 = AbstractC41134Jcj.A00((Fragment) this.A00).A00;
                if (interfaceC44563Kyj2 != null) {
                    return Boolean.valueOf(interfaceC44563Kyj2.AGF());
                }
                return null;
            case 15:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c39640IsUA00 = AbstractC41134Jcj.A00((Fragment) this.A00);
                AiStudioHomeParams aiStudioHomeParams = (AiStudioHomeParams) c39640IsUA00.A03.getValue();
                C24750yX.A0G(aiStudioHomeParams, 0);
                return !aiStudioHomeParams.A07 ? EnumC39955Ixc.A03 : EnumC39955Ixc.A02;
            case 16:
            case 36:
                C24750yX.A0G(((AbstractC37436Hqc) this.A00).A03.getValue(), 0);
                C27806D5g c27806D5g = new C27806D5g();
                InterfaceC12540aG interfaceC12540aG = JJP.A00;
                C24750yX.A0C(interfaceC12540aG);
                c27806D5g.A00 = interfaceC12540aG;
                c42306K2l = c27806D5g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42306K2l;
            case 17:
                AbstractC37436Hqc abstractC37436Hqc = (AbstractC37436Hqc) this.A00;
                Application applicationA0N = AbstractC36438HSt.A0N(abstractC37436Hqc);
                AiStudioHomeParams aiStudioHomeParamsA01 = AbstractC41134Jcj.A01(abstractC37436Hqc);
                C42021Jtx c42021Jtx2 = (C42021Jtx) AbstractC41134Jcj.A00(abstractC37436Hqc).A02.getValue();
                AnonymousClass473 anonymousClass473A0r = AbstractC36437HSs.A0r(abstractC37436Hqc);
                C24750yX.A0G(anonymousClass473A0r, 0);
                JSL jsl = (JSL) AbstractC36439HSu.A0o(anonymousClass473A0r, JSL.class, C43551KhI.A00);
                AbstractC93764aE.A0k(2, aiStudioHomeParamsA01, c42021Jtx2, jsl);
                C42307K2m c42307K2m = new C42307K2m();
                c42307K2m.A00 = applicationA0N;
                c42307K2m.A02 = aiStudioHomeParamsA01;
                c42307K2m.A01 = c42021Jtx2;
                c42307K2m.A03 = jsl;
                c42306K2l = c42307K2m;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42306K2l;
            case 18:
                AbstractC37436Hqc abstractC37436Hqc2 = (AbstractC37436Hqc) this.A00;
                EnumC39809IvG enumC39809IvG = AbstractC41134Jcj.A01(abstractC37436Hqc2).A05;
                C42021Jtx c42021Jtx3 = (C42021Jtx) AbstractC41134Jcj.A00(abstractC37436Hqc2).A02.getValue();
                C27550CxI c27550CxI = (C27550CxI) AbstractC41134Jcj.A00(abstractC37436Hqc2).A04.getValue();
                AnonymousClass473 anonymousClass473A0r2 = AbstractC36437HSs.A0r(abstractC37436Hqc2);
                C24750yX.A0G(anonymousClass473A0r2, 0);
                JSL jsl2 = (JSL) AbstractC36439HSu.A0o(anonymousClass473A0r2, JSL.class, C43551KhI.A00);
                AbstractC93764aE.A14(c42021Jtx3, c27550CxI, jsl2);
                C42308K2n c42308K2n = new C42308K2n();
                c42308K2n.A02 = enumC39809IvG;
                c42308K2n.A00 = c42021Jtx3;
                c42308K2n.A01 = c27550CxI;
                c42308K2n.A03 = jsl2;
                c42306K2l = c42308K2n;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42306K2l;
            case 19:
            case 20:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (!C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    throw AbstractC36439HSu.A0m(threadCurrentThread);
                }
                return AbstractC22353AkE.A0t(this.A00);
            case 27:
                c39640IsUA00 = (C39640IsU) this.A00;
                AiStudioHomeParams aiStudioHomeParams2 = (AiStudioHomeParams) c39640IsUA00.A03.getValue();
                C24750yX.A0G(aiStudioHomeParams2, 0);
                if (!aiStudioHomeParams2.A07) {
                }
                break;
            case 28:
                AbstractC37438Hqe abstractC37438Hqe3 = (AbstractC37438Hqe) this.A00;
                return JGW.A00(abstractC37438Hqe3.requireContext(), abstractC37438Hqe3.A09());
            case 29:
                return AbstractC36435HSq.A17(this.A00);
            case 30:
                AbstractC37438Hqe abstractC37438Hqe4 = (AbstractC37438Hqe) this.A00;
                Context contextRequireContext = abstractC37438Hqe4.requireContext();
                AnonymousClass473 anonymousClass473A092 = abstractC37438Hqe4.A09();
                Object objA00 = ((G90) AbstractC29061Hl.A06(anonymousClass473A092, 101226)).A00(C27550CxI.class, HUP.A00(contextRequireContext, anonymousClass473A092, 49));
                C24750yX.A0C(objA00);
                return objA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Fragment fragment = (Fragment) this.A00;
                Application applicationA0N2 = AbstractC36438HSt.A0N(fragment);
                AiStudioHomeParams aiStudioHomeParamsA012 = AbstractC41134Jcj.A01(fragment);
                C42021Jtx c42021Jtx4 = (C42021Jtx) AbstractC41134Jcj.A00(fragment).A02.getValue();
                C24750yX.A0J(aiStudioHomeParamsA012, c42021Jtx4);
                C42302K2h c42302K2h = new C42302K2h();
                c42302K2h.A00 = applicationA0N2;
                c42302K2h.A02 = aiStudioHomeParamsA012;
                c42302K2h.A01 = c42021Jtx4;
                c42306K2l = c42302K2h;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42306K2l;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C38505INy c38505INy = (C38505INy) this.A00;
                if (c38505INy.A0C && !c38505INy.A05.A00()) {
                    c38505INy.A07.invoke();
                }
                return C0Es.A00;
            case 44:
                return AbstractC41946JsF.A02(((C38505INy) this.A00).A0A);
            case 45:
                return AbstractC41946JsF.A00((C479229a) this.A00);
            case 46:
                return Integer.valueOf(((C38506INz) this.A00).A01);
            case 47:
                InterfaceC60216UDy interfaceC60216UDy = ((C38506INz) this.A00).A0A;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : interfaceC60216UDy) {
                    if (obj instanceof C39451IpF) {
                        arrayListA0t.add(obj);
                    }
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(it.next());
                }
                return arrayListA1R;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
                return JGY.A00(AbstractC42038JuL.A03((C479229a) this.A00, EnumC40033Iyx.A3N, null));
        }
    }
}
