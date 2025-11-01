package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.fbpay.hub.paymentmethods.api.FbPayCreditCard;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentMethod;
import com.google.common.collect.ImmutableList;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hav */
/* loaded from: classes8.dex */
public final class C36646Hav extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2165$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36646Hav(int i, Object obj, Object obj2) {
        super(1);
        this.f2165$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static C36646Hav A00(Object obj, Object obj2, int i) {
        return new C36646Hav(i, obj, obj2);
    }

    private final void A01() {
        InterfaceC44488KxV interfaceC44488KxV = ((IK8) this.A01).A00;
        if (interfaceC44488KxV.ADT()) {
            C2JG c2jg = (C2JG) this.A00;
            boolean zA1Y = AbstractC165627oS.A1Y(c2jg);
            C39406IoW c39406IoW = new C39406IoW();
            c39406IoW.A00 = zA1Y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC44488KxV.ASX(c39406IoW);
            c2jg.A05(C43854KmQ.A00);
        }
    }

    private final void A02(List list) {
        AbstractC40110J0z c39524IqR;
        C24750yX.A0G(list, 0);
        C39656Isk c39656Isk = (C39656Isk) this.A01;
        C41805Jnw.A01(c39656Isk.A06, "camera_roll_image_selected");
        C37455Hqz c37455Hqz = c39656Isk.A0A;
        if (c37455Hqz == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        ImagineSuggestion imagineSuggestion = (ImagineSuggestion) this.A00;
        JZV jzv = (JZV) AbstractC12100Xa.A0V(list);
        if (jzv != null) {
            Integer num = jzv.A02;
            Integer num2 = C0RG.A00;
            if (num == num2 && imagineSuggestion != null) {
                C37455Hqz.A05(c37455Hqz, C39521IqO.A00);
                String str = imagineSuggestion.A08;
                int i = c37455Hqz.A00;
                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayListA0u.add(new C41754Jmz(null, null, num2, null));
                }
                JZE jze = new JZE(str, arrayListA0u, i, false);
                C37455Hqz.A0B(c37455Hqz, str, str, false, imagineSuggestion.A0C);
                C37455Hqz.A04(c37455Hqz, new C39509IqC(jze, str, false, true), false);
                String str2 = imagineSuggestion.A09;
                AbstractC42681u7.A02(null, AbstractC42501to.A00, new C43316Kd8(c37455Hqz, imagineSuggestion.A03, str2, str, C24750yX.A03(jzv.A00), null, 1), ViewModelKt.getViewModelScope(c37455Hqz), 2);
                return;
            }
            if (num == num2) {
                c37455Hqz.A05.A03();
                c39524IqR = new C39524IqR(new MediaEditParams(null, null, null, null, C0RG.A0N, C0RG.A0C, "", C24750yX.A03(jzv.A00), null, null, null, null, null, C17700kr.A00, false, false), false);
            } else {
                if (num != C0RG.A01) {
                    return;
                }
                String strA03 = C24750yX.A03(jzv.A00);
                Integer num3 = jzv.A03;
                int iIntValue = num3 != null ? num3.intValue() : -1;
                Integer num4 = jzv.A01;
                int iIntValue2 = num4 != null ? num4.intValue() : -1;
                C39518IqL c39518IqL = new C39518IqL();
                c39518IqL.A02 = strA03;
                c39518IqL.A01 = iIntValue;
                c39518IqL.A00 = iIntValue2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39524IqR = c39518IqL;
            }
            C37455Hqz.A05(c37455Hqz, c39524IqR);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:537:0x0017, code lost:
    
        if (((p000X.JYC) r21.A01).A03.A04.getValue() != p000X.EnumC39778Iul.A03) goto L538;
     */
    /* JADX WARN: Removed duplicated region for block: B:566:0x008d A[PHI: r1
      0x008d: PHI (r1v130 java.lang.String) = (r1v129 java.lang.String), (r1v143 java.lang.String) binds: [B:563:0x0086, B:565:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:611:0x01fd  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        C1075453g c1075453g;
        Function0 function0;
        String str;
        KKK kkk;
        C41859Jqf c41859Jqf;
        EnumC39834Ivf enumC39834Ivf;
        Object obj2;
        Object obj3;
        Object obj4;
        Function1 function1;
        Object obj5;
        Function0 function02;
        C39456IpK c39456IpK;
        boolean z;
        IOV iov;
        KKK kkk2;
        Integer num;
        Object obj6 = obj;
        switch (this.f2165$t) {
            case 0:
                NPO npo = (NPO) obj6;
                if (!NPO.A07(npo)) {
                    return new MutableLiveData(NPO.A00(npo, null));
                }
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                Object obj7 = npo.A01;
                if (obj7 != null) {
                    linkedHashSetA1B.add(obj7);
                }
                Map map = ((MZW) this.A01).A03;
                Object obj8 = map.get("target_operation");
                C24750yX.A0K(obj8, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj8;
                Object objA0E = map.get("ptt_payload");
                if (objA0E == null) {
                    objA0E = C05A.A0E();
                }
                Map mapUnmodifiableMap = Collections.unmodifiableMap(NHS.A01((Bundle) this.A00));
                C24750yX.A0C(mapUnmodifiableMap);
                NCU ncuA0D = C95914eP.A0D();
                C24750yX.A0C(ncuA0D);
                N0O n0oA0A = C95914eP.A0A();
                C24750yX.A0C(n0oA0A);
                NM4 nm4 = C95914eP.A0A().A01;
                C24750yX.A0C(nm4);
                C24750yX.A0G(str2, 1);
                C46905MVr c46905MVrA00 = AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4), linkedHashSetA1B), objA0E, str2, null, null, null, null, mapUnmodifiableMap, linkedHashSetA1B);
                NOo nOoA03 = C95914eP.A03();
                C24750yX.A0C(nOoA03);
                M7S m7sA02 = NHU.A02(nOoA03, n0oA0A, ncuA0D, c46905MVrA00);
                NKp.A03(m7sA02);
                C45036LLe c45036LLe = ((NKp) m7sA02).A03;
                C24750yX.A0C(c45036LLe);
                return c45036LLe;
            case 1:
                C40285J8f c40285J8f = (C40285J8f) obj6;
                C99424kh c99424kh = (C99424kh) this.A00;
                C24750yX.A0F(c40285J8f);
                ImmutableList immutableList = c40285J8f.A04;
                ArrayList<FbPayPaymentMethod> arrayListA0y = AbstractC22356AkH.A0y(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    FbPayCreditCard fbPayCreditCard = ((FbPayPaymentMethod) next).A03;
                    if (fbPayCreditCard == null || !fbPayCreditCard.A0J || (c99424kh != null && C18N.A1X(c99424kh.A00, 36311728008990527L))) {
                        arrayListA0y.add(next);
                    }
                }
                ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0y);
                for (FbPayPaymentMethod fbPayPaymentMethod : arrayListA0y) {
                    C24750yX.A0F(fbPayPaymentMethod);
                    arrayListA1S.add(AbstractC47416Mhl.A00(fbPayPaymentMethod));
                }
                if (!arrayListA1S.isEmpty()) {
                    return arrayListA1S;
                }
                ImmutableList immutableList2 = c40285J8f.A03;
                if (immutableList2 == null) {
                    return C17700kr.A00;
                }
                ArrayList<FbPayPaymentMethod> arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it2 = immutableList2.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    FbPayCreditCard fbPayCreditCard2 = ((FbPayPaymentMethod) next2).A03;
                    if (fbPayCreditCard2 == null || !fbPayCreditCard2.A0J) {
                        arrayListA0t.add(next2);
                    }
                }
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t);
                for (FbPayPaymentMethod fbPayPaymentMethod2 : arrayListA0t) {
                    C24750yX.A0F(fbPayPaymentMethod2);
                    arrayListA1S2.add(AbstractC47416Mhl.A00(fbPayPaymentMethod2));
                }
                return arrayListA1S2;
            case 2:
                C49412Fr c49412Fr = (C49412Fr) obj6;
                C24750yX.A0G(c49412Fr, 0);
                c49412Fr.A01 = true;
                C49352Fl c49352Fl = (C49352Fl) this.A00;
                C36645Hau c36645Hau = (C36645Hau) this.A01;
                c49352Fl.A00 = false;
                c49412Fr.A02(C36628Had.A00(c36645Hau, 3), new Object[]{c36645Hau.A03});
                C0Es c0Es = C0Es.A00;
                c49412Fr.A02(new C36627Hac(14, c49352Fl, c36645Hau), new Object[]{c0Es});
                c49412Fr.A02(C44031KpT.A00, new Object[]{c0Es});
                c49412Fr.A03(new HT6(c36645Hau, 33), new Object[0]);
                return C0Es.A00;
            case 3:
                C24750yX.A0G(obj6, 0);
                c41859Jqf = ((MDCoreDeltaHandlingOrchestrator) this.A01).A08;
                enumC39834Ivf = EnumC39834Ivf.A04;
                C41859Jqf.A00(c41859Jqf, enumC39834Ivf);
                obj2 = this.A00;
                obj3 = obj6;
                AbstractC22352AkD.A1V(obj2, obj3);
                return C0Es.A00;
            case 4:
                c41859Jqf = ((MDCoreDeltaHandlingOrchestrator) this.A01).A08;
                enumC39834Ivf = EnumC39834Ivf.A03;
                C41859Jqf.A00(c41859Jqf, enumC39834Ivf);
                obj2 = this.A00;
                obj3 = obj6;
                AbstractC22352AkD.A1V(obj2, obj3);
                return C0Es.A00;
            case 5:
                J2V j2v = (J2V) obj6;
                C24750yX.A0G(j2v, 0);
                Integer num2 = j2v.A00;
                obj4 = j2v;
                if (num2 != C0RG.A00) {
                    function1 = (Function1) this.A00;
                    obj5 = null;
                    function1.invoke(obj5);
                    return C0Es.A00;
                }
                obj2 = this.A01;
                obj3 = obj4;
                AbstractC22352AkD.A1V(obj2, obj3);
                return C0Es.A00;
            case 6:
                MDCoreDeltaHandlingOrchestrator.A02((EnumC39901Iwk) this.A00, (MDCoreDeltaHandlingOrchestrator) this.A01, C43504KgX.A00, true);
                return C0Es.A00;
            case 7:
                C24750yX.A0G(obj6, 0);
                try {
                    AbstractC22352AkD.A1V(this.A00, obj6);
                    return C0Es.A00;
                } finally {
                    ((MDCoreResnapshotHandler) this.A01).A03.set(false);
                }
            case 8:
                JQx jQx = (JQx) this.A00;
                ConnectivityManager.NetworkCallback networkCallback = jQx.A00;
                obj4 = obj6;
                if (networkCallback != null) {
                    C07260Aa.A00(C65882yc.A02).remove(networkCallback);
                    jQx.A00 = null;
                    obj4 = obj6;
                }
                obj2 = this.A01;
                obj3 = obj4;
                AbstractC22352AkD.A1V(obj2, obj3);
                return C0Es.A00;
            case 9:
                JQx jQx2 = (JQx) this.A00;
                ConnectivityManager.NetworkCallback networkCallback2 = jQx2.A00;
                if (networkCallback2 != null) {
                    C07260Aa.A00(C65882yc.A02).remove(networkCallback2);
                    jQx2.A00 = null;
                }
                AbstractC22352AkD.A1V(this.A01, obj6);
                return C0Es.A00;
            case 12:
                ((InterfaceC44488KxV) this.A00).ASX(C39407IoX.A00);
                function02 = ((KKP) this.A01).A02;
                if (function02 != null) {
                    function02.invoke();
                }
                return C0Es.A00;
            case 13:
                A01();
                return C0Es.A00;
            case 14:
                if (AbstractC165627oS.A1Y((C2JG) this.A01)) {
                    AbstractC41131Jcg.A01((Context) this.A00);
                }
                return C0Es.A00;
            case 15:
                AbstractC22355AkG.A0g(obj6).A02(new C36627Hac(20, this.A00, this.A01), AbstractC22352AkD.A1a());
                return C0Es.A00;
            case 16:
                C112665Pu c112665Pu = (C112665Pu) obj6;
                C24750yX.A0G(c112665Pu, 0);
                int action = c112665Pu.A00().getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        c1075453g = (C1075453g) this.A00;
                        AbstractC42311tU.A00();
                        InterfaceC44551KyX interfaceC44551KyX = (InterfaceC44551KyX) c1075453g.A00;
                        if (interfaceC44551KyX != null && interfaceC44551KyX.BV1()) {
                            AbstractC42311tU.A00();
                            InterfaceC44551KyX interfaceC44551KyX2 = (InterfaceC44551KyX) c1075453g.A00;
                            if (interfaceC44551KyX2 != null) {
                                interfaceC44551KyX2.cancel();
                            }
                        }
                        function0 = ((C38435ILg) this.A01).A01.A01;
                    }
                    return false;
                }
                c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                InterfaceC44551KyX interfaceC44551KyX3 = (InterfaceC44551KyX) c1075453g.A00;
                if (interfaceC44551KyX3 != null && interfaceC44551KyX3.BV1()) {
                    AbstractC42311tU.A00();
                    InterfaceC44551KyX interfaceC44551KyX4 = (InterfaceC44551KyX) c1075453g.A00;
                    if (interfaceC44551KyX4 != null) {
                        interfaceC44551KyX4.cancel();
                    }
                }
                function0 = ((C38435ILg) this.A01).A01.A00;
                c1075453g.A01(function0.invoke());
                AbstractC42311tU.A00();
                InterfaceC44551KyX interfaceC44551KyX5 = (InterfaceC44551KyX) c1075453g.A00;
                if (interfaceC44551KyX5 != null) {
                    interfaceC44551KyX5.start();
                }
                return false;
            case 17:
                ((InterfaceC55860RrE) this.A01).AE0((InterfaceC50405ORe) ((C03G) this.A00).element);
                return C0Es.A00;
            case 18:
                C41974Jss c41974Jss = (C41974Jss) obj6;
                C24750yX.A0G(c41974Jss, 0);
                C41974Jss c41974Jss2 = (C41974Jss) this.A00;
                return C41974Jss.A00(c41974Jss2.A00, c41974Jss2.A01, c41974Jss.A02, c41974Jss.A04, c41974Jss.A03, C42021Jtx.A05(c41974Jss.A06, c41974Jss2.A06), c41974Jss.A05);
            case 19:
                int i = ((C38506INz) this.A01).A01;
                List list = (List) this.A00;
                if (i < list.size()) {
                    return list.get(i);
                }
                return null;
            case 20:
                C39456IpK c39456IpK2 = ((IPT) this.A01).A00;
                String str3 = c39456IpK2.A03;
                if (str3 != null) {
                    C2H4 c2h4 = (C2H4) this.A00;
                    Long.parseLong(c39456IpK2.A07);
                    C09a.A00().A0A().A0B(c2h4.A00.A0C, AbstractC93734aB.A0D(AbstractC93734aB.A0F(str3)));
                }
                return C0Es.A00;
            case 21:
                c39456IpK = (C39456IpK) this.A00;
                z = false;
                if (c39456IpK != null) {
                    AbstractC22354AkF.A1Y(c39456IpK, ((C38490INj) this.A01).A07, z);
                    String str4 = c39456IpK.A07;
                    if (str4 != null) {
                        Long.parseLong(str4);
                    }
                }
                return C0Es.A00;
            case 22:
                c39456IpK = (C39456IpK) this.A00;
                z = true;
                if (c39456IpK != null) {
                }
                return C0Es.A00;
            case 23:
                if (!((C38501INu) this.A01).A09) {
                    ((C36894Hf4) this.A00).A07();
                }
                return C0Es.A00;
            case 24:
                C27629Cyv c27629Cyv = (C27629Cyv) obj6;
                if (c27629Cyv != null) {
                    ((D8V) this.A01).A07.invoke(c27629Cyv.A01);
                }
                function02 = (Function0) this.A00;
                function02.invoke();
                return C0Es.A00;
            case 25:
                function1 = ((C37301Hmq) this.A01).A02;
                if (function1 != null) {
                    obj5 = this.A00;
                    function1.invoke(obj5);
                }
                return C0Es.A00;
            case 26:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj6);
                if (((C38557IPy) this.A01).A02 != null) {
                    AbstractC165607oQ.A1O(((C479229a) this.A00).A06);
                    c4b5A0F.A00();
                }
                return C0Es.A00;
            case 27:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A02;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case 28:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A03;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case 29:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A04;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case 30:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A05;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case 31:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A06;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case 32:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A07;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A01;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case 34:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A0C;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A0N;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case 36:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A0Y;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A0j;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A0u;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A15;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A1G;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iov = (IOV) this.A01;
                kkk2 = (KKK) this.A00;
                num = C0RG.A1O;
                IOV.A05(kkk2, iov.A00, num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Object obj9 = ((C0AW) obj6).value;
                boolean z2 = obj9 instanceof C0AK;
                Object obj10 = obj9;
                if (z2) {
                    obj10 = null;
                }
                ImagineVideoResponse.Success success = obj10 instanceof ImagineVideoResponse.Success ? (ImagineVideoResponse.Success) obj10 : null;
                if (!(!z2) || success == null) {
                    ((InterfaceC44492KxZ) this.A00).onFailure(C0AW.A00(obj9));
                } else {
                    ImagineVideoGeneration imagineVideoGeneration = success.A00;
                    String str5 = imagineVideoGeneration.A05;
                    String str6 = imagineVideoGeneration.A06;
                    if (str6 == null) {
                        str6 = imagineVideoGeneration.A04;
                        String str7 = str6 != null ? str6 : "";
                        String str8 = imagineVideoGeneration.A08;
                        EnumC39826IvX enumC39826IvX = EnumC39826IvX.A07;
                        EnumC40013Iyc enumC40013Iyc = EnumC40013Iyc.A02;
                        ImagineVideoParams imagineVideoParams = (ImagineVideoParams) this.A01;
                        Integer num3 = imagineVideoParams.A04;
                        Integer numValueOf = Integer.valueOf(num3 != null ? num3.intValue() : -1);
                        Integer num4 = imagineVideoParams.A03;
                        C03R c03rA0y = C18O.A0y(numValueOf, num4 != null ? num4.intValue() : -1);
                        String str9 = imagineVideoGeneration.A04;
                        if (str9 == null) {
                            str9 = "";
                        }
                        ((InterfaceC44492KxZ) this.A00).onSuccess(new C42816KMn(C24750yX.A07(AbstractC41136Jcl.A01(new C40966JZv(null, enumC39826IvX, enumC40013Iyc, str5, str7, str8, null, null, null, null, str9, null, null, c03rA0y, false), true)), TSj.A03(C05A.A0E())));
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                InterfaceC44395Kvy interfaceC44395Kvy = (InterfaceC44395Kvy) obj6;
                C24750yX.A0G(interfaceC44395Kvy, 0);
                Fragment fragment = (Fragment) this.A01;
                AbstractC41823JoG.A00(fragment).A05(true);
                if (((C40963JZs) this.A00).A00 != null) {
                    C39570IrK c39570IrKA01 = AbstractC41823JoG.A01(fragment);
                    InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(c39570IrKA01.requireActivity());
                    View view = c39570IrKA01.mView;
                    inputMethodManagerA07.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
                } else {
                    interfaceC44395Kvy.CGj();
                }
                return C0Es.A00;
            case 44:
                JR0 jr0 = (JR0) obj6;
                C24750yX.A0G(jr0, 0);
                ImagineCanvasParams imagineCanvasParams = (ImagineCanvasParams) this.A00;
                jr0.A01 = imagineCanvasParams.A0P ? new LES(null, false, false) : C49953O5q.A00;
                jr0.A00 = EnumC36980HgU.A03;
                C39646Isa c39646Isa = (C39646Isa) this.A01;
                Function1 function12 = c39646Isa.A05;
                if (function12 != null) {
                    Function1 function13 = c39646Isa.A04;
                    if (function13 != null) {
                        Function0 function03 = c39646Isa.A03;
                        if (function03 != null) {
                            InterfaceC44183KsR interfaceC44183KsR = c39646Isa.A01;
                            Function0 function04 = c39646Isa.A02;
                            if (function04 != null) {
                                return AbstractC41823JoG.A02(imagineCanvasParams, interfaceC44183KsR, function03, function04, function12, function13);
                            }
                            str = "onCloseContainer";
                        } else {
                            str = "onDestroy";
                        }
                    } else {
                        str = "onMEmuOnboardingResult";
                    }
                } else {
                    str = "onResult";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 45:
                JR0 jr02 = (JR0) obj6;
                C24750yX.A0G(jr02, 0);
                jr02.A01 = C49953O5q.A00;
                jr02.A00 = EnumC36980HgU.A03;
                ImagineCanvasParams imagineCanvasParams2 = (ImagineCanvasParams) this.A00;
                C39645IsZ c39645IsZ = (C39645IsZ) this.A01;
                Function1 function14 = c39645IsZ.A04;
                if (function14 != null) {
                    Function1 function15 = c39645IsZ.A03;
                    if (function15 != null) {
                        Function0 function05 = c39645IsZ.A02;
                        if (function05 != null) {
                            return AbstractC41823JoG.A02(imagineCanvasParams2, c39645IsZ.A01, function05, C29649Dw4.A00, function14, function15);
                        }
                        str = "onDestroy";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str = "onMEmuOnboardingResult";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "onResult";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 46:
                ((AbstractC41978Jt9) this.A01).A0D(this.A00 instanceof C39517IqK ? null : C43900KnA.A00);
                return C0Es.A00;
            case 47:
                A02((List) obj6);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C39656Isk c39656Isk = (C39656Isk) this.A01;
                AnonymousClass473 anonymousClass473 = ((AbstractC41978Jt9) c39656Isk).A01;
                KP3 kp3 = c39656Isk.A09().A03;
                return new IPV((kp3 == null || (kkk = kp3.A00) == null) ? null : kkk.A01(), anonymousClass473, A00(c39656Isk, this.A00, 47), c39656Isk.A0C.A0a);
            case 49:
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = ((C39519IqM) ((AbstractC40110J0z) this.A00)).A00;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState2 = new FeedbackSuggestionPreviewState(feedbackSuggestionPreviewState != null ? feedbackSuggestionPreviewState.A00 : null, feedbackSuggestionPreviewState != null ? feedbackSuggestionPreviewState.A01 : C0RG.A01, null);
                Object obj11 = this.A01;
                return new IP8(feedbackSuggestionPreviewState2, C43750KkY.A00(obj11, 12), C36628Had.A00(obj11, 25), C42031JuB.A01());
        }
    }
}
