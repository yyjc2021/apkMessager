package p000X;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkn */
/* loaded from: classes8.dex */
public final class C43765Kkn extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2581$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43765Kkn(Object obj, int i) {
        super(0);
        this.f2581$t = i;
        this.A00 = obj;
    }

    public static MetaAINuxArgs A00(Fragment fragment) {
        return (MetaAINuxArgs) JHW.A00(fragment).A02.getValue();
    }

    public static JZ6 A01(Context context, C37465HrF c37465HrF, int i) {
        String string = context.getString(i);
        C24750yX.A0C(string);
        List listSingletonList = Collections.singletonList(new C03R(context.getString(2132026643), c37465HrF.A03.A0A));
        C24750yX.A0C(listSingletonList);
        return new JZ6(null, string, listSingletonList);
    }

    public static C03R A02(Context context, C37465HrF c37465HrF) {
        return new C03R(context.getString(2132026641), c37465HrF.A03.A0B);
    }

    public static C43765Kkn A03(Object obj, int i) {
        return new C43765Kkn(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x07ea A[PHI: r0 r1
      0x07ea: PHI (r0v33 X.IPp) = (r0v30 X.IPp), (r0v35 X.IPp) binds: [B:514:0x07e4, B:512:0x07e1] A[DONT_GENERATE, DONT_INLINE]
      0x07ea: PHI (r1v12 kotlin.jvm.functions.Function1) = (r1v10 kotlin.jvm.functions.Function1), (r1v13 kotlin.jvm.functions.Function1) binds: [B:514:0x07e4, B:512:0x07e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0861 A[PHI: r0
      0x0861: PHI (r0v44 kotlin.jvm.functions.Function0) = (r0v28 kotlin.jvm.functions.Function0), (r0v45 kotlin.jvm.functions.Function0) binds: [B:516:0x07f1, B:534:0x085f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalStateException {
        Function0 function0;
        C37465HrF c37465HrF;
        C2JG c2jg;
        boolean z;
        C38548IPp c38548IPp;
        Function1 function1;
        EnumC40033Iyx enumC40033Iyx;
        int i;
        C42023Ju0 c42023Ju0;
        Integer num;
        int i2;
        String strA0t;
        boolean z2;
        JZ6 jz6A01;
        JZ6 jz6A012;
        Application application;
        int i3;
        EnumC40032Iyw enumC40032Iyw;
        int i4;
        EnumC40032Iyw enumC40032Iyw2;
        boolean z3;
        String str;
        boolean zA1X;
        int iA05;
        KAL kal;
        switch (this.f2581$t) {
            case 0:
            case 8:
                iA05 = AbstractC22360AkL.A05((C479229a) this.A00, 8.0d);
                Integer num2 = C0RG.A00;
                C24750yX.A0G(num2, 1);
                C37250Hlr c37250Hlr = new C37250Hlr();
                c37250Hlr.A00 = iA05;
                c37250Hlr.A01 = num2;
                kal = c37250Hlr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return kal;
            case 1:
                String strA00 = C41767JnC.A00(((C38572IQo) this.A00).A02.A01);
                if (strA00 == null) {
                    strA00 = "";
                }
                return C0C4.A04(strA00);
            case 2:
                c2jg = (C2JG) this.A00;
                z = false;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 3:
                Integer num3 = ((C38576IQs) this.A00).A02.A00;
                if (num3 != null) {
                    zA1X = false;
                    if (num3 == C0RG.A00) {
                        zA1X = true;
                    }
                }
                return Boolean.valueOf(zA1X);
            case 4:
                throw AbstractC36436HSr.A0o();
            case 5:
                iA05 = AbstractC165637oT.A05((C479229a) this.A00, 8.0d);
                Integer num22 = C0RG.A00;
                C24750yX.A0G(num22, 1);
                C37250Hlr c37250Hlr2 = new C37250Hlr();
                c37250Hlr2.A00 = iA05;
                c37250Hlr2.A01 = num22;
                kal = c37250Hlr2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return kal;
            case 6:
                return Boolean.valueOf(AbstractC42038JuL.A0E((C479229a) this.A00, EnumC40025Iyp.A0A));
            case 7:
                return AbstractC36438HSt.A0n(AbstractC42038JuL.A01((C479229a) this.A00, EnumC40029Iyt.A0L));
            case 9:
                return this.A00;
            case 10:
                zA1X = C18N.A1X(C1CO.A0A(((IR3) this.A00).A00), 36325351626201382L);
                return Boolean.valueOf(zA1X);
            case 11:
                return Integer.valueOf(((C38547IPo) this.A00).A03.length());
            case 12:
                throw AnonymousClass001.A0R("length");
            case 13:
                return C18N.A0g();
            case 14:
                return C18O.A0Z();
            case 15:
                Function0 function02 = ((IQ9) this.A00).A01;
                if (function02 == null) {
                    return null;
                }
                function02.invoke();
                return null;
            case 16:
                C479229a c479229a = (C479229a) this.A00;
                EnumC40033Iyx enumC40033Iyx2 = AbstractC41565Jjh.A09;
                float fA05 = AbstractC165637oT.A05(c479229a, 12.0d);
                C37249Hlq c37249Hlq = new C37249Hlq();
                c37249Hlq.A00 = fA05;
                kal = c37249Hlq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return kal;
            case 17:
                function0 = ((C38507IOa) this.A00).A01;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 18:
                InterfaceC44585Kz5 interfaceC44585Kz5 = ((C39419Ioj) this.A00).A00;
                if (interfaceC44585Kz5 != null) {
                    interfaceC44585Kz5.CBY();
                }
                return C0Es.A00;
            case 19:
                InterfaceC44585Kz5 interfaceC44585Kz52 = ((C39419Ioj) this.A00).A00;
                if (interfaceC44585Kz52 != null) {
                    interfaceC44585Kz52.Bpk();
                }
                return C0Es.A00;
            case 20:
                c38548IPp = (C38548IPp) this.A00;
                function1 = c38548IPp.A02;
                if (function1 != null) {
                    function1.invoke(c38548IPp.A01);
                }
                return C0Es.A00;
            case 21:
                c38548IPp = (C38548IPp) this.A00;
                function1 = c38548IPp.A04;
                if (function1 != null) {
                }
                return C0Es.A00;
            case 22:
                c38548IPp = (C38548IPp) this.A00;
                function1 = c38548IPp.A03;
                function1.invoke(c38548IPp.A01);
                return C0Es.A00;
            case 23:
                ILD ild = (ILD) this.A00;
                int iIntValue = ild.A01.intValue();
                if (iIntValue == 1) {
                    return new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, null, null, C5LL.A02(ild.A00.A02, null), null, null, "FeedbackImagePreviewComponent", 0, false, true);
                }
                if (iIntValue != 2) {
                    return AbstractC22352AkD.A0P();
                }
                FeedbackMedia feedbackMedia = ild.A00;
                return new IQV(null, null, null, null, feedbackMedia.A02, feedbackMedia.A01, null, 0L, true, true);
            case 24:
                function0 = ((C38593IRk) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 25:
                C37307Hn3.A04((C37307Hn3) this.A00);
                return C0Es.A00;
            case 26:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.A00;
                lottieAnimationView.A04();
                lottieAnimationView.setImageResource(0);
                return C0Es.A00;
            case 27:
                return this.A00;
            case 28:
                C51388OsG c51388OsG = (C51388OsG) this.A00;
                InterfaceC44634Kzt interfaceC44634Kzt = c51388OsG.A00;
                if (interfaceC44634Kzt != null) {
                    KPF kpf = (KPF) interfaceC44634Kzt;
                    C54037Qmk c54037Qmk = kpf.A00;
                    if (c54037Qmk != null) {
                        c54037Qmk.A05();
                    }
                    kpf.A00 = null;
                    kpf.A02 = null;
                }
                c51388OsG.A00 = null;
                return C0Es.A00;
            case 29:
                c2jg = (C2JG) this.A00;
                z = true;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 30:
                return new C37562Hsv((KAL) this.A00);
            case 31:
                Context contextA0A = AbstractC22353AkE.A0A(this.A00);
                KAL kal2 = new KAL();
                kal2.A02 = -1;
                kal2.A03 = AbstractC36437HSs.A08(contextA0A);
                kal = kal2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return kal;
            case 32:
                AbstractC37436Hqc abstractC37436Hqc = (AbstractC37436Hqc) this.A00;
                if (A00(abstractC37436Hqc).A02.A04) {
                    str = A00(abstractC37436Hqc).A02.A00;
                    z3 = true;
                    if (str == null) {
                        z3 = false;
                        str = "";
                    }
                }
                EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
                long jA03 = AbstractC165617oR.A03();
                C29Y c29y = C29X.A02;
                return new C42023Ju0(null, null, AbstractC22362AkN.A0Y(null, AbstractC165607oQ.A0s(C0RG.A0A, 0, AbstractC165627oS.A0E()), 0, AbstractC165627oS.A0G()), abstractC37436Hqc.A03(), null, C39672It0.A00, null, null, enumC40028Iys, str, null, null, C17700kr.A00, jA03, false, false, false, false, z3, false, false, false, true, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            default:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    return AbstractC22353AkE.A0t(this.A00);
                }
                throw AbstractC36439HSu.A0m(threadCurrentThread);
            case 34:
                return this.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 36:
                return AbstractC22360AkL.A0I(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Fragment fragment = (Fragment) this.A00;
                return new C42316K2v(AbstractC36438HSt.A0N(fragment), new Bundle(0), JHW.A00(fragment).A09(), JHW.A00(fragment).A01, A00(fragment).A00, A00(fragment).A01, C0RG.A00, A00(fragment).A04, A00(fragment).A05, true, A00(fragment).A09, A00(fragment).A06, false, A00(fragment).A02.A03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC36435HSq.A17(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C37465HrF c37465HrF2 = ((C39655Isj) this.A00).A03;
                if (c37465HrF2 == null) {
                    C24750yX.A0O("nuxViewModel");
                    throw C0RU.createAndThrow();
                }
                c37465HrF2.A0G(false);
                return AnonymousClass001.A0K();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c37465HrF = ((IM6) this.A00).A02;
                c37465HrF.A0G(true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c37465HrF = ((C38528IOv) this.A00).A01;
                c37465HrF.A0G(true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C38528IOv) this.A00).A01.A0E();
                return C0Es.A00;
            case 44:
                C37465HrF c37465HrF3 = ((C38528IOv) this.A00).A01;
                switch (c37465HrF3.A07.ordinal()) {
                    case 0:
                        int iOrdinal = ImagineSource.valueOf(c37465HrF3.A09).ordinal();
                        switch (iOrdinal) {
                            case 22:
                            case 26:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 34:
                            case 36:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            case 65:
                            case 66:
                            case 69:
                                enumC40032Iyw = EnumC40032Iyw.A0h;
                                break;
                            default:
                                enumC40032Iyw = EnumC40032Iyw.A2N;
                                break;
                        }
                        Application application2 = c37465HrF3.A00;
                        switch (iOrdinal) {
                            case 3:
                            case 27:
                                i4 = 2132026627;
                                break;
                            case 4:
                            case 17:
                            case 19:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 34:
                            case 36:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            case 65:
                            case 66:
                            case 69:
                                i4 = 2132026628;
                                break;
                            case 5:
                                i4 = 2132026629;
                                break;
                            case 6:
                            case 7:
                            case 23:
                            case 24:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                i4 = 2132026635;
                                break;
                            case 25:
                                i4 = 2132026638;
                                break;
                            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                i4 = 2132026630;
                                break;
                            default:
                                i4 = 2132026639;
                                break;
                        }
                        JZ5 jz5 = new JZ5(enumC40032Iyw, new JZ6(null, C18N.A0t(application2, i4), null), null);
                        switch (iOrdinal) {
                            case 0:
                            case 23:
                            case 24:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                enumC40032Iyw2 = EnumC40032Iyw.A0J;
                                break;
                            case 1:
                            case 4:
                            case 6:
                            case 7:
                            case 17:
                            case 19:
                            case 22:
                            case 26:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 34:
                            case 36:
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            case 65:
                            case 66:
                            case 69:
                                enumC40032Iyw2 = EnumC40032Iyw.A1Y;
                                break;
                            default:
                                enumC40032Iyw2 = EnumC40032Iyw.A0J;
                                break;
                        }
                        return new C41756Jn1(null, null, AbstractC16250gj.A1H(jz5, new JZ5(enumC40032Iyw2, new JZ6(null, C18N.A0t(application2, iOrdinal == 5 ? 2132026625 : 2132026636), null), null), new JZ5(EnumC40032Iyw.A07, A01(application2, c37465HrF3, 2132026637), null)), false);
                    case 1:
                        C24750yX.A0G(c37465HrF3.A02, 0);
                        EnumC40032Iyw enumC40032Iyw3 = EnumC40032Iyw.A0I;
                        Application application3 = c37465HrF3.A00;
                        return new C41756Jn1(null, null, AbstractC16250gj.A1H(new JZ5(enumC40032Iyw3, new JZ6(null, C18N.A0t(application3, 2132026697), null), new JZ6(null, C18N.A0t(application3, 2132026698), null)), new JZ5(EnumC40032Iyw.A2N, new JZ6(null, C18N.A0t(application3, 2132026699), null), new JZ6(null, C18N.A0t(application3, 2132026700), null)), new JZ5(EnumC40032Iyw.A07, new JZ6(null, C18N.A0t(application3, 2132026701), null), new JZ6(null, C18N.A0t(application3, 2132026702), null))), false);
                    case 2:
                    case 3:
                    case 6:
                        Integer numA00 = AbstractC41152Jd1.A00(c37465HrF3.A09);
                        boolean zA1W = C18O.A1W(numA00, C0RG.A0E);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        boolean zA04 = C42031JuB.A04(c37465HrF3.A02);
                        EnumC40032Iyw enumC40032Iyw4 = (zA04 || !c37465HrF3.A0H) ? EnumC40032Iyw.A1b : EnumC40032Iyw.A2N;
                        boolean z4 = c37465HrF3.A0H;
                        Application application4 = c37465HrF3.A00;
                        if (z4) {
                            strA0t = application4.getString(2132026656);
                        } else {
                            switch (numA00.intValue()) {
                                case 0:
                                case 1:
                                case 5:
                                    i2 = 2132026645;
                                    break;
                                case 2:
                                case 6:
                                case 12:
                                case 14:
                                case 17:
                                case 18:
                                default:
                                    i2 = 2132026659;
                                    break;
                                case 3:
                                    i2 = 2132026649;
                                    break;
                                case 4:
                                    i2 = 2132026650;
                                    break;
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 15:
                                case 16:
                                case 19:
                                    i2 = 2132026653;
                                    if (C42031JuB.A04(c37465HrF3.A02)) {
                                        i2 = 2132026654;
                                        break;
                                    }
                                    break;
                                case 11:
                                case 13:
                                    i2 = 2132026652;
                                    break;
                            }
                            strA0t = C18N.A0t(application4, i2);
                        }
                        C24750yX.A0F(strA0t);
                        arrayListA0t.add(new JZ5(enumC40032Iyw4, new JZ6(null, strA0t, null), null));
                        boolean z5 = c37465HrF3.A0F;
                        if (!z5 && !zA04) {
                            EnumC40032Iyw enumC40032Iyw5 = EnumC40032Iyw.A0J;
                            if (z4) {
                                jz6A012 = new JZ6(null, C18N.A0t(c37465HrF3.A00, 2132026655), null);
                            } else {
                                int iIntValue2 = numA00.intValue();
                                if (iIntValue2 == 1 || iIntValue2 == 5) {
                                    jz6A012 = A01(c37465HrF3.A00, c37465HrF3, 2132026658);
                                } else if (iIntValue2 == 0 || iIntValue2 == 7) {
                                    application = c37465HrF3.A00;
                                    i3 = 2132026646;
                                    jz6A012 = new JZ6(null, C18N.A0t(application, i3), null);
                                } else {
                                    if (iIntValue2 == 3) {
                                        application = c37465HrF3.A00;
                                        i3 = 2132026648;
                                    } else if (iIntValue2 == 13 || iIntValue2 == 11) {
                                        application = c37465HrF3.A00;
                                        i3 = 2132026655;
                                    }
                                    jz6A012 = new JZ6(null, C18N.A0t(application, i3), null);
                                }
                            }
                            arrayListA0t.add(new JZ5(enumC40032Iyw5, jz6A012, null));
                        }
                        if (!z4 && !zA04 && !zA1W) {
                            EnumC40032Iyw enumC40032Iyw6 = z5 ? EnumC40032Iyw.A1T : EnumC40032Iyw.A07;
                            int iIntValue3 = numA00.intValue();
                            Application application5 = c37465HrF3.A00;
                            switch (iIntValue3) {
                                case 0:
                                case 7:
                                    jz6A01 = A01(application5, c37465HrF3, 2132026647);
                                    break;
                                case 1:
                                case 5:
                                    jz6A01 = new JZ6(null, C18N.A0t(application5, 2132026660), null);
                                    break;
                                case 2:
                                case 6:
                                default:
                                    jz6A01 = A01(application5, c37465HrF3, 2132026647);
                                    break;
                                case 3:
                                    jz6A01 = A01(application5, c37465HrF3, 2132026661);
                                    break;
                                case 4:
                                    jz6A01 = new JZ6(null, C18N.A0t(application5, 2132026651), null);
                                    break;
                            }
                            arrayListA0t.add(new JZ5(enumC40032Iyw6, jz6A01, null));
                        }
                        List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                        if (z4) {
                            z2 = zA04 ? false : true;
                        }
                        return new C41756Jn1(null, null, listA0m, z2);
                    case 4:
                        EnumC40032Iyw enumC40032Iyw7 = EnumC40032Iyw.A2N;
                        Application application6 = c37465HrF3.A00;
                        return new C41756Jn1(null, null, AbstractC16250gj.A1H(new JZ5(enumC40032Iyw7, new JZ6(null, C18N.A0t(application6, 2132026626), null), null), new JZ5(EnumC40032Iyw.A0J, new JZ6(null, C18N.A0t(application6, 2132026634), null), null)), true);
                    case 5:
                        EnumC40032Iyw enumC40032Iyw8 = EnumC40032Iyw.A2N;
                        Application application7 = c37465HrF3.A00;
                        return new C41756Jn1(null, null, AbstractC16250gj.A1H(new JZ5(enumC40032Iyw8, new JZ6(null, C18N.A0t(application7, 2132026632), null), null), new JZ5(EnumC40032Iyw.A0J, new JZ6(null, C18N.A0t(application7, 2132026631), null), null), new JZ5(EnumC40032Iyw.A06, A01(application7, c37465HrF3, 2132026633), null)), true);
                    case 7:
                        return new C41756Jn1(null, null, C17700kr.A00, false);
                    case 8:
                        EnumC40032Iyw enumC40032Iyw9 = EnumC40032Iyw.A0I;
                        Application application8 = c37465HrF3.A00;
                        return new C41756Jn1(null, null, AbstractC16250gj.A1H(new JZ5(enumC40032Iyw9, new JZ6(null, C18N.A0t(application8, 2132026601), null), null), new JZ5(EnumC40032Iyw.A1V, new JZ6(null, C18N.A0t(application8, 2132026602), null), null)), false);
                    case 9:
                        Application application9 = c37465HrF3.A00;
                        return new C41756Jn1(null, new JZ6(null, AbstractC10760Rg.A0b(application9.getString(2132026829), application9.getString(2132026828), ' '), C24750yX.A07(A02(application9, c37465HrF3))), null, false);
                    case 10:
                        C24750yX.A0G(c37465HrF3.A02, 0);
                        Application application10 = c37465HrF3.A00;
                        return new C41756Jn1(new JZ6(null, AbstractC10760Rg.A0b("", application10.getString(2132026425), ' '), C24750yX.A07(A02(application10, c37465HrF3))), null, null, false);
                    case 11:
                        Application application11 = c37465HrF3.A00;
                        return new C41756Jn1(new JZ6(null, AbstractC10760Rg.A0b(application11.getString(2132019220), application11.getString(2132019221), ' '), C24750yX.A07(A02(application11, c37465HrF3))), null, null, false);
                    case 12:
                        Application application12 = c37465HrF3.A00;
                        return new C41756Jn1(new JZ6(EnumC40028Iys.A02, C18N.A0t(application12, 2132026793), C24750yX.A07(A02(application12, c37465HrF3))), null, null, false);
                    default:
                        throw C18N.A16();
                }
            case 45:
                Fragment fragment2 = (Fragment) this.A00;
                Context contextRequireContext = fragment2.requireContext();
                C41778JnO c41778JnO = new C41778JnO(EnumC40032Iyw.A0r, null, EnumC40033Iyx.A1T, null, EnumC40029Iyt.A1D, EnumC40030Iyu.A1T, EnumC40028Iys.A02, null, C0RG.A00, C43955Ko3.A00, 2132026375);
                String string = fragment2.getString(2132026584);
                C24750yX.A0C(string);
                C29Y c29y2 = C29X.A02;
                return new IOZ(new C42023Ju0(null, AbstractC22362AkN.A0K(C61682qx.A00(null, C0RG.A02, 1, AbstractC165627oS.A0H()), new KPS(contextRequireContext).DBW(EnumC40030Iyu.A1P), 0), null, c41778JnO, null, null, EnumC40029Iyt.A1C, EnumC40028Iys.A0p, string, null, null, 8388012, false, false, false, false, false), new KP2(fragment2, 1));
            case 46:
                ((C4AG) this.A00).AGF();
                return C0Es.A00;
            case 47:
                function0 = AbstractC36437HSs.A0v((C39423Ion) this.A00).A04.A0C;
                if (function0 != null) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C39423Ion c39423Ion = (C39423Ion) this.A00;
                C0K4 c0k4 = c39423Ion.A01;
                TaskViewModel taskViewModel = (TaskViewModel) c0k4.getValue();
                Context context = c39423Ion.getContext();
                if (context == null) {
                    i = 0;
                    c42023Ju0 = new C42023Ju0(null, null, null, null, null, null, null, null, "", null, null, 16777214, false, false, false, false, false);
                } else {
                    String strA0v = AbstractC22353AkE.A0v(context, C39671Isz.A00(c39423Ion).A07 ? 2132026746 : 2132026745);
                    String strA0t2 = C39671Isz.A00(c39423Ion).A05;
                    if (strA0t2 == null) {
                        strA0t2 = C18N.A0t(context, 2132026582);
                    }
                    String string2 = context.getString(2132026744);
                    Integer num4 = C39671Isz.A00(c39423Ion).A04;
                    EnumC40032Iyw enumC40032Iyw10 = C39671Isz.A00(c39423Ion).A01;
                    C43982KoZ c43982KoZA00 = C43982KoZ.A00(c39423Ion, 4);
                    EnumC40033Iyx enumC40033Iyx3 = EnumC40033Iyx.A2O;
                    C41778JnO c41778JnO2 = new C41778JnO(enumC40032Iyw10, null, enumC40033Iyx3, null, null, null, EnumC40028Iys.A02, string2, num4, c43982KoZA00, 2132026744);
                    Integer num5 = C0RG.A01;
                    EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A14;
                    TaskViewModel taskViewModel2 = (TaskViewModel) c0k4.getValue();
                    boolean z6 = C39671Isz.A00(c39423Ion).A07;
                    boolean z7 = true;
                    boolean z8 = false;
                    C0WC c0wc = taskViewModel2.A06;
                    if (!z6 || (num = ((HT5) c0wc.getValue()).A07) == null) {
                        C40945JZa c40945JZaA00 = HT5.A00(c0wc);
                        if (c40945JZaA00 != null) {
                            if (c40945JZaA00.A04.length() <= 0) {
                                z7 = false;
                            }
                            z8 = z7;
                        }
                        C36488HVg c36488HVg = new C36488HVg(c39423Ion, 12);
                        if (z8) {
                            enumC40033Iyx3 = EnumC40033Iyx.A1G;
                            enumC40033Iyx = enumC40033Iyx3;
                        } else {
                            enumC40033Iyx = EnumC40033Iyx.A2G;
                        }
                        i = 0;
                        c42023Ju0 = new C42023Ju0(null, null, null, EnumC39955Ixc.A02, c41778JnO2, C39671Isz.A00(c39423Ion).A02, null, null, EnumC40028Iys.A0F, strA0t2, null, null, C24750yX.A07(new C41775JnL(null, enumC40033Iyx3, enumC40033Iyx, enumC40028Iys2, strA0v, num5, strA0v, c36488HVg, z8)), AbstractC165627oS.A0H(), false, C39671Isz.A00(c39423Ion).A0A, false, true, true, false, false, false, true, false);
                    } else {
                        int iIntValue4 = num.intValue();
                        C40945JZa c40945JZaA002 = HT5.A00(c0wc);
                        if (c40945JZaA002 == null || c40945JZaA002.equals(TaskViewModel.A01(taskViewModel2, iIntValue4))) {
                        }
                        z8 = z7;
                        C36488HVg c36488HVg2 = new C36488HVg(c39423Ion, 12);
                        if (z8) {
                        }
                        i = 0;
                        c42023Ju0 = new C42023Ju0(null, null, null, EnumC39955Ixc.A02, c41778JnO2, C39671Isz.A00(c39423Ion).A02, null, null, EnumC40028Iys.A0F, strA0t2, null, null, C24750yX.A07(new C41775JnL(null, enumC40033Iyx3, enumC40033Iyx, enumC40028Iys2, strA0v, num5, strA0v, c36488HVg2, z8)), AbstractC165627oS.A0H(), false, C39671Isz.A00(c39423Ion).A0A, false, true, true, false, false, false, true, false);
                    }
                }
                IOZ ioz = new IOZ(c42023Ju0, new KP2(c39423Ion, 2));
                boolean z9 = C39671Isz.A00(c39423Ion).A07;
                C43982KoZ c43982KoZA002 = C43982KoZ.A00(c39423Ion, 6);
                C43982KoZ c43982KoZA003 = C43982KoZ.A00(c39423Ion, 7);
                boolean z10 = C39671Isz.A00(c39423Ion).A08;
                C29Y c29y3 = C29X.A02;
                AbstractC22357AkI.A1T(taskViewModel, c29y3, 7);
                IR1 ir1 = new IR1();
                ir1.A02 = taskViewModel;
                ir1.A01 = ioz;
                ir1.A05 = z9;
                ir1.A03 = c43982KoZA002;
                ir1.A04 = c43982KoZA003;
                ir1.A06 = z10;
                ir1.A00 = c29y3;
                C$StoreFenceHelper.DUMMY_VOLATILE = i;
                return ir1;
            case 49:
                C39423Ion.A01((C39423Ion) this.A00).A00(null);
                return C0Es.A00;
        }
    }
}
