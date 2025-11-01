package p000X;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.p002ui.unit.Constraints;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.widgets.AnimatableView;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.creation.model.StoryPromptMetadata;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Had */
/* loaded from: classes8.dex */
public final class C36628Had extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2163$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36628Had(Object obj, int i) {
        super(2);
        this.f2163$t = i;
        this.A00 = obj;
    }

    public static C36628Had A00(Object obj, int i) {
        return new C36628Had(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C03R A01(long j, long j2) {
        EnumC39778Iul enumC39778Iul;
        float fA00 = Constraints.A00(j2);
        JYC jyc = (JYC) this.A00;
        JP4 jp4 = new JP4();
        EnumC39778Iul enumC39778Iul2 = EnumC39778Iul.A03;
        Float fValueOf = Float.valueOf(fA00);
        Map map = jp4.A00;
        map.put(enumC39778Iul2, fValueOf);
        int iA07 = AbstractC36437HSs.A07(j);
        float f = iA07;
        float f2 = fA00 / 2.0f;
        if (f > f2 && !jyc.A04) {
            map.put(EnumC39778Iul.A04, Float.valueOf(f2));
        }
        if (iA07 != 0) {
            map.put(EnumC39778Iul.A02, Float.valueOf(Math.max(0.0f, fA00 - f)));
        }
        JBB jbb = new JBB();
        jbb.A00 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iOrdinal = ((EnumC39778Iul) jyc.A03.A08.getValue()).ordinal();
        if (iOrdinal == 0) {
            enumC39778Iul = enumC39778Iul2;
        } else {
            if (iOrdinal != 2 && iOrdinal != 1) {
                throw C18N.A16();
            }
            enumC39778Iul = EnumC39778Iul.A04;
            if (!jbb.A00.containsKey(enumC39778Iul)) {
                enumC39778Iul = EnumC39778Iul.A02;
                if (!jbb.A00.containsKey(enumC39778Iul)) {
                }
            }
        }
        return C18N.A17(jbb, enumC39778Iul);
    }

    private final void A02(ImagineGeneratedMedia imagineGeneratedMedia, int i) {
        C24750yX.A0G(imagineGeneratedMedia, 0);
        EnumC40013Iyc enumC40013Iyc = imagineGeneratedMedia.A01;
        Function1 function1 = ((IQX) this.A00).A09;
        String str = imagineGeneratedMedia.A0B;
        String str2 = imagineGeneratedMedia.A0C;
        String str3 = imagineGeneratedMedia.A0A;
        KMH kmh = new KMH();
        kmh.A01 = enumC40013Iyc;
        kmh.A00 = i;
        kmh.A03 = str;
        kmh.A04 = str2;
        kmh.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(kmh);
    }

    private final void A03(SpotlightItem spotlightItem, int i) {
        C24750yX.A0G(spotlightItem, 0);
        ImagineSuggestion imagineSuggestion = (ImagineSuggestion) AbstractC12100Xa.A0U(spotlightItem.A02);
        Function1 function1 = ((C38482INb) this.A00).A04;
        boolean zA1W = C18O.A1W(imagineSuggestion.A03, EnumC39849Ivu.A0B);
        C42785KLi c42785KLi = new C42785KLi();
        c42785KLi.A01 = zA1W;
        c42785KLi.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c42785KLi);
    }

    private final void A04(SpotlightItem spotlightItem, int i) {
        C24750yX.A0G(spotlightItem, 0);
        ImagineSuggestion imagineSuggestion = (ImagineSuggestion) AbstractC12100Xa.A0U(spotlightItem.A02);
        Function1 function1 = ((C38544IPl) this.A00).A04;
        EnumC39849Ivu enumC39849Ivu = imagineSuggestion.A03;
        boolean zA1W = C18O.A1W(enumC39849Ivu, EnumC39849Ivu.A0B);
        boolean z = imagineSuggestion.A0D;
        String strValueOf = String.valueOf(imagineSuggestion.A09);
        C18P.A1K(enumC39849Ivu, strValueOf);
        KMG kmg = new KMG();
        kmg.A03 = zA1W;
        kmg.A00 = i;
        kmg.A04 = z;
        kmg.A01 = enumC39849Ivu;
        kmg.A02 = strValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(kmg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0242 A[PHI: r24
      0x0242: PHI (r24v5 boolean) = (r24v3 boolean), (r24v6 boolean) binds: [B:501:0x0196, B:499:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x028b A[PHI: r1
      0x028b: PHI (r1v198 X.Jn8) = (r1v197 X.Jn8), (r1v200 X.Jn8) binds: [B:577:0x0287, B:486:0x0150] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:819:0x0aeb  */
    /* JADX WARN: Removed duplicated region for block: B:864:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:874:0x0d20  */
    /* JADX WARN: Type inference failed for: r3v51, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v33, types: [X.Ioo] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Integer numValueOf;
        C195989Lt c195989Lt;
        Integer num;
        Function0 c187658sI;
        AbstractC36593Ha4 abstractC36593Ha4;
        boolean z;
        C29X c29xA0N;
        ValueAnimator valueAnimator;
        Function1 function1;
        Object kmj;
        Object value;
        C41772JnI c41772JnIA00;
        Object value2;
        C41772JnI c41772JnIA002;
        Object value3;
        JZX jzx;
        String str;
        C0WC c0wc;
        Object c39513IqG;
        FeedbackMedia feedbackMedia;
        String str2;
        C39504Iq7 c39504Iq7;
        C41754Jmz c41754Jmz;
        ImagineGeneratedMedia imagineGeneratedMedia;
        C39504Iq7 c39504Iq72;
        C41754Jmz c41754Jmz2;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        AbstractC40109J0y abstractC40109J0y;
        Function0 function0;
        C41763Jn8 c41763Jn8;
        ImagineGeneratedMedia imagineGeneratedMedia3;
        ImagineError imagineError;
        String str3;
        boolean z2;
        C37453Hqx c37453Hqx;
        ImagineError.Unknown unknown;
        boolean z3;
        Integer num2;
        List list;
        Object value4;
        boolean z4;
        ImagineGeneratedMedia imagineGeneratedMedia4;
        ImagineGeneratedMedia imagineGeneratedMedia5;
        Object value5;
        C39647Isb c39647Isb;
        Object value6;
        C41772JnI c41772JnIA003;
        C39458IpM c39458IpM;
        switch (this.f2163$t) {
            case 0:
                C9HW c9hw = (C9HW) obj2;
                C24750yX.A0G(c9hw, 1);
                Long l = c9hw.A03;
                if (l != null) {
                    int iLongValue = (int) l.longValue();
                    numValueOf = Integer.valueOf(iLongValue);
                    if (numValueOf != null && iLongValue == 0) {
                        c195989Lt = (C195989Lt) this.A00;
                        num = c195989Lt.A05 ? C0RG.A00 : C0RG.A01;
                    }
                    return c9hw.A02 != C0RG.A00 ? new C9N8(c195989Lt.A02, c195989Lt.A03, c9hw, num) : new C9NR(c195989Lt.A01, c195989Lt.A02, c195989Lt.A03, c9hw, num);
                }
                numValueOf = null;
                c195989Lt = (C195989Lt) this.A00;
                List list2 = c195989Lt.A04;
                C24750yX.A0G(list2, 0);
                num = (numValueOf == null || numValueOf.intValue() != AnonymousClass001.A05(list2)) ? C0RG.A0C : C0RG.A0N;
                if (c9hw.A02 != C0RG.A00) {
                }
                break;
            case 1:
                C38990Ie3 c38990Ie3 = (C38990Ie3) obj2;
                C24750yX.A0G(c38990Ie3, 1);
                Path path = ((C196669Ol) this.A00).A00;
                if (path != null) {
                    c38990Ie3.A00 = path;
                    c38990Ie3.invalidate();
                }
                c187658sI = new C187658sI(c38990Ie3, 18);
                return new C2K7(c187658sI);
            case 2:
                AbstractC36482HUz abstractC36482HUzA0o = AbstractC36437HSs.A0o(obj2);
                C38597IRo c38597IRo = (C38597IRo) this.A00;
                abstractC36482HUzA0o.A0T(c38597IRo.A00, c38597IRo.A01, c38597IRo.A02, c38597IRo.A03, c38597IRo.A04, c38597IRo.A05, c38597IRo.A06);
                c187658sI = new C187658sI(abstractC36482HUzA0o, 31);
                return new C2K7(c187658sI);
            case 3:
                C36645Hau c36645Hau = (C36645Hau) this.A00;
                List list3 = c36645Hau.A03;
                if (list3 != null && (abstractC36593Ha4 = c36645Hau.A02) != null && !list3.isEmpty()) {
                    C36638Han c36638Han = abstractC36593Ha4.A00;
                    synchronized (c36638Han) {
                        c36638Han.A00.removeAll(list3);
                    }
                }
                c187658sI = C36718Hc6.A00;
                return new C2K7(c187658sI);
            case 4:
                Object objPut = ((C43208Kaq) this.A00).put(obj, obj2);
                if (objPut == null) {
                    throw AnonymousClass001.A0O();
                }
                return objPut;
            case 5:
                return A01(((TGM) obj).A00, ((Constraints) obj2).A00);
            case 6:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if ((AnonymousClass001.A01(obj2) & 3) == 2 && interfaceC10960Sg.BEM()) {
                    interfaceC10960Sg.DB8();
                } else {
                    C58641TaE c58641TaE = UCC.A00;
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (objA0G == C10950Sf.A00) {
                        objA0G = U3N.A00;
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    UCC uccA00 = AbstractC58484TIv.A00(c58641TaE, (Function1) objA0G, false);
                    U7V u7v = (U7V) this.A00;
                    InterfaceC60140UAg interfaceC60140UAgA01 = AbstractC58569TUj.A01(C58514TKj.A0C, false);
                    int iA00 = C18O.A00(c11000Sk.A03);
                    UE0 ue0A09 = C11000Sk.A09(c11000Sk);
                    UCC uccA01 = TNd.A01(interfaceC10960Sg, uccA00);
                    Function0 function02 = C58513TKi.A00;
                    if (c11000Sk.A06 == null) {
                        AbstractC57372SmC.A00();
                        throw C0RU.createAndThrow();
                    }
                    interfaceC10960Sg.DCi();
                    if (c11000Sk.A0W) {
                        interfaceC10960Sg.ALC(function02);
                    } else {
                        interfaceC10960Sg.DK3();
                    }
                    TNb.A02(interfaceC10960Sg, interfaceC60140UAgA01, C58513TKi.A02);
                    TNb.A02(interfaceC10960Sg, ue0A09, C58513TKi.A04);
                    Function2 function2 = C58513TKi.A01;
                    if (c11000Sk.A0W || !C24750yX.areEqual(C11000Sk.A0G(c11000Sk), Integer.valueOf(iA00))) {
                        Integer numValueOf2 = Integer.valueOf(iA00);
                        C11000Sk.A0n(c11000Sk, numValueOf2);
                        interfaceC10960Sg.A8r(numValueOf2, function2);
                    }
                    TNb.A02(interfaceC10960Sg, uccA01, C58513TKi.A03);
                    ((Function2) u7v.getValue()).invoke(interfaceC10960Sg, 0);
                    interfaceC10960Sg.ARP();
                }
                return C0Es.A00;
            case 7:
                AnimatableView animatableView = (AnimatableView) obj2;
                C24750yX.A0G(animatableView, 1);
                Drawable drawable = animatableView.getDrawable();
                if (drawable instanceof TransitionDrawable) {
                    Drawable drawable2 = ((LayerDrawable) drawable).getDrawable(1);
                    C24750yX.A0F(drawable2);
                    JBL.A00(null, drawable2, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight()).isRecycled();
                }
                animatableView.A01(((C25269BtP) this.A00).A00);
                animatableView.A00();
                c187658sI = C43748KkW.A00(animatableView, 24);
                return new C2K7(c187658sI);
            case 8:
                C37460Hr5 c37460Hr5 = (C37460Hr5) ((C39649Isd) this.A00).A01.getValue();
                function1 = c37460Hr5.A02.A06;
                kmj = ((J9I) c37460Hr5.A0A.getValue()).A00;
                function1.invoke(kmj);
                return C0Es.A00;
            case 9:
                String str4 = (String) obj;
                AbstractC22352AkD.A1P(obj2);
                C24750yX.A0G(str4, 0);
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                InterfaceC22272Ais.A00.A00(abstractC37438Hqe.requireContext(), abstractC37438Hqe.A09(), C0RG.A01, C0RG.A1O, str4);
                return C0Es.A00;
            case 10:
                InterfaceC44563Kyj interfaceC44563Kyj = AbstractC41134Jcj.A00((Fragment) this.A00).A00;
                if (interfaceC44563Kyj != null) {
                    interfaceC44563Kyj.BPj();
                }
                return C0Es.A00;
            case 11:
                InterfaceC44563Kyj interfaceC44563Kyj2 = AbstractC41134Jcj.A00((Fragment) this.A00).A00;
                if (interfaceC44563Kyj2 != null) {
                    interfaceC44563Kyj2.BPk();
                }
                return C0Es.A00;
            case 12:
            case 15:
            case 17:
            default:
                int iA01 = AnonymousClass001.A01(obj);
                C37448Hqp c37448Hqp = ((IO4) this.A00).A07;
                if (iA01 >= 0) {
                    C0WC c0wc2 = c37448Hqp.A04;
                    do {
                        value6 = c0wc2.getValue();
                        C41772JnI c41772JnI = (C41772JnI) value6;
                        EnumC39956Ixd enumC39956Ixd = c41772JnI.A04;
                        InterfaceC60216UDy interfaceC60216UDy = c41772JnI.A07;
                        InterfaceC60216UDy interfaceC60216UDy2 = c41772JnI.A06;
                        int i = c41772JnI.A02;
                        boolean z5 = c41772JnI.A08;
                        int i2 = c41772JnI.A00;
                        String str5 = c41772JnI.A05;
                        int i3 = c41772JnI.A01;
                        C24750yX.A0G(enumC39956Ixd, 0);
                        C18P.A1I(interfaceC60216UDy, interfaceC60216UDy2);
                        c41772JnIA003 = C41772JnI.A00(enumC39956Ixd, interfaceC60216UDy, interfaceC60216UDy2, iA01, i);
                        c41772JnIA003.A08 = z5;
                        c41772JnIA003.A00 = i2;
                        c41772JnIA003.A05 = str5;
                        c41772JnIA003.A01 = i3;
                    } while (!AbstractC36436HSr.A1Z(value6, c41772JnIA003, c0wc2));
                    if (c37448Hqp.A02.A04 == EnumC39808IvF.A02 && (c39458IpM = (C39458IpM) AbstractC12100Xa.A0a(((C41772JnI) c37448Hqp.A05.getValue()).A07, iA01)) != null) {
                        C37448Hqp.A00(c37448Hqp, c39458IpM.A03, null, false);
                    }
                }
                return C0Es.A00;
            case 13:
                int iA012 = AnonymousClass001.A01(obj);
                int iA013 = AnonymousClass001.A01(obj2);
                C37448Hqp c37448Hqp2 = ((IO4) this.A00).A07;
                if (iA012 >= 0) {
                    C0WC c0wc3 = c37448Hqp2.A04;
                    do {
                        value = c0wc3.getValue();
                        C41772JnI c41772JnI2 = (C41772JnI) value;
                        EnumC39956Ixd enumC39956Ixd2 = c41772JnI2.A04;
                        InterfaceC60216UDy interfaceC60216UDy3 = c41772JnI2.A07;
                        InterfaceC60216UDy interfaceC60216UDy4 = c41772JnI2.A06;
                        int i4 = c41772JnI2.A03;
                        int i5 = c41772JnI2.A02;
                        boolean z6 = c41772JnI2.A08;
                        String str6 = c41772JnI2.A05;
                        AbstractC93764aE.A13(enumC39956Ixd2, interfaceC60216UDy3, interfaceC60216UDy4);
                        c41772JnIA00 = C41772JnI.A00(enumC39956Ixd2, interfaceC60216UDy3, interfaceC60216UDy4, i4, i5);
                        c41772JnIA00.A08 = z6;
                        c41772JnIA00.A00 = iA012;
                        c41772JnIA00.A05 = str6;
                        c41772JnIA00.A01 = iA013;
                    } while (!AbstractC36436HSr.A1Z(value, c41772JnIA00, c0wc3));
                }
                return C0Es.A00;
            case 14:
                JSK jsk = (JSK) obj;
                C24750yX.A0G(jsk, 0);
                ((IO4) this.A00).A0D.invoke(jsk.A00, obj2, null);
                return C0Es.A00;
            case 16:
                String str7 = (String) obj;
                int iA014 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(str7, 0);
                C0WC c0wc4 = ((IO4) this.A00).A07.A04;
                do {
                    value2 = c0wc4.getValue();
                    C41772JnI c41772JnI3 = (C41772JnI) value2;
                    EnumC39956Ixd enumC39956Ixd3 = c41772JnI3.A04;
                    InterfaceC60216UDy interfaceC60216UDy5 = c41772JnI3.A07;
                    InterfaceC60216UDy interfaceC60216UDy6 = c41772JnI3.A06;
                    int i6 = c41772JnI3.A03;
                    int i7 = c41772JnI3.A02;
                    boolean z7 = c41772JnI3.A08;
                    int i8 = c41772JnI3.A00;
                    C24750yX.A0G(enumC39956Ixd3, 0);
                    C18P.A1I(interfaceC60216UDy5, interfaceC60216UDy6);
                    c41772JnIA002 = C41772JnI.A00(enumC39956Ixd3, interfaceC60216UDy5, interfaceC60216UDy6, i6, i7);
                    c41772JnIA002.A08 = z7;
                    c41772JnIA002.A00 = i8;
                    c41772JnIA002.A05 = str7;
                    c41772JnIA002.A01 = iA014;
                } while (!AbstractC36436HSr.A1Z(value2, c41772JnIA002, c0wc4));
                return C0Es.A00;
            case 18:
                int iA015 = AnonymousClass001.A01(obj);
                C37445Hqm c37445Hqm = ((IN6) this.A00).A03;
                if (iA015 >= 0) {
                    C0WC c0wc5 = c37445Hqm.A04;
                    do {
                        value3 = c0wc5.getValue();
                        JZX jzx2 = (JZX) value3;
                        EnumC39956Ixd enumC39956Ixd4 = jzx2.A02;
                        InterfaceC60216UDy interfaceC60216UDy7 = jzx2.A04;
                        InterfaceC60216UDy interfaceC60216UDy8 = jzx2.A03;
                        boolean z8 = jzx2.A05;
                        C29X c29x = jzx2.A01;
                        AbstractC93764aE.A13(enumC39956Ixd4, interfaceC60216UDy7, interfaceC60216UDy8);
                        C24750yX.A0G(c29x, 5);
                        jzx = new JZX();
                        jzx.A02 = enumC39956Ixd4;
                        jzx.A04 = interfaceC60216UDy7;
                        jzx.A03 = interfaceC60216UDy8;
                        jzx.A00 = iA015;
                        jzx.A05 = z8;
                        jzx.A01 = c29x;
                    } while (!AbstractC36436HSr.A1Z(value3, jzx, c0wc5));
                    C39458IpM c39458IpM2 = (C39458IpM) AbstractC12100Xa.A0a(((JZX) c37445Hqm.A05.getValue()).A04, iA015);
                    if (c39458IpM2 != null) {
                        AbstractC42681u7.A02(null, null, new C29022Dlk(c37445Hqm, c39458IpM2.A03, (String) null, (InterfaceC09350Kg) null, 10), ViewModelKt.getViewModelScope(c37445Hqm), 3);
                    }
                }
                return C0Es.A00;
            case 19:
                C39457IpL c39457IpL = (C39457IpL) obj2;
                C24750yX.A0G(c39457IpL, 1);
                C38556IPx c38556IPx = (C38556IPx) this.A00;
                Function1 function12 = c38556IPx.A04;
                Function1 function13 = c38556IPx.A05;
                C29Y c29y = C29X.A02;
                return new IPU(C61682qx.A00(null, C0RG.A06, 0, AbstractC165627oS.A0B()), c38556IPx.A02, c39457IpL, function12, function13);
            case 20:
                C81583qW c81583qW = (C81583qW) obj;
                long j = ((C49502Gb) obj2).A00;
                C24750yX.A0G(c81583qW, 0);
                float fA00 = AbstractC22358AkJ.A00(c81583qW, new C29105DnE(c81583qW, j, 12), AnonymousClass001.A1Z(C49502Gb.A00(j)));
                float fA002 = AbstractC22358AkJ.A00(c81583qW, new C43361Ke9(fA00, 0), new Object[]{Float.valueOf(fA00)});
                C38437ILi c38437ILi = (C38437ILi) this.A00;
                List list4 = c38437ILi.A01;
                float fA003 = AbstractC22358AkJ.A00(c81583qW, new C43371KeJ(c81583qW, c38437ILi, fA002, j), new Object[]{list4});
                Drawable drawable3 = AbstractC40525JHs.A00(C0RG.A0Y).A00;
                C29Y c29y2 = C29X.A02;
                C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 100.0f, 0);
                Integer num3 = C0RG.A00;
                C29X c29xA002 = C61672qw.A00(c29xA00, num3, 100.0f, 0);
                C41681s6 c41681s6AgU = c81583qW.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                long jA0E = AbstractC165627oS.A0E();
                C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(AbstractC165627oS.A0F()), AbstractC22352AkD.A0f(jA0E), AbstractC22352AkD.A0f(jA0E));
                C29X c29xA0O = AbstractC165637oT.A0O(null, num3, fA003, 0);
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s6 = c2h4A0V.A00;
                AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z9 = anonymousClass050.A0Y;
                AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
                AnonymousClass655.A02(anonymousClass655A0Y, list4, C43881Kmr.A00, new C43996Kor(drawable3, c38437ILi, fA00, fA002));
                return AbstractC165607oQ.A0Z(new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA0O, null, AnonymousClass657.A07(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z9), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6AgU, c2h4A0V, c29xA002);
            case 21:
                C40977Ja7 c40977Ja7 = (C40977Ja7) obj;
                return C38580IQw.A05((C38580IQw) this.A00, c40977Ja7, AbstractC22360AkL.A1a(obj2, c40977Ja7));
            case 22:
                C81583qW c81583qW2 = (C81583qW) obj;
                long j2 = ((C49502Gb) obj2).A00;
                C24750yX.A0G(c81583qW2, 0);
                C38467IMm c38467IMm = (C38467IMm) this.A00;
                C41780JnQ c41780JnQ = c38467IMm.A02;
                Function1 function14 = c38467IMm.A04;
                C1GB c1gb = (C1GB) function14.invoke(true);
                DisplayMetrics displayMetricsA08 = C18O.A08(C41681s6.A00(c81583qW2.A06));
                C24750yX.A0C(displayMetricsA08);
                int i9 = displayMetricsA08.widthPixels;
                int i10 = displayMetricsA08.heightPixels;
                C44301x5 c44301x5 = new C44301x5();
                c44301x5.A01 = i9;
                c44301x5.A00 = i10;
                C40348JAr c40348JAr = c38467IMm.A03;
                String strA08 = AbstractC480029j.A08(c81583qW2, 2132026779);
                float fA02 = AbstractC42038JuL.A02(c81583qW2, EnumC40030Iyu.A11);
                Float f = c40348JAr.A05;
                float fFloatValue = f != null ? f.floatValue() : 0.0f;
                InterfaceC44188KsW interfaceC44188KsW = c40348JAr.A01;
                boolean z10 = c40348JAr.A06;
                Boolean boolValueOf = Boolean.valueOf(z10);
                boolean z11 = c40348JAr.A08;
                Boolean boolValueOf2 = Boolean.valueOf(z11);
                EnumC40033Iyx enumC40033Iyx = c40348JAr.A03;
                EnumC40028Iys enumC40028Iys = c40348JAr.A04;
                String str8 = c41780JnQ.A04;
                long j3 = c40348JAr.A00;
                C2H6 c2h6A0f = AbstractC22352AkD.A0f(j3);
                Float fValueOf = Float.valueOf(fA02);
                Float fValueOf2 = Float.valueOf(fFloatValue);
                C49502Gb c49502Gb = new C49502Gb(j2);
                InterfaceC44640Kzz interfaceC44640Kzz = c38467IMm.A01;
                C03R c03r = (C03R) C2J4.A00(c81583qW2, new C43396Kei(c1gb, c44301x5, c81583qW2, c38467IMm, strA08, fA02, fFloatValue, j2), new Object[]{strA08, interfaceC44188KsW, boolValueOf, boolValueOf2, enumC40033Iyx, enumC40028Iys, str8, c2h6A0f, false, fValueOf, fValueOf2, c44301x5, c49502Gb, c1gb, interfaceC44640Kzz});
                C2JG c2jgA00 = C2JB.A00(c81583qW2, new C43749KkX(c38467IMm, 8));
                if (z10 || AbstractC165627oS.A1Y(c2jgA00) || c03r == null) {
                    z = false;
                } else {
                    z = true;
                    if (!AnonymousClass001.A1U(c03r.first)) {
                    }
                }
                C2JI.A00(c81583qW2, new C22430AlU(29, c38467IMm, z), new Object[]{c03r != null ? c03r.first : null, c03r != null ? c03r.second : null, interfaceC44640Kzz});
                C41681s6 c41681s6AgU2 = c81583qW2.AgU();
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
                if (c03r == null || !z) {
                    c29xA0N = C29X.A02;
                } else {
                    C29Y c29y3 = C29X.A02;
                    long j4 = ((C2H6) c03r.second).A00;
                    Integer num4 = C0RG.A0C;
                    c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num4, 0, j4), num4, true, 2);
                }
                C41681s6 c41681s62 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                if (c03r == null || !z) {
                    c2h4A0V3.A00(c1gb);
                    if (z) {
                    }
                    AbstractC22354AkF.A1J(c41681s62, c2h4A0V3, c2h4A0V2, c29xA0N);
                    if (c03r != null && z) {
                        c2h4A0V2.A00(AbstractC40483JGc.A00(c2h4A0V2, c2jgA00, interfaceC44640Kzz, enumC40033Iyx, enumC40028Iys, strA08, str8, fA02, fFloatValue, z11));
                    }
                    return C2H5.A03(c41681s6AgU2, c2h4A0V2);
                }
                c2h4A0V3.A00((C1GB) function14.invoke(false));
                if (c40348JAr.A07) {
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{AbstractC42038JuL.A03(c2h4A0V3, c40348JAr.A02, str8), 0});
                    C29X c29xA0i = AbstractC36438HSt.A0i(AbstractC165637oT.A0I(AbstractC22361AkM.A0L(null, 1), 0.0d, 1), 0, j3);
                    Integer num5 = C0RG.A00;
                    AbstractC22355AkG.A1K(c2h4A0V3.A00, c2h4A0V3, AbstractC165637oT.A0N(c29xA0i, AbstractC22355AkG.A0f(num5, 0), num5, gradientDrawable, 2));
                }
                AbstractC22354AkF.A1J(c41681s62, c2h4A0V3, c2h4A0V2, c29xA0N);
                if (c03r != null) {
                    c2h4A0V2.A00(AbstractC40483JGc.A00(c2h4A0V2, c2jgA00, interfaceC44640Kzz, enumC40033Iyx, enumC40028Iys, strA08, str8, fA02, fFloatValue, z11));
                }
                return C2H5.A03(c41681s6AgU2, c2h4A0V2);
            case 23:
                C39626IsG c39626IsG = (C39626IsG) this.A00;
                ((CanvasCreationViewModel) c39626IsG.A02.getValue()).A07(C18P.A1Z(c39626IsG.A01));
                return C0Es.A00;
            case 24:
                C41681s6 c41681s63 = (C41681s6) obj;
                C41744Jmp c41744Jmp = (C41744Jmp) obj2;
                boolean zA0U = C24750yX.A0U(c41681s63, c41744Jmp);
                Object obj3 = this.A00;
                C43750KkY c43750KkYA00 = C43750KkY.A00(obj3, 4);
                C43750KkY c43750KkYA002 = C43750KkY.A00(obj3, 5);
                InterfaceC89364Et interfaceC89364Et = c41744Jmp.A00.A00;
                if (interfaceC89364Et != null && interfaceC89364Et.B19() != null) {
                    JHT.A00(c41681s63, c41744Jmp, C43698Kjg.A00, C43987Koe.A00(c43750KkYA00, c43750KkYA002, 9), 0.0f, zA0U ? 1 : 0, zA0U ? 1 : 0, 8388659, zA0U);
                }
                return C0Es.A00;
            case 25:
                EnumC39840Ivl enumC39840Ivl = (EnumC39840Ivl) obj;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj2;
                C24750yX.A0G(enumC39840Ivl, 0);
                C37455Hqz c37455Hqz = ((C39656Isk) this.A00).A0A;
                String str9 = null;
                if (c37455Hqz == null) {
                    str2 = "viewModel";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (feedbackSuggestionPreviewState == null || (feedbackMedia = feedbackSuggestionPreviewState.A00) == null) {
                    str = null;
                    if (feedbackSuggestionPreviewState != null) {
                    }
                    C41805Jnw c41805Jnw = c37455Hqz.A05;
                    EnumC40067Izh enumC40067Izh = EnumC40067Izh.CREATE;
                    C41803Jns c41803Jns = c41805Jnw.A02;
                    ImagineCreateParams imagineCreateParams = c41805Jnw.A01;
                    c41803Jns.A06(enumC40067Izh, TIM.A00(imagineCreateParams.A06), imagineCreateParams.A0L);
                    C37455Hqz.A0A(c37455Hqz, enumC39840Ivl, str, str9);
                    c0wc = c37455Hqz.A0T;
                    c39513IqG = C41726JmX.A00;
                    c0wc.D60(c39513IqG);
                    return C0Es.A00;
                }
                str = feedbackMedia.A03;
                FeedbackMedia feedbackMedia2 = feedbackSuggestionPreviewState.A00;
                if (feedbackMedia2 != null) {
                    str9 = feedbackMedia2.A04;
                }
                C41805Jnw c41805Jnw2 = c37455Hqz.A05;
                EnumC40067Izh enumC40067Izh2 = EnumC40067Izh.CREATE;
                C41803Jns c41803Jns2 = c41805Jnw2.A02;
                ImagineCreateParams imagineCreateParams2 = c41805Jnw2.A01;
                c41803Jns2.A06(enumC40067Izh2, TIM.A00(imagineCreateParams2.A06), imagineCreateParams2.A0L);
                C37455Hqz.A0A(c37455Hqz, enumC39840Ivl, str, str9);
                c0wc = c37455Hqz.A0T;
                c39513IqG = C41726JmX.A00;
                c0wc.D60(c39513IqG);
                return C0Es.A00;
            case 26:
                A03((SpotlightItem) obj, AnonymousClass001.A01(obj2));
                return C0Es.A00;
            case 27:
                A02((ImagineGeneratedMedia) obj, AnonymousClass001.A01(obj2));
                return C0Es.A00;
            case 28:
                C24750yX.A0G(obj, 0);
                ((IP7) this.A00).A01.invoke(obj, obj2);
                return C0Es.A00;
            case 29:
                JWN jwn = (JWN) obj;
                Bitmap bitmap = (Bitmap) obj2;
                C24750yX.A0I(jwn, bitmap);
                if ((jwn instanceof C39504Iq7) && (c39504Iq7 = (C39504Iq7) jwn) != null && (c41754Jmz = c39504Iq7.A01) != null && (imagineGeneratedMedia = c41754Jmz.A01) != null) {
                    String str10 = imagineGeneratedMedia.A08;
                    function1 = ((IQT) this.A00).A07;
                    kmj = new KMJ(str10, bitmap);
                    function1.invoke(kmj);
                }
                return C0Es.A00;
            case 30:
                JWN jwn2 = (JWN) obj;
                C24750yX.A0I(jwn2, obj2);
                String str11 = null;
                if ((jwn2 instanceof C39504Iq7) && (c39504Iq72 = (C39504Iq7) jwn2) != null && (c41754Jmz2 = c39504Iq72.A01) != null && (imagineGeneratedMedia2 = c41754Jmz2.A01) != null) {
                    str11 = imagineGeneratedMedia2.A08;
                }
                C37457Hr2 c37457Hr2 = ((C38424IKv) this.A00).A01;
                if (str11 != null) {
                    c37457Hr2.A05.A04.A00.put(str11, obj2);
                }
                return C0Es.A00;
            case 31:
                A04((SpotlightItem) obj, AnonymousClass001.A01(obj2));
                return C0Es.A00;
            case 32:
                C39513IqG c39513IqG2 = (C39513IqG) obj;
                List list5 = (List) obj2;
                C24750yX.A0I(c39513IqG2, list5);
                c0wc = ((C37454Hqy) this.A00).A0E;
                ImagineGeneratedMedia imagineGeneratedMedia6 = c39513IqG2.A04;
                String str12 = c39513IqG2.A05;
                boolean z12 = c39513IqG2.A09;
                boolean z13 = c39513IqG2.A08;
                AbstractC40109J0y abstractC40109J0y2 = c39513IqG2.A02;
                InterfaceC44169KsD interfaceC44169KsD = c39513IqG2.A01;
                InterfaceC44170KsE interfaceC44170KsE = c39513IqG2.A03;
                boolean z14 = c39513IqG2.A07;
                float f2 = c39513IqG2.A00;
                boolean z15 = c39513IqG2.A0A;
                C18P.A1K(abstractC40109J0y2, interfaceC44169KsD);
                c39513IqG = new C39513IqG(interfaceC44169KsD, abstractC40109J0y2, interfaceC44170KsE, imagineGeneratedMedia6, str12, list5, f2, z12, z13, z14, z15);
                c0wc.D60(c39513IqG);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C39513IqG c39513IqG3 = (C39513IqG) obj;
                boolean zA1a = AbstractC22360AkL.A1a(obj2, c39513IqG3);
                C37454Hqy c37454Hqy = (C37454Hqy) this.A00;
                if (!c37454Hqy.A0K || c37454Hqy.A0L || C37454Hqy.A07(c37454Hqy)) {
                    if (zA1a) {
                        JT5 jt5 = c37454Hqy.A01;
                        if (jt5 != null) {
                            JT5.A00(jt5, "ask_for_edit_click");
                        }
                        abstractC40109J0y = C39507IqA.A00;
                    } else {
                        abstractC40109J0y = C39506Iq9.A00;
                    }
                    ImagineGeneratedMedia imagineGeneratedMedia7 = c39513IqG3.A04;
                    String str13 = c39513IqG3.A05;
                    boolean z16 = c39513IqG3.A09;
                    boolean z17 = c39513IqG3.A08;
                    InterfaceC44169KsD interfaceC44169KsD2 = c39513IqG3.A01;
                    InterfaceC44170KsE interfaceC44170KsE2 = c39513IqG3.A03;
                    boolean z18 = c39513IqG3.A07;
                    float f3 = c39513IqG3.A00;
                    boolean z19 = c39513IqG3.A0A;
                    List list6 = c39513IqG3.A06;
                    C24750yX.A0G(interfaceC44169KsD2, 5);
                    C39513IqG c39513IqG4 = new C39513IqG(interfaceC44169KsD2, abstractC40109J0y, interfaceC44170KsE2, imagineGeneratedMedia7, str13, list6, f3, z16, z17, z18, z19);
                    if (c39513IqG4.A02 instanceof C39506Iq9) {
                        C37454Hqy.A03(c37454Hqy, null, null);
                    }
                    c37454Hqy.A0E.D60(c39513IqG4);
                    c37454Hqy.A0D.DG3(abstractC40109J0y);
                }
                return C0Es.A00;
            case 34:
                AbstractC36438HSt.A0p(this.A00).A07();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C39647Isb c39647Isb2 = (C39647Isb) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia8 = c39647Isb2.A01;
                if (imagineGeneratedMedia8 != null) {
                    C0K4 c0k4 = c39647Isb2.A0C;
                    String str14 = AbstractC36435HSq.A1C(c0k4).A0B;
                    ImagineEditRepository imagineEditRepository = (ImagineEditRepository) c39647Isb2.A0E.getValue();
                    String str15 = imagineGeneratedMedia8.A08;
                    Bitmap bitmapA00 = imagineEditRepository.A03.A00(str15);
                    String strA04 = bitmapA00 != null ? AbstractC41987JtI.A04(imagineEditRepository.A00, bitmapA00, str15) : null;
                    String str16 = imagineGeneratedMedia8.A06;
                    PromptParams promptParams = AbstractC36435HSq.A1C(c0k4).A06;
                    String str17 = promptParams != null ? promptParams.A00 : null;
                    if (strA04 == null) {
                        strA04 = imagineGeneratedMedia8.A0F;
                    }
                    String str18 = imagineGeneratedMedia8.A0F;
                    String str19 = imagineGeneratedMedia8.A09;
                    String str20 = imagineGeneratedMedia8.A0C;
                    String str21 = imagineGeneratedMedia8.A0D;
                    EnumC39826IvX enumC39826IvX = imagineGeneratedMedia8.A00;
                    C03R c03r2 = imagineGeneratedMedia8.A0J;
                    int iA04 = AbstractC22357AkI.A04(c03r2);
                    int iA042 = AbstractC22356AkH.A04(c03r2);
                    EnumC40013Iyc enumC40013Iyc = imagineGeneratedMedia8.A01;
                    String str22 = imagineGeneratedMedia8.A0E;
                    String str23 = imagineGeneratedMedia8.A0G;
                    PromptSummaryData promptSummaryData = imagineGeneratedMedia8.A02;
                    SuggestionsPromptMetadata suggestionsPromptMetadata = imagineGeneratedMedia8.A04;
                    StoryPromptMetadata storyPromptMetadataA00 = suggestionsPromptMetadata != null ? suggestionsPromptMetadata.A00() : null;
                    function0 = null;
                    JYZ jyz = new JYZ(C24750yX.A07(new C40969JZy(enumC39826IvX, enumC40013Iyc, promptSummaryData, storyPromptMetadataA00, str15, strA04, str18, str19, str20, str21, str14, str22, str23, str17, str16, iA04, iA042, true, false)));
                    boolean z20 = AbstractC36435HSq.A1C(c0k4).A0H;
                    Function1 function15 = c39647Isb2.A05;
                    if (function15 == null) {
                        str2 = "onResult";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    JV2.A01(function15, jyz);
                    c39647Isb = c39647Isb2;
                    if (!z20) {
                        c39647Isb.A0H(function0);
                    }
                }
                return C0Es.A00;
            case 36:
                C41742Jmn c41742Jmn = (C41742Jmn) obj2;
                ?? A0Q = C24750yX.A0Q(0, obj, c41742Jmn);
                List list7 = c41742Jmn.A01;
                if (!list7.isEmpty()) {
                    int i11 = c41742Jmn.A00;
                    boolean z21 = true;
                    boolean zA1T = C18O.A1T(i11);
                    boolean zA1W = AbstractC22357AkI.A1W(i11, AbstractC22353AkE.A05(list7, A0Q == true ? 1 : 0));
                    ImagineGeneratedMedia imagineGeneratedMedia9 = null;
                    if (i11 < 0 || i11 >= list7.size()) {
                        c41763Jn8 = null;
                        if (i11 < 0) {
                            imagineGeneratedMedia3 = null;
                            imagineError = ((C41763Jn8) AbstractC12100Xa.A0W(list7)).A01;
                            if (imagineError != null) {
                                c37453Hqx = (C37453Hqx) this.A00;
                                boolean z22 = c37453Hqx.A04.A0E || zA1T || (((C41742Jmn) c37453Hqx.A03.A06.getValue()).A01.size() > A0Q && i11 != 0);
                                if (i11 == 0) {
                                    boolean z23 = false;
                                    if (AbstractC40495JGo.A00(c37453Hqx.A04) != EnumC40059IzZ.UPLOADED) {
                                        z23 = true;
                                        if (i11 == 0) {
                                            switch (c37453Hqx.A04.A02.A03.intValue()) {
                                                case 4:
                                                case 5:
                                                    z3 = false;
                                                    break;
                                                default:
                                                    z3 = true;
                                                    break;
                                            }
                                        } else {
                                            z3 = true;
                                        }
                                        InterfaceC880948m interfaceC880948m = c37453Hqx.A0F;
                                        if (interfaceC880948m == null || interfaceC880948m.BV1() != A0Q) {
                                            InterfaceC44181KsP interfaceC44181KsP = c41763Jn8 != null ? c41763Jn8.A00 : null;
                                            num2 = interfaceC44181KsP instanceof C42851KNw ? C0RG.A0C : interfaceC44181KsP instanceof C42852KNx ? C0RG.A01 : interfaceC44181KsP instanceof C42850KNv ? C0RG.A00 : null;
                                        } else {
                                            num2 = C0RG.A01;
                                        }
                                        if ((c41763Jn8 != null ? c41763Jn8.A00 : null) instanceof C42850KNv) {
                                            InterfaceC44181KsP interfaceC44181KsP2 = c41763Jn8.A00;
                                            C24750yX.A0K(interfaceC44181KsP2, "null cannot be cast to non-null type com.meta.metaai.imagine.service.model.ImagineEditCanvasApiResponse.SuggestionPills");
                                            list = ((C42850KNv) interfaceC44181KsP2).A00;
                                        } else {
                                            list = C17700kr.A00;
                                        }
                                        InterfaceC880948m interfaceC880948m2 = c37453Hqx.A0F;
                                        InterfaceC44169KsD interfaceC44169KsD3 = (interfaceC880948m2 == null || interfaceC880948m2.BV1() != A0Q) ? KM1.A00 : KM0.A00;
                                        if (((c41763Jn8 == null || (imagineGeneratedMedia5 = c41763Jn8.A02) == null) ? null : imagineGeneratedMedia5.A00) != EnumC39826IvX.A04) {
                                            if (((c41763Jn8 == null || (imagineGeneratedMedia4 = c41763Jn8.A02) == null) ? null : imagineGeneratedMedia4.A00) != EnumC39826IvX.A07) {
                                                z21 = false;
                                            }
                                        }
                                        C0WC c0wc6 = c37453Hqx.A0J;
                                        do {
                                            value4 = c0wc6.getValue();
                                        } while (!c0wc6.AH4(value4, C41995JtQ.A01(interfaceC44169KsD3, null, (C41995JtQ) value4, c41763Jn8 != null ? c41763Jn8.A02 : null, imagineGeneratedMedia3, null, num2, null, list, null, 0.0f, 3966920, false, zA1T, zA1W, z22, z23, z3, z21)));
                                        Function2 function22 = c37453Hqx.A0D;
                                        if (c41763Jn8 != null) {
                                            imagineGeneratedMedia9 = c41763Jn8.A02;
                                            z4 = c41763Jn8.A05;
                                        } else {
                                            z4 = false;
                                        }
                                        AbstractC22354AkF.A1Y(imagineGeneratedMedia9, function22, z4);
                                    }
                                }
                            } else {
                                if (!(imagineError instanceof ImagineError.Unknown) || (unknown = (ImagineError.Unknown) imagineError) == null) {
                                    str3 = null;
                                    z2 = true;
                                } else {
                                    str3 = unknown.A00;
                                    z2 = unknown.A01;
                                }
                                c37453Hqx = (C37453Hqx) this.A00;
                                C43761Kkj c43761Kkj = new C43761Kkj(c37453Hqx, 7);
                                if (!z2) {
                                    c43761Kkj = null;
                                }
                                c37453Hqx.A05.A01(new C41743Jmo(str3, c43761Kkj));
                                c37453Hqx.A03.A06();
                            }
                            if (i11 == 0) {
                            }
                        }
                    } else {
                        c41763Jn8 = (C41763Jn8) list7.get(i11);
                    }
                    if (i11 < list7.size()) {
                        imagineGeneratedMedia3 = ((C41763Jn8) list7.get(i11)).A03;
                    }
                    imagineError = ((C41763Jn8) AbstractC12100Xa.A0W(list7)).A01;
                    if (imagineError != null) {
                    }
                    if (i11 == 0) {
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC36435HSq.A1B(((AbstractC39621IsB) this.A00).A06).A08(new C39549Iqq(C17700kr.A00, true));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function1 = ((C40816JTr) this.A00).A03;
                kmj = new C39549Iqq(C17700kr.A00, true);
                function1.invoke(kmj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C0BU c0bu = (C0BU) obj2;
                C24750yX.A0G(c0bu, 1);
                INA ina = (INA) this.A00;
                int iOrdinal = ina.A01.ordinal();
                if (iOrdinal == 1) {
                    return new IPB((C40342JAl) c0bu.A01, ina.A04, ina.A05, c0bu.A00);
                }
                if (iOrdinal == 0) {
                    return new C38578IQu((C40342JAl) c0bu.A01, ina.A04, ina.A05, c0bu.A00);
                }
                if (iOrdinal == 4 || iOrdinal == 3 || iOrdinal == 2) {
                    return AbstractC22352AkD.A0P();
                }
                throw C18N.A16();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24750yX.A0G(null, 1);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ImagineVideoViewModel imagineVideoViewModelA0t = AbstractC36437HSs.A0t((C39632IsM) this.A00);
                if (AbstractC36435HSq.A1D(imagineVideoViewModelA0t.A0Q).A0f) {
                    C0WC c0wc7 = imagineVideoViewModelA0t.A0O;
                    do {
                        value5 = c0wc7.getValue();
                    } while (!c0wc7.AH4(value5, C42034JuE.A00(null, null, null, (C42034JuE) value5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -65537, 2047, 0L, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false)));
                    ImagineVideoViewModel.A0B(imagineVideoViewModelA0t);
                    C41786JnX c41786JnX = imagineVideoViewModelA0t.A0D;
                    Integer num6 = C0RG.A0u;
                    ImagineVideoParams imagineVideoParams = imagineVideoViewModelA0t.A0G;
                    String str24 = imagineVideoParams.A08;
                    c41786JnX.A02(num6, C0RG.A0j, str24, null, str24, null, null, "ImagineVideoViewModel", JH9.A00(imagineVideoParams), imagineVideoParams.A0B, ImagineVideoViewModel.A02(imagineVideoViewModelA0t, null), false, true);
                } else {
                    C18960nH.A0F("ImagineVideoViewModel", "Ignoring click on disabled next button");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C39632IsM c39632IsM = (C39632IsM) this.A00;
                AbstractC36437HSs.A0t(c39632IsM).A0N(C43760Kki.A01(c39632IsM, 1));
                return C0Es.A00;
            case 44:
                function0 = null;
                c39647Isb = (AbstractC39424Ioo) this.A00;
                c39647Isb.A0H(function0);
                return C0Es.A00;
            case 45:
                C120955my c120955my = (C120955my) obj;
                JAI jai = (JAI) obj2;
                boolean zA0U2 = C24750yX.A0U(c120955my, jai);
                C29Y c29y4 = C29X.A02;
                C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A08, zA0U2 ? 1 : 0, IP2.A03);
                IP2 ip2 = (IP2) this.A00;
                C41681s6 c41681s64 = c120955my.A00;
                return AbstractC165607oQ.A0Y(new C38579IQv(jai, ip2.A01, C38579IQv.A08, ip2.A02), c41681s64, AbstractC165627oS.A0V(c41681s64), c29xA0Q);
            case 46:
                C24750yX.A0I(obj, obj2);
                InterfaceC44804L6j interfaceC44804L6j = (InterfaceC44804L6j) this.A00;
                interfaceC44804L6j.C54();
                interfaceC44804L6j.Aoc().A05(C0RG.A00, null, C43764Kkm.A00(obj, obj2, interfaceC44804L6j, 33));
                return C0Es.A00;
            case 47:
                C24750yX.A0G(obj, 0);
                throw AbstractC36436HSr.A0o();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C37326Hnd c37326Hnd = (C37326Hnd) obj2;
                C24750yX.A0G(c37326Hnd, 1);
                C38587IRd c38587IRd = (C38587IRd) this.A00;
                float f4 = c38587IRd.A03;
                float f5 = c38587IRd.A01;
                int i12 = c38587IRd.A05;
                float f6 = c38587IRd.A02;
                int i13 = c38587IRd.A04;
                Function0 function03 = c38587IRd.A07;
                c37326Hnd.A05 = f4;
                c37326Hnd.A00 = f5;
                c37326Hnd.A06 = i12;
                c37326Hnd.A03 = f6;
                float[] fArr = new float[i12];
                for (int i14 = 0; i14 < i12; i14++) {
                    fArr[i14] = f6;
                }
                c37326Hnd.A0F = fArr;
                c37326Hnd.A0E = function03;
                Paint paintA0U = AbstractC36435HSq.A0U();
                AbstractC36437HSs.A18(i13, paintA0U);
                paintA0U.setAntiAlias(true);
                c37326Hnd.A0A = paintA0U;
                c37326Hnd.removeAllViews();
                List list8 = c37326Hnd.A0D;
                list8.clear();
                List list9 = c37326Hnd.A0C;
                list9.clear();
                int i15 = c37326Hnd.A06;
                for (int i16 = 0; i16 < i15; i16++) {
                    View choreographerFrameCallbackC37239HlV = new ChoreographerFrameCallbackC37239HlV(AbstractC93734aB.A0B(c37326Hnd), c37326Hnd.A0A, c37326Hnd, c37326Hnd.A00);
                    AbstractC36436HSr.A17(choreographerFrameCallbackC37239HlV);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) c37326Hnd.A00, -2);
                    layoutParams.setMarginEnd((int) c37326Hnd.A05);
                    choreographerFrameCallbackC37239HlV.setLayoutParams(layoutParams);
                    c37326Hnd.addView(choreographerFrameCallbackC37239HlV);
                    list8.add(choreographerFrameCallbackC37239HlV);
                    E52 e52 = new E52(c37326Hnd, 6);
                    C62D c62d = new C62D(new C37424HqP(c37326Hnd), choreographerFrameCallbackC37239HlV);
                    C62G c62g = new C62G(c37326Hnd.A00);
                    c62g.A03(10000.0f);
                    c62g.A02(0.6f);
                    c62d.A07 = c62g;
                    c62d.A05(new C42297K2c(e52, 2));
                    list9.add(c62d);
                }
                c37326Hnd.requestLayout();
                c187658sI = C43679KjN.A00;
                return new C2K7(c187658sI);
            case 49:
                C37326Hnd c37326Hnd2 = (C37326Hnd) obj2;
                C24750yX.A0G(c37326Hnd2, 1);
                float fMin = Math.min(Math.max((((C38587IRd) this.A00).A00 - 0.17f) / 0.83f, 0.0f), 1.0f);
                LinkedList linkedList = c37326Hnd2.A0B;
                if (linkedList.size() >= c37326Hnd2.A07) {
                    c37326Hnd2.A02 -= C18N.A00(AbstractC12100Xa.A0W(linkedList));
                    linkedList.removeLast();
                }
                linkedList.addFirst(Float.valueOf(fMin));
                float f7 = c37326Hnd2.A02 + fMin;
                c37326Hnd2.A02 = f7;
                float fMax = Math.max(fMin - AbstractC36437HSs.A01(f7 / linkedList.size(), 0.0f, 1.0f), 0.0f);
                ValueAnimator valueAnimatorOfFloat = c37326Hnd2.A09;
                if (valueAnimatorOfFloat == null) {
                    float[] fArrA1Y = AbstractC36435HSq.A1Y();
                    // fill-array-data instruction
                    fArrA1Y[0] = 0.0f;
                    fArrA1Y[1] = 1.0f;
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
                    AbstractC36437HSs.A1B(valueAnimatorOfFloat);
                    valueAnimatorOfFloat.setDuration(1000L);
                    valueAnimatorOfFloat.setRepeatMode(1);
                    HUM.A00(valueAnimatorOfFloat, c37326Hnd2, 22);
                }
                c37326Hnd2.A09 = valueAnimatorOfFloat;
                if (!valueAnimatorOfFloat.isRunning() && (valueAnimator = c37326Hnd2.A09) != null) {
                    C0ID.A00(valueAnimator);
                }
                c37326Hnd2.A01 = fMin;
                if (fMin > 0.0f) {
                    float f8 = c37326Hnd2.A04;
                    float fA01 = AbstractC066207a.A01(fMin, 0.0f, 1.0f);
                    int length = c37326Hnd2.A0F.length;
                    float[] fArr2 = new float[length];
                    for (int i17 = 0; i17 < length; i17++) {
                        float f9 = i17;
                        int length2 = c37326Hnd2.A0F.length;
                        float f10 = f9 / (length2 - 1);
                        float f11 = fMax * 1.5f;
                        float f12 = f8 * 4.0f * fMax;
                        float fA012 = AbstractC066207a.A01((fA01 * ((float) Math.sin((3.1415927f * f10) + f12)) * 0.5f * (1.0f - ((float) Math.cos(f10 * length2)))) + f11, -1.0f, 1.0f);
                        int length3 = c37326Hnd2.A0F.length;
                        float f13 = (f9 / ((length3 - 1) / 6.2831855f)) - 18.849556f;
                        fArr2[i17] = AbstractC066207a.A01(Math.max(fA012, AbstractC066207a.A01((fA01 * ((float) Math.sin((3.1415927f * f13) + f12)) * 0.6f * (1.0f - ((float) Math.cos(f13 * length3)))) + f11, -1.0f, 1.0f)), -1.0f, 1.0f);
                    }
                    c37326Hnd2.A0F = fArr2;
                    int length4 = fArr2.length;
                    int i18 = 0;
                    int i19 = 0;
                    while (i18 < length4) {
                        float f14 = fArr2[i18];
                        int i20 = i19 + 1;
                        if (i19 < c37326Hnd2.A0D.size()) {
                            C62D c62d2 = (C62D) c37326Hnd2.A0C.get(i19);
                            float fA05 = f14 <= AbstractC36436HSr.A04(c37326Hnd2, c37326Hnd2.A00) ? c37326Hnd2.A00 : f14 * AbstractC36435HSq.A05(c37326Hnd2) * c37326Hnd2.A03;
                            if (c62d2.A08) {
                                c62d2.A02();
                            }
                            c62d2.A04(fA05);
                        }
                        i18++;
                        i19 = i20;
                    }
                }
                c187658sI = C43680KjO.A00;
                return new C2K7(c187658sI);
        }
    }
}
