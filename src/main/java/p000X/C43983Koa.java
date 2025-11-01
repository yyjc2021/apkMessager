package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Koa */
/* loaded from: classes8.dex */
public final class C43983Koa extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2601$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43983Koa(Object obj, int i) {
        super(1);
        this.f2601$t = i;
        this.A00 = obj;
    }

    public static C43983Koa A00(Object obj, int i) {
        return new C43983Koa(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x02ca  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Exception {
        int i;
        Function1 function1;
        Function1 function12;
        Object obj2;
        C27806D5g c27806D5g;
        C37445Hqm c37445Hqm;
        String str;
        JSK jsk;
        Set set;
        String str2;
        Object value;
        C41772JnI c41772JnIA00;
        Function3 function3;
        String str3;
        Object obj3;
        Object objValueOf;
        String str4;
        C39456IpK c39456IpK;
        InterfaceC44563Kyj interfaceC44563Kyj;
        KLI kli;
        switch (this.f2601$t) {
            case 0:
                C1075453g c1075453g = ((IRV) this.A00).A00;
                AbstractC42311tU.A00();
                Object obj4 = c1075453g.A00;
                if (obj4 == null) {
                    throw AnonymousClass001.A0O();
                }
                ((C52886Pv8) obj4).A03();
                return C0Es.A00;
            case 1:
                C1075453g c1075453g2 = ((IRV) this.A00).A00;
                AbstractC42311tU.A00();
                Object obj5 = c1075453g2.A00;
                if (obj5 == null) {
                    throw AnonymousClass001.A0O();
                }
                ((C52886Pv8) obj5).A02();
                return C0Es.A00;
            case 2:
                C24750yX.A0G(obj, 0);
                ((C2JG) this.A00).A04(obj);
                return C0Es.A00;
            case 3:
                C37464HrD c37464HrD = ((IKB) this.A00).A00;
                InterfaceC44389Kvs interfaceC44389Kvs = ((JZO) c37464HrD.A08.getValue()).A00;
                if ((interfaceC44389Kvs instanceof KLI) && (kli = (KLI) interfaceC44389Kvs) != null) {
                    AbstractC40100J0p abstractC40100J0p = kli.A00;
                    if (C24750yX.areEqual(abstractC40100J0p, C39444Ip8.A00) || C24750yX.areEqual(abstractC40100J0p, C39443Ip7.A00) || (abstractC40100J0p instanceof C39439Ip3)) {
                        AbstractC22363AkO.A1Z(c37464HrD, c37464HrD.A01, 49);
                    } else if (C24750yX.areEqual(abstractC40100J0p, C39441Ip5.A00)) {
                        AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C36563HYq(c37464HrD, null, 48), AbstractC36435HSq.A1O(c37464HrD), 2);
                        c37464HrD.A02.A00(C39438Ip2.A00);
                    } else if (!C24750yX.areEqual(abstractC40100J0p, C39442Ip6.A00) && !C24750yX.areEqual(abstractC40100J0p, C39440Ip4.A00)) {
                        throw C18N.A16();
                    }
                }
                return C0Es.A00;
            case 4:
                C141626jv c141626jvA02 = AbstractC41826JoJ.A02(((IOP) this.A00).A00.A04.A01, true);
                c141626jvA02.A04(EnumC40018Iyh.A09, "102");
                c141626jvA02.A04(EnumC40018Iyh.A05, "image");
                c141626jvA02.A03();
                return C0Es.A00;
            case 5:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C39627IsH c39627IsH = (C39627IsH) this.A00;
                if (((C37448Hqp) c39627IsH.A02.getValue()).A01.A08(strA0v) != null) {
                    AbstractC41134Jcj.A00(c39627IsH);
                }
                return C0Es.A00;
            case 6:
                InterfaceC44563Kyj interfaceC44563Kyj2 = AbstractC41134Jcj.A00((Fragment) this.A00).A00;
                if (interfaceC44563Kyj2 != null) {
                    interfaceC44563Kyj2.BPk();
                }
                return C0Es.A00;
            case 7:
                String str5 = (String) obj;
                C24750yX.A0G(str5, 0);
                C39620IsA c39620IsA = (C39620IsA) this.A00;
                C40355JAy c40355JAyA08 = ((C37445Hqm) c39620IsA.A02.getValue()).A01.A08(str5);
                if (c40355JAyA08 != null && (interfaceC44563Kyj = AbstractC41134Jcj.A00(c39620IsA).A00) != null) {
                    interfaceC44563Kyj.BPh(c40355JAyA08, false);
                }
                return C0Es.A00;
            case 8:
                AbstractC22352AkD.A1P(obj);
                i = ((C38506INz) this.A00).A01;
                return Integer.valueOf(i);
            case 9:
                C38506INz c38506INz = (C38506INz) this.A00;
                c27806D5g = c38506INz.A04;
                str4 = c38506INz.A05;
                c27806D5g.A04(str4);
                return C0Es.A00;
            case 10:
                IPT ipt = (IPT) this.A00;
                Function2 function2 = ipt.A02;
                c39456IpK = ipt.A00;
                AbstractC22354AkF.A1Y(c39456IpK, function2, false);
                Long.parseLong(c39456IpK.A07);
                return C0Es.A00;
            case 11:
                c39456IpK = ((IPT) this.A00).A00;
                Long.parseLong(c39456IpK.A07);
                return C0Es.A00;
            case 12:
                ((IPT) this.A00).A01.invoke();
                return C0Es.A00;
            case 13:
                C40324J9t c40324J9t = (C40324J9t) obj;
                C24750yX.A0G(c40324J9t, 0);
                int i2 = c40324J9t.A00;
                if (i2 != -1) {
                    AbstractC22353AkE.A1V(((C38490INj) this.A00).A05, i2);
                }
                return C0Es.A00;
            case 14:
                function1 = ((C38490INj) this.A00).A06;
                function1.invoke(null);
                return C0Es.A00;
            case 15:
                AbstractC22352AkD.A1P(obj);
                i = ((IO8) this.A00).A04;
                return Integer.valueOf(i);
            case 16:
                C24750yX.A0G(obj, 0);
                AbstractC22354AkF.A1Y(obj, ((IO8) this.A00).A0E, false);
                return C0Es.A00;
            case 17:
                IPU ipu = (IPU) this.A00;
                C27806D5g c27806D5g2 = ipu.A00;
                C39457IpL c39457IpL = ipu.A01;
                String str6 = ((JSK) c39457IpL).A00;
                String str7 = c39457IpL.A06;
                if (str7 != null) {
                    Long.parseLong(str7);
                }
                c27806D5g2.A03(c39457IpL.A02, str6, c39457IpL.A04, String.valueOf(c39457IpL.A01), null);
                return C0Es.A00;
            case 18:
                ((IO4) this.A00).A08.A00(AbstractC22356AkH.A0v(obj));
                return C0Es.A00;
            case 19:
                c27806D5g = ((IO4) this.A00).A04;
                str4 = null;
                c27806D5g.A04(str4);
                return C0Es.A00;
            case 20:
            case 25:
            case 26:
                C39458IpM c39458IpM = (C39458IpM) obj;
                C24750yX.A0G(c39458IpM, 0);
                function3 = ((IO4) this.A00).A0F;
                str3 = c39458IpM.A03;
                obj3 = c39458IpM.A02;
                objValueOf = String.valueOf(c39458IpM.A01);
                function3.invoke(str3, obj3, objValueOf);
                return C0Es.A00;
            case 21:
            case 22:
                C39457IpL c39457IpL2 = (C39457IpL) obj;
                C24750yX.A0G(c39457IpL2, 0);
                function3 = ((IO4) this.A00).A0D;
                str3 = ((JSK) c39457IpL2).A00;
                obj3 = false;
                objValueOf = c39457IpL2.A01;
                function3.invoke(str3, obj3, objValueOf);
                return C0Es.A00;
            case 23:
                C39455IpJ c39455IpJ = (C39455IpJ) obj;
                C24750yX.A0G(c39455IpJ, 0);
                function3 = ((IO4) this.A00).A0E;
                str3 = c39455IpJ.A04;
                obj3 = false;
                objValueOf = c39455IpJ.A00;
                function3.invoke(str3, obj3, objValueOf);
                return C0Es.A00;
            case 24:
                jsk = (JSK) obj;
                C24750yX.A0G(jsk, 0);
                function12 = ((IO4) this.A00).A0B;
                obj2 = jsk.A00;
                function12.invoke(obj2);
                return C0Es.A00;
            case 27:
                int iA01 = AnonymousClass001.A01(obj);
                C37448Hqp c37448Hqp = ((IO4) this.A00).A07;
                if (iA01 >= 0) {
                    C0WC c0wc = c37448Hqp.A04;
                    do {
                        value = c0wc.getValue();
                        C41772JnI c41772JnI = (C41772JnI) value;
                        EnumC39956Ixd enumC39956Ixd = c41772JnI.A04;
                        InterfaceC60216UDy interfaceC60216UDy = c41772JnI.A07;
                        InterfaceC60216UDy interfaceC60216UDy2 = c41772JnI.A06;
                        int i3 = c41772JnI.A03;
                        boolean z = c41772JnI.A08;
                        int i4 = c41772JnI.A00;
                        String str8 = c41772JnI.A05;
                        int i5 = c41772JnI.A01;
                        AbstractC93764aE.A13(enumC39956Ixd, interfaceC60216UDy, interfaceC60216UDy2);
                        c41772JnIA00 = C41772JnI.A00(enumC39956Ixd, interfaceC60216UDy, interfaceC60216UDy2, i3, iA01);
                        c41772JnIA00.A08 = z;
                        c41772JnIA00.A00 = i4;
                        c41772JnIA00.A05 = str8;
                        c41772JnIA00.A01 = i5;
                    } while (!AbstractC36436HSr.A1Z(value, c41772JnIA00, c0wc));
                }
                return C0Es.A00;
            case 28:
                JZP jzp = (JZP) obj;
                C24750yX.A0G(jzp, 0);
                C37448Hqp c37448Hqp2 = ((IO4) this.A00).A07;
                if (jzp.A03 && (str2 = jzp.A01) != null && str2.length() != 0) {
                    C37448Hqp.A00(c37448Hqp2, jzp.A02, str2, false);
                }
                return C0Es.A00;
            case 29:
                c37445Hqm = ((IN6) this.A00).A03;
                set = c37445Hqm.A03;
                if (!set.isEmpty()) {
                    C42021Jtx c42021Jtx = c37445Hqm.A01;
                    List listA0m = AbstractC12100Xa.A0m(set);
                    C41610JkQ c41610JkQ = c42021Jtx.A00;
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(186);
                    c58472jeA0H.A0B("persona_ids", listA0m);
                    try {
                        Object objA0n = AbstractC93754aD.A0n(C41021Jas.class);
                        C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiHomeAiPersonaSeenStateMutation.BuilderForInput");
                        K8P k8p = (K8P) objA0n;
                        k8p.A01.A01(c58472jeA0H, "input");
                        c41610JkQ.A00.ASb(C42440K7q.A00, C42442K7s.A00, K8P.A00(k8p));
                        set.clear();
                    } catch (Exception e) {
                        if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                            throw AnonymousClass001.A0U(e);
                        }
                        throw e;
                    }
                }
                return C0Es.A00;
            case 30:
                jsk = (JSK) obj;
                C24750yX.A0G(jsk, 0);
                function12 = ((IN6) this.A00).A05;
                obj2 = jsk.A00;
                function12.invoke(obj2);
                return C0Es.A00;
            case 31:
                JZP jzp2 = (JZP) obj;
                C24750yX.A0G(jzp2, 0);
                C37445Hqm c37445Hqm2 = ((IN6) this.A00).A03;
                if (jzp2.A03 && (str = jzp2.A01) != null && str.length() != 0) {
                    AbstractC42681u7.A02(null, null, new C29022Dlk(c37445Hqm2, jzp2.A02, str, (InterfaceC09350Kg) null, 10), ViewModelKt.getViewModelScope(c37445Hqm2), 3);
                }
                return C0Es.A00;
            case 32:
                C24750yX.A0G(obj, 0);
                c37445Hqm = ((IN6) this.A00).A03;
                Set set2 = c37445Hqm.A03;
                set2.add(obj);
                if (set2.size() >= 10) {
                    set = c37445Hqm.A03;
                    if (!set.isEmpty()) {
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC22352AkD.A1P(obj);
                i = ((IO5) this.A00).A03;
                return Integer.valueOf(i);
            case 34:
                c27806D5g = ((IO5) this.A00).A05;
                str4 = null;
                c27806D5g.A04(str4);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((C1075453g) this.A00).A00();
                return C0Es.A00;
            case 36:
                C38416IKn c38416IKn = (C38416IKn) this.A00;
                function12 = c38416IKn.A01;
                obj2 = c38416IKn.A00;
                function12.invoke(obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                String.valueOf(((C38543IPk) this.A00).A03.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                IN7 in7 = (IN7) this.A00;
                C27806D5g c27806D5g3 = in7.A01;
                String.valueOf(in7.A02.A01);
                c27806D5g3.A05(in7.A03);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                IN7 in72 = (IN7) this.A00;
                Function2 function22 = in72.A04;
                Object objValueOf2 = Integer.valueOf(in72.A00);
                C39458IpM c39458IpM2 = in72.A02;
                function22.invoke(objValueOf2, c39458IpM2);
                in72.A01.A06(String.valueOf(c39458IpM2.A01), in72.A03);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function1 = ((C38417IKo) this.A00).A01;
                function1.invoke(null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
            default:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC22353AkE.A0q(AbstractC18130li.A0Q((CharSequence) this.A00));
            case 44:
                String str9 = (String) obj;
                C24750yX.A0G(str9, 0);
                Cxg cxg = ((C23058AwG) this.A00).A06;
                if (cxg != null) {
                    C23143Axu c23143Axu = (C23143Axu) cxg.A00.A0J.getValue();
                    C28552Dcg c28552Dcg = ((BQV) c23143Axu.A0D.getValue()).A04;
                    if (str9.equals(c28552Dcg != null ? c28552Dcg.A00 : null)) {
                        C27862DAx c27862DAx = (C27862DAx) C273418w.A0D(c23143Axu.A06);
                        C2ON c2on = c23143Axu.A02;
                        String str10 = C23143Axu.A00(c23143Axu).A0I;
                        String strValueOf = String.valueOf(c23143Axu.A07.A01);
                        String str11 = C23143Axu.A00(c23143Axu).A0H;
                        String str12 = ((AiBotImmersiveRepository) C273418w.A0D(c23143Axu.A05)).A06;
                        boolean zA1P = AnonymousClass001.A1P(C23143Axu.A00(c23143Axu).A0e ? 1 : 0, 1);
                        boolean z2 = C23143Axu.A00(c23143Axu).A00();
                        long jA02 = C27862DAx.A02(str10);
                        long jA01 = C27862DAx.A01(strValueOf);
                        if (strValueOf == null) {
                            str11 = null;
                        }
                        C27862DAx.A05(c2on, c27862DAx, Long.valueOf(jA02), Long.valueOf(jA01), "voice_screen_image_xma_rendered", str11, str12, C27862DAx.A04(true, zA1P, z2), C05A.A0E(), 0);
                    }
                }
                return C0Es.A00;
            case 46:
                C39421Iol.A01((C39421Iol) this.A00).A00(null);
                return C0Es.A00;
            case 47:
                IRZ irz = (IRZ) this.A00;
                C39460IpP c39460IpP = irz.A01;
                C0WF c0wf = irz.A02;
                C0WF c0wf2 = irz.A03;
                C24750yX.A0I(c0wf, c0wf2);
                InterfaceC880948m interfaceC880948m = c39460IpP.A00;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c39460IpP.A00 = null;
                c39460IpP.A00 = AbstractC42681u7.A02(null, null, new C43336Kdd(c0wf2, c39460IpP, c0wf, (InterfaceC09350Kg) null, 11), LifecycleOwnerKt.getLifecycleScope(c39460IpP), 3);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C39460IpP c39460IpP2 = ((IRZ) this.A00).A01;
                InterfaceC880948m interfaceC880948m2 = c39460IpP2.A00;
                if (interfaceC880948m2 != null) {
                    interfaceC880948m2.ADv(null);
                }
                c39460IpP2.A00 = null;
                return C0Es.A00;
            case 49:
                return ((IOU) this.A00).A00;
        }
    }
}
