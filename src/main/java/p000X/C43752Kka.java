package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.primitive.textinput.TextInputView;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kka */
/* loaded from: classes8.dex */
public final class C43752Kka extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2568$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43752Kka(int i, Object obj, Object obj2) {
        super(0);
        this.f2568$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C43752Kka A00(Object obj, Object obj2, int i) {
        return new C43752Kka(i, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:328:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0519 A[PHI: r1 r2
      0x0519: PHI (r1v22 X.29a) = (r1v21 X.29a), (r1v25 X.29a) binds: [B:289:0x03bd, B:327:0x050c] A[DONT_GENERATE, DONT_INLINE]
      0x0519: PHI (r2v17 java.lang.String) = (r2v16 java.lang.String), (r2v19 java.lang.String) binds: [B:289:0x03bd, B:327:0x050c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        C29X c29xA00;
        String str;
        C479229a c479229a;
        EnumC40033Iyx enumC40033Iyx;
        Function1 function1;
        Function1 function12;
        C42820KMr c42820KMr;
        Function1 function13;
        Function1 function14;
        Object c39549Iqq;
        Function1 function15;
        ImagineVideoViewModel imagineVideoViewModel;
        String str2;
        C4D0 c4d0A1O;
        C8RU c8ru;
        InterfaceC09350Kg interfaceC09350Kg;
        int i;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        switch (this.f2568$t) {
            case 0:
                Function1 function16 = ((IPX) this.A01).A02;
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A00;
                C24750yX.A0G(imagineGeneratedMedia, 1);
                C42820KMr c42820KMr2 = new C42820KMr();
                c42820KMr2.A00 = imagineGeneratedMedia;
                c42820KMr = c42820KMr2;
                function12 = function16;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39549Iqq = c42820KMr;
                function14 = function12;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 1:
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                c36894Hf4.A02();
                String str3 = ((C41784JnU) this.A01).A07;
                Object objInvoke = null;
                if (str3 != null) {
                    c36894Hf4.A06(str3);
                    int length = c36894Hf4.A01().length();
                    C2IO.A02(null);
                    TextInputView textInputView = c36894Hf4.A02;
                    if (textInputView != null) {
                        textInputView.setSelection(length, length);
                    }
                }
                return objInvoke;
            case 2:
                C37451Hqs c37451Hqs = ((IL1) this.A01).A01;
                C36894Hf4 c36894Hf42 = (C36894Hf4) this.A00;
                c37451Hqs.A02(c36894Hf42.A01());
                c36894Hf42.A02();
                c36894Hf42.A03();
                return C0Es.A00;
            case 3:
                function15 = ((C38558IPz) this.A01).A04;
                c39549Iqq = this.A00;
                function14 = function15;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 4:
                function15 = ((C38558IPz) this.A01).A03;
                c39549Iqq = this.A00;
                function14 = function15;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 5:
                Function1 function17 = ((C38558IPz) this.A01).A02;
                ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) this.A00;
                String str4 = imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A0C : null;
                KM3 km3 = new KM3();
                km3.A00 = str4;
                c42820KMr = km3;
                function12 = function17;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39549Iqq = c42820KMr;
                function14 = function12;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 6:
                IQ3 iq3 = (IQ3) this.A01;
                long j = IQ3.A0A;
                z = iq3.A06;
                str = null;
                c479229a = (C479229a) this.A00;
                enumC40033Iyx = z ? EnumC40033Iyx.A3E : EnumC40033Iyx.A3f;
                return AbstractC22352AkD.A06(AbstractC42038JuL.A03(c479229a, enumC40033Iyx, str));
            case 7:
            case 9:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                Function0 function0 = (Function0) this.A00;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 8:
                Object obj = this.A00;
                Function0 function02 = (Function0) this.A01;
                C24750yX.A0I(obj, function02);
                C39568IrI c39568IrI = new C39568IrI();
                AbstractC22362AkN.A19(c39568IrI, "fragment_props", obj);
                c39568IrI.A00 = function02;
                return c39568IrI;
            case 10:
                C2IO.A02(null);
                C39654Isi c39654Isi = (C39654Isi) this.A01;
                AbstractC36435HSq.A1B(c39654Isi.A06).A08(c39654Isi.A03.A0F ? C39550Iqr.A00 : C39559Ir0.A00);
                return AnonymousClass001.A0K();
            case 11:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                ImagineMEmuParams imagineMEmuParams = ((C39654Isi) this.A01).A03;
                String str5 = imagineMEmuParams.A07;
                String strA0i = imagineMEmuParams.A04;
                if (strA0i == null) {
                    strA0i = C18P.A0i();
                }
                String strA0i2 = C18P.A0i();
                Map map = imagineMEmuParams.A0B;
                EnumC56830SXs enumC56830SXs = imagineMEmuParams.A00;
                String str6 = imagineMEmuParams.A05;
                String str7 = imagineMEmuParams.A08;
                EnumC56836SXz enumC56836SXz = imagineMEmuParams.A01;
                String str8 = imagineMEmuParams.A06;
                C24750yX.A0G(anonymousClass473, 1);
                C41916Jrg c41916Jrg = new C41916Jrg();
                c41916Jrg.A03 = anonymousClass473;
                c41916Jrg.A08 = str5;
                c41916Jrg.A04 = strA0i;
                c41916Jrg.A06 = strA0i2;
                c41916Jrg.A0A = map;
                c41916Jrg.A01 = enumC56830SXs;
                c41916Jrg.A05 = str6;
                c41916Jrg.A09 = str7;
                c41916Jrg.A02 = enumC56836SXz;
                c41916Jrg.A07 = str8;
                InterfaceC12540aG interfaceC12540aG = JJP.A00;
                C24750yX.A0C(interfaceC12540aG);
                c41916Jrg.A00 = interfaceC12540aG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41916Jrg;
            case 12:
                C39654Isi c39654Isi2 = (C39654Isi) this.A01;
                Application applicationA08 = c39654Isi2.A08();
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A00;
                C41916Jrg c41916Jrg2 = (C41916Jrg) c39654Isi2.A05.getValue();
                boolean z2 = c39654Isi2.A0D;
                ImagineMEmuParams imagineMEmuParams2 = c39654Isi2.A03;
                C18Q.A0W(applicationA08, anonymousClass4732, c41916Jrg2);
                C24750yX.A0G(imagineMEmuParams2, 5);
                C37467HrI c37467HrI = new C37467HrI(applicationA08);
                c37467HrI.A00 = applicationA08;
                c37467HrI.A01 = anonymousClass4732;
                c37467HrI.A02 = c41916Jrg2;
                c37467HrI.A04 = z2;
                c37467HrI.A03 = imagineMEmuParams2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37467HrI;
            case 13:
                throw AnonymousClass001.A0R("surfaceSessionId");
            case 14:
                throw AnonymousClass001.A0R("getApplication");
            case 15:
                Context contextA00 = AbstractC480329m.A00((C2H4) this.A00);
                if (!(contextA00 instanceof Activity) && (contextA00 = AbstractC460220k.A00(contextA00)) == null) {
                    throw AnonymousClass001.A0P("Unable to find activity with context");
                }
                Uri uriA0F = AbstractC93734aB.A0F(AbstractC10760Rg.A0Z(AbstractC22351AkC.A00(75), contextA00.getPackageName()));
                Intent intent = new Intent(AbstractC44809L6o.A00(4));
                intent.setData(uriA0F);
                C09a.A00().A0A().A0B(contextA00, intent);
                return C0Es.A00;
            case 16:
                InterfaceC44260Kth interfaceC44260Kth = (InterfaceC44260Kth) this.A00;
                if (((KAA) interfaceC44260Kth).A00 != 0) {
                    interfaceC44260Kth.requestPermission();
                    function1 = ((IP9) this.A01).A02;
                    c39549Iqq = new C39548Iqp(KNN.A00);
                    function14 = function1;
                    function14.invoke(c39549Iqq);
                    return C0Es.A00;
                }
                function13 = ((IP9) this.A01).A02;
                C39544Iql c39544Iql = new C39544Iql();
                c39544Iql.A00 = true;
                c42820KMr = c39544Iql;
                function12 = function13;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39549Iqq = c42820KMr;
                function14 = function12;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 17:
                ((C38472IMr) this.A01).A04.invoke(AbstractC22352AkD.A0n(this.A00));
                return null;
            case 18:
                C21473AOb c21473AOb = InterfaceC22272Ais.A00;
                C2H4 c2h4 = (C2H4) this.A00;
                c21473AOb.A00(AbstractC480329m.A00(c2h4), ((C38472IMr) this.A01).A02, C0RG.A01, C0RG.A0N, AbstractC480029j.A08(c2h4, 2132025587));
                return C0Es.A00;
            case 19:
                Function1 function18 = ((C38472IMr) this.A01).A03;
                c39549Iqq = new C39549Iqq((List) this.A00, false);
                function14 = function18;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 20:
                List list = (List) this.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    J9Q j9q = (J9Q) obj2;
                    int i4 = i2 % 2;
                    C29Y c29y = C29X.A02;
                    AbstractC22356AkH.A1V(Integer.valueOf(j9q.A00), AbstractC165637oT.A0P(C61682qx.A00(null, i4 == 0 ? C0RG.A1G : C0RG.A02, 0, AbstractC165627oS.A0B()), C0RG.A00, 0), arrayListA1R);
                    i2 = i3;
                }
                return C05A.A08(arrayListA1R);
            case 21:
                Object obj3 = this.A00;
                C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.litho.permissions.PermissionState");
                InterfaceC44260Kth interfaceC44260Kth2 = (InterfaceC44260Kth) obj3;
                if (((KAA) interfaceC44260Kth2).A00 != 0) {
                    interfaceC44260Kth2.requestPermission();
                    function1 = null;
                    c39549Iqq = new C39548Iqp(KNN.A00);
                    function14 = function1;
                    function14.invoke(c39549Iqq);
                    return C0Es.A00;
                }
                function13 = null;
                C39544Iql c39544Iql2 = new C39544Iql();
                c39544Iql2.A00 = true;
                c42820KMr = c39544Iql2;
                function12 = function13;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39549Iqq = c42820KMr;
                function14 = function12;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 22:
            case 25:
                ((P3D) ((InterfaceC56162Rx1) this.A01)).A01.A02(this.A00);
                return C0Es.A00;
            case 23:
                C43989Kok c43989KokA01 = C43989Kok.A01(this.A01, 41);
                R7F r7f = new R7F();
                K4F k4f = new K4F();
                k4f.A00 = new JPC(c43989KokA01);
                r7f.A00 = k4f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return r7f;
            case 24:
                throw AnonymousClass001.A0R("handleUiAction");
            case 26:
                if (this.A00 instanceof KNG) {
                    throw AnonymousClass001.A0R("handleUiAction");
                }
                return null;
            case 27:
                IQU iqu = (IQU) this.A01;
                C36894Hf4 c36894Hf43 = iqu.A00;
                CharSequence charSequence = iqu.A01;
                c36894Hf43.A06(charSequence);
                int length2 = AbstractC165627oS.A1Y((C2JG) this.A00) ? charSequence.length() : 0;
                c29xA00 = null;
                C2IO.A02(null);
                TextInputView textInputView2 = c36894Hf43.A02;
                if (textInputView2 != null) {
                    textInputView2.setSelection(length2, length2);
                    return null;
                }
                return c29xA00;
            case 28:
                Function0 function03 = ((IQU) this.A01).A02;
                if (function03 != null) {
                    function03.invoke();
                }
                ((C2JG) this.A00).A05(C43933Knh.A00);
                return C0Es.A00;
            case 29:
                ((C38561IQc) this.A01).A05.invoke(AbstractC22352AkD.A0n(this.A00));
                return C43742KkQ.A00(7);
            case 30:
                C479229a c479229a2 = (C479229a) this.A00;
                int iA09 = AbstractC36439HSu.A09(c479229a2) - AbstractC165637oT.A05(c479229a2, 48.0d);
                C29Y c29y2 = C29X.A02;
                c29xA00 = C61682qx.A00(null, C0RG.A0j, 0, AbstractC165617oR.A07(iA09));
                if (((C38561IQc) this.A01).A0E) {
                    return AbstractC165637oT.A0P(c29xA00, C0RG.A01, 0);
                }
                return c29xA00;
            case 31:
                function15 = ((C38561IQc) this.A01).A09;
                c39549Iqq = this.A00;
                function14 = function15;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 32:
                function15 = ((C38561IQc) this.A01).A08;
                c39549Iqq = this.A00;
                function14 = function15;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                function15 = ((C38561IQc) this.A01).A0A;
                c39549Iqq = this.A00;
                function14 = function15;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case 34:
                function15 = ((C38561IQc) this.A01).A07;
                c39549Iqq = this.A00;
                function14 = function15;
                function14.invoke(c39549Iqq);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                boolean z3 = ((IQ8) this.A01).A07;
                str = null;
                c479229a = (C479229a) this.A00;
                if (z3) {
                    enumC40033Iyx = EnumC40033Iyx.A0F;
                }
                return AbstractC22352AkD.A06(AbstractC42038JuL.A03(c479229a, enumC40033Iyx, str));
            case 36:
                C38578IQu c38578IQu = (C38578IQu) this.A01;
                long j2 = C38578IQu.A07;
                z = c38578IQu.A02.A07;
                str = null;
                c479229a = (C479229a) this.A00;
                if (z) {
                }
                return AbstractC22352AkD.A06(AbstractC42038JuL.A03(c479229a, enumC40033Iyx, str));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C4JT c4jt = ((ImagineVideoRepository) this.A01).A02;
                InterfaceC89604Fx interfaceC89604Fx = (InterfaceC89604Fx) this.A00;
                C24750yX.A0F(interfaceC89604Fx);
                return AbstractC41827JoK.A02(c4jt, interfaceC89604Fx);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C39632IsM c39632IsM = (C39632IsM) this.A01;
                ImagineVideoViewModel imagineVideoViewModelA0t = AbstractC36437HSs.A0t(c39632IsM);
                EnumC39955Ixc enumC39955IxcA03 = c39632IsM.A03();
                C43344Kdo c43344KdoA1M = AbstractC36435HSq.A1M(c39632IsM, 22);
                C40343JAm c40343JAm = (C40343JAm) this.A00;
                AbstractC93764aE.A13(imagineVideoViewModelA0t, c40343JAm, enumC39955IxcA03);
                C39639IsT c39639IsT = new C39639IsT();
                c39639IsT.A02 = imagineVideoViewModelA0t;
                c39639IsT.A01 = c40343JAm;
                c39639IsT.A00 = enumC39955IxcA03;
                c39639IsT.A03 = c43344KdoA1M;
                return c39639IsT;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C39629IsJ c39629IsJ = (C39629IsJ) this.A01;
                C39629IsJ.A01(c39629IsJ, JHC.A00(c39629IsJ).A03);
                C41786JnX c41786JnX = (C41786JnX) this.A00;
                ImagineVideoViewModel imagineVideoViewModel2 = JHC.A00(c39629IsJ).A02;
                if (imagineVideoViewModel2 != null) {
                    String str9 = AbstractC36435HSq.A1D(imagineVideoViewModel2.A0Q).A0E;
                    ImagineVideoViewModel imagineVideoViewModel3 = JHC.A00(c39629IsJ).A02;
                    if (imagineVideoViewModel3 != null) {
                        String strA00 = JHE.A00(AbstractC36435HSq.A1D(imagineVideoViewModel3.A0Q).A0B);
                        C24750yX.A0G(str9, 1);
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        linkedHashMapA10.put("upsell_type", str9);
                        linkedHashMapA10.put("upsell_button_action", strA00);
                        C62112rg c62112rgA0A = C18O.A0A(c41786JnX.A00, "nme_gai_waterfall_event");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A5q(EnumC40048IzO.MOVIE_GEN, "surface");
                            c62112rgA0A.A5q(EnumC40072Izm.A01, "event");
                            c62112rgA0A.A5q(EnumC40047IzN.ENTRYPOINT, "stage");
                            c62112rgA0A.A7f("entrypoint", "nme_gai_meta_ai_movie_gen_generation_dialog");
                            c62112rgA0A.A6Z("extra_data", linkedHashMapA10);
                            c62112rgA0A.Beo();
                        }
                        return C0Es.A00;
                    }
                }
                AbstractC22352AkD.A14();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                C479229a c479229a3 = (C479229a) this.A00;
                INB inb = (INB) this.A01;
                gradientDrawableA0c.setShape(0);
                AbstractC42038JuL.A0C(gradientDrawableA0c, c479229a3, inb.A03);
                float fA02 = AbstractC165617oR.A02(c479229a3, inb.A00);
                float fA022 = AbstractC165617oR.A02(c479229a3, inb.A01);
                float[] fArr = {fA02, fA02, fA022, fA022, 0.0f, 0.0f, 0.0f, 0.0f};
                AbstractC36439HSu.A1Y(fArr, fA022, fA02);
                gradientDrawableA0c.setCornerRadii(fArr);
                return gradientDrawableA0c;
            case 44:
                GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
                C479229a c479229a4 = (C479229a) this.A00;
                INB inb2 = (INB) this.A01;
                gradientDrawableA0c2.setShape(0);
                gradientDrawableA0c2.setCornerRadius(Math.max(AbstractC165617oR.A02(c479229a4, inb2.A00), AbstractC165617oR.A02(c479229a4, inb2.A01)));
                AbstractC42038JuL.A0C(gradientDrawableA0c2, c479229a4, inb2.A04);
                return gradientDrawableA0c2;
            case 45:
                ImagineVideoViewModel imagineVideoViewModel4 = ((IOY) this.A01).A01;
                C42034JuE c42034JuE = (C42034JuE) this.A00;
                String str10 = c42034JuE.A0I;
                String str11 = c42034JuE.A0H;
                if (!imagineVideoViewModel4.A06) {
                    imagineVideoViewModel4.A06 = true;
                    if (str10 != null && str11 != null) {
                        ImagineVideoViewModel.A0F(imagineVideoViewModel4, str10, str11);
                        imagineVideoViewModel4.A0D.A03(C0RG.A0C, str11, "Download", imagineVideoViewModel4.A0G.A01.name(), ImagineVideoViewModel.A02(imagineVideoViewModel4, null));
                    }
                }
                return C0Es.A00;
            case 46:
                imagineVideoViewModel = ((IOY) this.A01).A01;
                str2 = ((C42034JuE) this.A00).A0I;
                c4d0A1O = AbstractC36435HSq.A1O(imagineVideoViewModel);
                c8ru = C8RU.A01;
                interfaceC09350Kg = null;
                i = 11;
                AbstractC42681u7.A02(null, c8ru, new C43311Kcy(imagineVideoViewModel, str2, interfaceC09350Kg, i), c4d0A1O, 2);
                return C0Es.A00;
            case 47:
                imagineVideoViewModel = ((IOY) this.A01).A01;
                str2 = ((C42034JuE) this.A00).A0I;
                c4d0A1O = AbstractC36435HSq.A1O(imagineVideoViewModel);
                c8ru = C8RU.A01;
                interfaceC09350Kg = null;
                i = 10;
                AbstractC42681u7.A02(null, c8ru, new C43311Kcy(imagineVideoViewModel, str2, interfaceC09350Kg, i), c4d0A1O, 2);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                Long l = ((IL3) this.A01).A00;
                if (l != null) {
                    long jLongValue = l.longValue();
                    C2JG c2jg = (C2JG) this.A00;
                    if (jLongValue > AbstractC36440HSv.A0d(c2jg).longValue()) {
                        AbstractC41456Jhw.A00(c2jg, Long.valueOf(jLongValue));
                    }
                }
                return C43742KkQ.A00(8);
            case 49:
                return C38545IPm.A05((C479229a) this.A00);
        }
    }
}
