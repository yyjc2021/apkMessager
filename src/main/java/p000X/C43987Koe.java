package p000X;

import android.content.Context;
import android.graphics.Shader;
import android.os.Build;
import android.text.SpannableStringBuilder;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Koe */
/* loaded from: classes8.dex */
public final class C43987Koe extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2605$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43987Koe(int i, Object obj, Object obj2) {
        super(1);
        this.f2605$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C43987Koe A00(Object obj, Object obj2, int i) {
        return new C43987Koe(i, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:208:0x017b  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C141626jv c141626jvA02;
        AbstractC189058vW abstractC189058vW;
        String str;
        int i;
        int i2;
        EnumC40033Iyx enumC40033Iyx;
        C2JG c2jg;
        Function1 function1;
        Object value;
        JZY jzy;
        List list;
        BW9 bw9;
        KKK kkk;
        IM0 im0;
        Function2 function2;
        Object obj2;
        Object obj3;
        Function1 function12;
        Function1 function13;
        switch (this.f2605$t) {
            case 0:
                C39656Isk c39656Isk = (C39656Isk) this.A01;
                Function1 function14 = c39656Isk.A0L;
                C24750yX.A0F(obj);
                function14.invoke(obj);
                Object obj4 = this.A00;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(c39656Isk));
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43336Kdd(obj4, c39656Isk, obj, (InterfaceC09350Kg) null, 15), lifecycleScope, 2);
                c39656Isk.A06.A04.A0T();
                return C0Es.A00;
            case 1:
                function13 = ((IRA) this.A01).A0B;
                function12 = function13;
                obj3 = this.A00;
                function12.invoke(obj3);
                return C0Es.A00;
            case 2:
                function13 = ((IRA) this.A01).A0C;
                function12 = function13;
                obj3 = this.A00;
                function12.invoke(obj3);
                return C0Es.A00;
            case 3:
                int iA01 = AnonymousClass001.A01(obj);
                if (iA01 >= 0) {
                    List list2 = (List) this.A00;
                    if (iA01 < list2.size()) {
                        ((C38523IOq) this.A01).A01.A03 = ((C41906JrU) list2.get(iA01)).A00;
                    }
                }
                return C0Es.A00;
            case 4:
                CharSequence charSequence = (CharSequence) obj;
                C24750yX.A0G(charSequence, 0);
                ((C2JG) this.A00).A05(C43907KnH.A00);
                ((C38523IOq) this.A01).A01.A06(charSequence);
                return C0Es.A00;
            case 5:
                int iA012 = AnonymousClass001.A01(obj);
                if (iA012 >= 0) {
                    List list3 = (List) this.A00;
                    if (iA012 < list3.size()) {
                        list3.get(iA012);
                        throw AnonymousClass001.A0R("currentResultImage");
                    }
                }
                return C0Es.A00;
            case 6:
                ((C2JG) this.A00).A05(C43909KnJ.A00);
                C38502INv c38502INv = (C38502INv) this.A01;
                function2 = c38502INv.A06;
                if (function2 != null) {
                    obj2 = c38502INv.A01;
                    if (obj != null) {
                        function2.invoke(obj2, obj);
                    }
                }
                return C0Es.A00;
            case 7:
                function13 = ((IRN) this.A01).A09;
                function12 = function13;
                obj3 = this.A00;
                function12.invoke(obj3);
                return C0Es.A00;
            case 8:
                function13 = ((IRN) this.A01).A0A;
                function12 = function13;
                obj3 = this.A00;
                function12.invoke(obj3);
                return C0Es.A00;
            case 9:
                C24750yX.A0G(obj, 0);
                C43753Kkb c43753KkbA00 = C43753Kkb.A00(obj, this.A00, 11);
                C43753Kkb c43753KkbA002 = C43753Kkb.A00(obj, this.A01, 12);
                IOW iow = new IOW();
                iow.A00 = c43753KkbA00;
                iow.A01 = c43753KkbA002;
                im0 = iow;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return im0;
            case 10:
                InterfaceC44170KsE interfaceC44170KsE = (InterfaceC44170KsE) obj;
                C24750yX.A0G(interfaceC44170KsE, 0);
                ((IQ6) this.A01).A00.A0A(interfaceC44170KsE);
                if (interfaceC44170KsE instanceof KMK) {
                    ((C36894Hf4) this.A00).A02();
                }
                return C0Es.A00;
            case 11:
                C24750yX.A0G(obj, 0);
                function2 = (Function2) this.A01;
                obj2 = this.A00;
                function2.invoke(obj2, obj);
                return C0Es.A00;
            case 12:
                ((IQH) this.A01).A05.invoke(new C39489Ips(EnumC40032Iyw.A27, "meta_ai_edit_option_more_button", null, 2132026490, false, true, true, false), this.A00);
                return C0Es.A00;
            case 13:
                if (Build.VERSION.SDK_INT < 33) {
                    InterfaceC44260Kth interfaceC44260Kth = (InterfaceC44260Kth) this.A00;
                    if (((KAA) interfaceC44260Kth).A00 != 0) {
                        interfaceC44260Kth.requestPermission();
                    } else {
                        IPW ipw = (IPW) this.A01;
                        Function1 function15 = ipw.A01;
                        if (function15 != null) {
                            function12 = function15;
                            obj3 = ipw.A00;
                            function12.invoke(obj3);
                        }
                    }
                }
                return C0Es.A00;
            case 14:
                InspirationViewModel inspirationViewModel = ((C38524IOr) this.A01).A02;
                C41774JnK c41774JnK = (C41774JnK) this.A00;
                String str2 = c41774JnK.A07;
                if (str2 == null) {
                    str2 = c41774JnK.A06;
                }
                InspirationViewModel.A03(inspirationViewModel, str2, false, false);
                return C0Es.A00;
            case 15:
                return new Object[]{this.A00, this.A01};
            case 16:
                AbstractC41978Jt9 abstractC41978Jt9 = (AbstractC41978Jt9) this.A01;
                AnonymousClass473 anonymousClass473 = abstractC41978Jt9.A01;
                KP3 kp3 = abstractC41978Jt9.A09().A03;
                Fragment fragmentA01 = (kp3 == null || (kkk = kp3.A00) == null) ? null : kkk.A01();
                C43989Kok c43989KokA01 = C43989Kok.A01(abstractC41978Jt9, 14);
                JGO jgo = (JGO) this.A00;
                C43989Kok c43989KokA012 = C43989Kok.A01(abstractC41978Jt9, 15);
                AbstractC22360AkL.A1N(anonymousClass473, jgo);
                C38472IMr c38472IMr = new C38472IMr();
                c38472IMr.A02 = anonymousClass473;
                c38472IMr.A00 = fragmentA01;
                c38472IMr.A04 = c43989KokA01;
                c38472IMr.A01 = jgo;
                c38472IMr.A03 = c43989KokA012;
                im0 = c38472IMr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return im0;
            case 17:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                C24750yX.A0G(spannableStringBuilder, 0);
                C2H4 c2h4 = (C2H4) this.A00;
                C38987Idl c38987Idl = new C38987Idl(C43752Kka.A00(c2h4, this.A01, 18));
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) AbstractC480029j.A08(c2h4, 2132025589));
                spannableStringBuilder.setSpan(c38987Idl, length, spannableStringBuilder.length(), 17);
                return C0Es.A00;
            case 18:
                C26742Cip c26742Cip = (C26742Cip) obj;
                C24750yX.A0G(c26742Cip, 0);
                Object obj5 = this.A00;
                C2H4 c2h42 = (C2H4) this.A01;
                IFx iFx = AbstractC40543JIk.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                BSM bsm = c26742Cip.A00;
                list = (List) bsm.A01;
                long j = bsm.A00;
                bsm.A01 = arrayListA0t;
                bsm.A00 = j;
                long j2 = JJ2.A00;
                IFq iFq = new IFq();
                iFq.A02 = j2;
                iFq.A01 = j;
                iFq.A00 = 0.0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(new IFe(null, new IFo(-1), iFq, 3));
                long j3 = bsm.A00;
                float fA01 = AbstractC36439HSu.A01(j3) * 0.5f;
                ((List) bsm.A01).add(new IFe(null, new IFo(0), new IFs(AbstractC41820JoD.A00(fA01, Float.intBitsToFloat(AbstractC36437HSs.A07(j3)) * 0.5f), fA01 - 14.0f), 7));
                long j4 = bsm.A00;
                float fA012 = AbstractC36439HSu.A01(j4) * 0.5f;
                ((List) bsm.A01).add(new C38294IFf(null, ((obj5 instanceof KNI) || (obj5 instanceof KNG)) ? JDB.A00(Shader.TileMode.CLAMP, new BTS(37, 42, null, new int[]{AbstractC42038JuL.A03(c2h42, EnumC40033Iyx.A1z, null), AbstractC42038JuL.A03(c2h42, EnumC40033Iyx.A20, null), AbstractC42038JuL.A03(c2h42, EnumC40033Iyx.A21, null)}), AbstractC41820JoD.A00(0.0f, 0.0f), AbstractC41820JoD.A00(0.0f, Float.intBitsToFloat(AbstractC36437HSs.A07(bsm.A00)))) : new IFo(AbstractC42038JuL.A03(c2h42, EnumC40033Iyx.A1F, null)), new IFs(AbstractC41820JoD.A00(fA012, Float.intBitsToFloat(AbstractC36437HSs.A07(j4)) * 0.5f), fA012 - 14.0f), null, 14.0f, 4.0f, 0.0f, 3, 0, 0));
                C24750yX.A0G(list, 0);
                bsm.A01 = list;
                bsm.A00 = j;
                bw9 = new BW9(null, iFx, arrayListA0t, 1.0f, 3, j);
                list.add(bw9);
                return C0Es.A00;
            case 19:
                IRF irf = (IRF) this.A01;
                irf.A04.invoke(C39551Iqs.A00);
                Object objA0w = AbstractC22354AkF.A0w(this.A00);
                if (objA0w == null) {
                    throw AnonymousClass001.A0O();
                }
                ((InterfaceC56127RwS) ((C52886Pv8) objA0w).A00(InterfaceC56127RwS.A00)).B72(new C51795P3a(irf, 27));
                return C0Es.A00;
            case 20:
                C26742Cip c26742Cip2 = (C26742Cip) obj;
                C24750yX.A0G(c26742Cip2, 0);
                Object obj6 = this.A00;
                C2H4 c2h43 = (C2H4) this.A01;
                IFx iFx2 = AbstractC40543JIk.A00;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                BSM bsm2 = c26742Cip2.A00;
                list = (List) bsm2.A01;
                long j5 = bsm2.A00;
                bsm2.A01 = arrayListA0t2;
                bsm2.A00 = j5;
                float fA00 = AbstractC36440HSv.A00(j5) * 0.5f;
                ((List) bsm2.A01).add(new C38294IFf(null, ((obj6 instanceof KNI) || (obj6 instanceof KNG)) ? JDB.A00(Shader.TileMode.CLAMP, new BTS(37, 42, null, new int[]{AbstractC42038JuL.A03(c2h43, EnumC40033Iyx.A1z, null), AbstractC42038JuL.A03(c2h43, EnumC40033Iyx.A20, null), AbstractC42038JuL.A03(c2h43, EnumC40033Iyx.A21, null)}), AbstractC41820JoD.A00(0.0f, 0.0f), AbstractC41820JoD.A00(0.0f, Float.intBitsToFloat(AbstractC36437HSs.A07(bsm2.A00)))) : new IFo(AbstractC42038JuL.A03(c2h43, EnumC40033Iyx.A1F, null)), new IFs(AbstractC41820JoD.A00(fA00, Float.intBitsToFloat(AbstractC36437HSs.A07(j5)) * 0.5f), fA00 - 7.0f), null, 14.0f, 4.0f, 0.0f, 3, 0, 0));
                C24750yX.A0G(list, 0);
                bsm2.A01 = list;
                bsm2.A00 = j5;
                bw9 = new BW9(null, iFx2, arrayListA0t2, 1.0f, 3, j5);
                list.add(bw9);
                return C0Es.A00;
            case 21:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("indicatorRadiusPx");
            case 22:
                C41744Jmp c41744Jmp = (C41744Jmp) obj;
                C38503INw c38503INw = (C38503INw) this.A01;
                c38503INw.A03.invoke();
                if (c41744Jmp != null) {
                    C2H4 c2h44 = (C2H4) this.A00;
                    AbstractC36487HVf.A00(c2h44.A00, c41744Jmp, null, null, null, C43746KkU.A00(c38503INw, 44), C43746KkU.A00(c38503INw, 45), C43746KkU.A00(c38503INw, 46), c38503INw.A0A ? C43746KkU.A00(c38503INw, 43) : null, null, null, C43631Kib.A00, 0.0f, -AbstractC165637oT.A05(c2h44, 16.0d), AbstractC165637oT.A05(c2h44, 0.0d), 8388661, false);
                }
                return C0Es.A00;
            case 23:
            case 24:
                Function1 function16 = (Function1) this.A00;
                C40966JZv c40966JZv = (C40966JZv) this.A01;
                String str3 = c40966JZv.A03;
                String str4 = c40966JZv.A07;
                String str5 = c40966JZv.A08;
                String str6 = c40966JZv.A06;
                C42780KLd c42780KLd = new C42780KLd();
                c42780KLd.A00 = str3;
                c42780KLd.A02 = str4;
                c42780KLd.A03 = str5;
                c42780KLd.A01 = str6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function12 = function16;
                obj3 = c42780KLd;
                function12.invoke(obj3);
                return C0Es.A00;
            case 25:
            case 26:
            case 27:
            default:
                C133776Qc c133776Qc = (C133776Qc) obj;
                C24750yX.A0G(c133776Qc, 0);
                C2JG c2jg2 = (C2JG) this.A00;
                C24750yX.A0G(c2jg2, 0);
                boolean zA1U = AnonymousClass001.A1U(c2jg2.A00());
                Function1 function17 = (Function1) this.A01;
                boolean z = false;
                if (!zA1U) {
                    z = true;
                    AbstractC165617oR.A1Z(function17, true);
                    AbstractC36436HSr.A1D(c133776Qc.A01(), true);
                }
                return Boolean.valueOf(z);
            case 28:
                C41744Jmp c41744Jmp2 = (C41744Jmp) obj;
                if (c41744Jmp2 != null) {
                    C2H4 c2h45 = (C2H4) this.A00;
                    C41681s6 c41681s6 = c2h45.A00;
                    int i3 = -AbstractC165637oT.A05(c2h45, 16.0d);
                    int iA05 = AbstractC165637oT.A05(c2h45, 0.0d);
                    C38562IQd c38562IQd = (C38562IQd) this.A01;
                    AbstractC36487HVf.A01(c41681s6, c41744Jmp2, c38562IQd.A03, c38562IQd.A02, c38562IQd.A06, C43645Kip.A00, i3, iA05, 8388661);
                }
                return C0Es.A00;
            case 29:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A01;
                imagineVideoViewModel.A0K(imagineVideoViewModel.A0H.A01(C43754Kkc.A00(this.A00, imagineVideoViewModel, 3)));
                return C0Es.A00;
            case 30:
                AbstractC22357AkI.A1V(((C37450Hqr) this.A01).A07);
                AbstractC22352AkD.A1V(this.A00, obj);
                return C0Es.A00;
            case 31:
            case 32:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1V(this.A00, obj);
                C0WC c0wc = ((C37450Hqr) this.A01).A09;
                do {
                    value = c0wc.getValue();
                    jzy = (JZY) value;
                } while (!c0wc.AH4(value, JZY.A00(jzy.A04, jzy.A01, jzy.A00, jzy.A02, jzy.A03, false)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                IRR irr = (IRR) this.A01;
                long j6 = IRR.A05;
                irr.A01.A02();
                c2jg = (C2JG) this.A00;
                function1 = C43949Knx.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 34:
                C38536IPd c38536IPd = (C38536IPd) this.A01;
                long j7 = C38536IPd.A05;
                c38536IPd.A01.A02();
                c2jg = (C2JG) this.A00;
                function1 = C43951Knz.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                JR0 jr0 = (JR0) obj;
                C24750yX.A0G(jr0, 0);
                C41781JnR c41781JnR = (C41781JnR) this.A00;
                jr0.A01 = c41781JnR.A06;
                jr0.A00 = c41781JnR.A00;
                Function1 function18 = (Function1) this.A01;
                if (function18 != null) {
                    function18.invoke(jr0);
                }
                return new C39420Iok();
            case 36:
                return ((Function1) this.A00).invoke(this.A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C41969Jsg c41969Jsg = (C41969Jsg) this.A01;
                C0WF c0wf = c41969Jsg.A08;
                Function1 function19 = (Function1) this.A00;
                KP3 kp3A01 = C41969Jsg.A01(c41969Jsg);
                C18P.A1I(c0wf, function19);
                IM0 im02 = new IM0();
                im02.A02 = c0wf;
                im02.A01 = function19;
                im02.A00 = kp3A01;
                im0 = im02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return im0;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(C0RG.A04);
                C2H4 c2h46 = (C2H4) this.A00;
                AbstractC41144Jct.A00(c2h46, c141626jvA00);
                c141626jvA00.A03();
                Context contextA09 = AbstractC22353AkE.A09(c2h46);
                IM1 im1 = (IM1) this.A01;
                AnonymousClass473 anonymousClass4732 = im1.A00;
                KOb kOb = im1.A01;
                String str7 = kOb.A01;
                Function0 function0 = im1.A02;
                AbstractC93764aE.A0k(1, anonymousClass4732, str7, function0);
                C39666Isu c39666Isu = new C39666Isu(anonymousClass4732, C0RG.A0N, 48);
                c39666Isu.A00 = anonymousClass4732;
                c39666Isu.A01 = kOb;
                c39666Isu.A02 = str7;
                c39666Isu.A03 = function0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC41147Jcw.A01(contextA09, null, null, null, c39666Isu, "P13N_TRANSPARENCY_IMPLEMENTATION", true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC41144Jct.A01(AbstractC41826JoJ.A00(IPL.A06), this.A00);
                IPL ipl = (IPL) this.A01;
                function12 = ipl.A03;
                obj3 = ipl.A01.A01;
                function12.invoke(obj3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC41144Jct.A01(AbstractC41826JoJ.A00(IPM.A06), this.A00);
                IPM ipm = (IPM) this.A01;
                function12 = ipm.A03;
                obj3 = ipm.A01.A01;
                function12.invoke(obj3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C1075453g c1075453g = (C1075453g) this.A00;
                if (!AbstractC22360AkL.A1X(c1075453g)) {
                    c1075453g.A00();
                    IRQ irq = (IRQ) this.A01;
                    function12 = irq.A0B;
                    obj3 = irq.A04;
                    function12.invoke(obj3);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                IRh iRh = (IRh) this.A01;
                CQB cqb = iRh.A01;
                Object obj7 = this.A00;
                c49412FrA0g.A02(new C36627Hac(36, obj7, iRh), new Object[]{cqb, obj7, Boolean.valueOf(iRh.A03)});
                return C0Es.A00;
            case 44:
                C37158Hjc c37158Hjc = (C37158Hjc) obj;
                C24750yX.A0G(c37158Hjc, 0);
                for (C40939JYt c40939JYt : (List) this.A00) {
                    switch (c40939JYt.A00.intValue()) {
                        case 0:
                            enumC40033Iyx = EnumC40033Iyx.A0V;
                            break;
                        case 1:
                            enumC40033Iyx = EnumC40033Iyx.A0X;
                            break;
                        case 2:
                            enumC40033Iyx = EnumC40033Iyx.A0a;
                            break;
                        case 3:
                            enumC40033Iyx = EnumC40033Iyx.A0U;
                            break;
                        case 4:
                            enumC40033Iyx = EnumC40033Iyx.A0W;
                            break;
                        case 5:
                            enumC40033Iyx = EnumC40033Iyx.A0Y;
                            break;
                        case 6:
                            enumC40033Iyx = EnumC40033Iyx.A0Z;
                            break;
                        default:
                            throw C18N.A16();
                    }
                    AbstractC40518JHl.A00(c37158Hjc, enumC40033Iyx, C43984Kob.A00(c40939JYt, 26));
                }
                return C0Es.A00;
            case 45:
                AbstractC41144Jct.A01(AbstractC41826JoJ.A02(IRO.A07, false), this.A00);
                abstractC189058vW = ((IRO) this.A01).A01;
                if (abstractC189058vW != null) {
                    str = null;
                    i = 1;
                    i2 = 60;
                    abstractC189058vW.A00(i, i2, str);
                }
                return C0Es.A00;
            case 46:
                AbstractC41144Jct.A01(AbstractC41826JoJ.A02(C38573IQp.A04, false), this.A00);
                abstractC189058vW = ((C38573IQp) this.A01).A00;
                if (abstractC189058vW != null) {
                    str = null;
                    i = 1;
                    i2 = 68;
                    abstractC189058vW.A00(i, i2, str);
                }
                return C0Es.A00;
            case 47:
                C38576IQs.A05(((C479229a) this.A00).A06, (C38576IQs) this.A01);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c141626jvA02 = AbstractC41826JoJ.A02(C38576IQs.A05, false);
                AbstractC41144Jct.A01(c141626jvA02, this.A00);
                return C0Es.A00;
            case 49:
                c141626jvA02 = AbstractC41826JoJ.A02(IQ1.A07, false);
                c141626jvA02.A06("count", String.valueOf(((IQ1) this.A01).A05.size()));
                AbstractC41144Jct.A01(c141626jvA02, this.A00);
                return C0Es.A00;
        }
    }
}
