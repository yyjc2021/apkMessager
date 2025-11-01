package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.Rational;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui.MsgrCallControlsView;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.ActiveDrawerContainer;
import com.facebook.messaging.rtc.incall.impl.multiparticipant.MultiParticipantView;
import com.facebook.messaging.rtc.incall.impl.widgets.CallStatusView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qD */
/* loaded from: classes5.dex */
public final class C186548qD extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f437$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186548qD(Object obj, int i) {
        super(0);
        this.f437$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C186548qD(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:307:0x0439  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        ArrayList arrayListA0t;
        switch (this.f437$t) {
            case 0:
                ((C8GI) ((ActiveCallControls) this.A00).A12.getValue()).A0d();
                return C0Es.A00;
            case 1:
                AbstractC272018e.A05(67475);
                ActiveCallControls activeCallControls = (ActiveCallControls) this.A00;
                return new C8GI(activeCallControls.getContext(), (FbUserSession) activeCallControls.A11.getValue(), C8J1.A01(activeCallControls));
            case 2:
                return new C22690Apq(this.A00, 48);
            case 3:
                return new C197899Vl(this.A00, 0);
            case 4:
                return AbstractC175878It.A02((Fragment) this.A00, C176048Jr.__redex_internal_original_name);
            case 5:
                AbstractC272018e.A05(67476);
                C176048Jr c176048Jr = (C176048Jr) this.A00;
                return new C8HP((FbUserSession) c176048Jr.A0I.getValue(), c176048Jr.requireContext());
            case 6:
                C176178Kg c176178Kg = (C176178Kg) this.A00;
                Context context = c176178Kg.A01;
                C273318u.A05(context, 68184);
                return new C189968xA(context, c176178Kg.A02, ((AbstractC191338zW) c176178Kg).A00);
            case 7:
                C176178Kg c176178Kg2 = (C176178Kg) this.A00;
                Context context2 = c176178Kg2.A01;
                C273318u.A05(context2, 68183);
                return new C189658wZ(context2, c176178Kg2.A02, ((AbstractC191338zW) c176178Kg2).A00);
            case 8:
                return new AnonymousClass925((C176178Kg) this.A00);
            case 9:
                return new AHV((C176178Kg) this.A00);
            case 10:
                MsgrCallControlsView msgrCallControlsView = (MsgrCallControlsView) this.A00;
                Function1 function1 = msgrCallControlsView.A01;
                if (function1 != null) {
                    return function1.invoke(C8J1.A01(msgrCallControlsView));
                }
                C24750yX.A0O("presenterProvider");
                throw C0RU.createAndThrow();
            case 11:
                C8KP c8kp = (C8KP) this.A00;
                C8KP.A01(AbstractC93744aC.A09(c8kp.A07));
                AbstractC165627oS.A0d(c8kp.A02).DAQ(35);
                AbstractC165617oR.A0N(c8kp.A01).A0A(C0RG.A00);
                return C0Es.A00;
            case 12:
                C8GR c8gr = (C8GR) this.A00;
                ArrayList arrayListA0g = AbstractC12100Xa.A0g(AbstractC061004r.A0C(new InterfaceC22286Aj6[]{c8gr.B6Q(5), c8gr.B6Q(10), c8gr.B6Q(7)}));
                InterfaceC22286Aj6 interfaceC22286Aj6B6Q = c8gr.B6Q(11);
                if (interfaceC22286Aj6B6Q != null) {
                    c8gr.A0M.A00.get();
                    int size = arrayListA0g.size();
                    int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595019740154446L);
                    if (iAxI > size || iAxI < 0) {
                        iAxI = size;
                    }
                    arrayListA0g.add(iAxI, interfaceC22286Aj6B6Q);
                }
                c8gr.A0K.A00.get();
                FbUserSession fbUserSession = c8gr.A0G;
                InterfaceC22286Aj6 interfaceC22286Aj6 = (InterfaceC22286Aj6) c8gr.A0Z.A00.get();
                C24750yX.A0G(interfaceC22286Aj6, 1);
                if ((interfaceC22286Aj6 instanceof InterfaceC22106Afo) && ((InterfaceC22106Afo) interfaceC22286Aj6).BXV(fbUserSession)) {
                    InterfaceC22286Aj6 interfaceC22286Aj6B6Q2 = c8gr.B6Q(36);
                    if (interfaceC22286Aj6B6Q2 != null) {
                        arrayListA0g.clear();
                        arrayListA0g.add(interfaceC22286Aj6B6Q2);
                    }
                    InterfaceC22286Aj6 interfaceC22286Aj6B6Q3 = c8gr.B6Q(10);
                    if (interfaceC22286Aj6B6Q3 != null) {
                        arrayListA0g.add(interfaceC22286Aj6B6Q3);
                    }
                }
                arrayListA0t = new ArrayList();
                Iterator it = arrayListA0g.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    InterfaceC22286Aj6 interfaceC22286Aj62 = (InterfaceC22286Aj6) next;
                    if (interfaceC22286Aj62.BY1() && (interfaceC22286Aj62 instanceof InterfaceC22106Afo)) {
                        arrayListA0t.add(next);
                    }
                }
                return arrayListA0t;
            case 13:
                List listA1F = AbstractC16250gj.A1F(((C8GR) this.A00).B6Q(5));
                arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : listA1F) {
                    InterfaceC22286Aj6 interfaceC22286Aj63 = (InterfaceC22286Aj6) obj;
                    if (interfaceC22286Aj63.BY1() && (interfaceC22286Aj63 instanceof InterfaceC22106Afo)) {
                        arrayListA0t.add(obj);
                    }
                }
                return arrayListA0t;
            case 14:
                AbstractC272018e.A05(67462);
                ActiveDrawerContainer activeDrawerContainer = (ActiveDrawerContainer) this.A00;
                String strA01 = C8J1.A01(activeDrawerContainer);
                Class[] clsArr = CoordinatorLayout.A0M;
                return new C176168Kf(activeDrawerContainer.getContext(), activeDrawerContainer.A0B, strA01);
            case 15:
                C176168Kf c176168Kf = (C176168Kf) this.A00;
                Context context3 = c176168Kf.A00;
                C273318u.A05(context3, 68183);
                return new C189658wZ(context3, c176168Kf.A01, ((AbstractC191338zW) c176168Kf).A00);
            case 16:
                return new C1q9(((C8J7) this.A00).A0H);
            case 17:
                AbstractC272018e.A05(67686);
                return new C141316jM(((C8GS) this.A00).A01);
            case 18:
                AbstractC272018e.A05(68130);
                C8I7 c8i7 = (C8I7) this.A00;
                return new C8IB(c8i7.A0C, c8i7.A0B);
            case 19:
                return new AnonymousClass925((C176158Ke) this.A00);
            case 20:
                AbstractC272018e.A05(147951);
                View view = (View) this.A00;
                return new C176228Kp(AbstractC175878It.A01(view, "FullscreenInstructionView"), view.getContext());
            case 21:
                return AbstractC29061Hl.A06(AbstractC175878It.A01((View) this.A00, "MultiParticipantView"), 67894);
            case 22:
                return C8J1.A01((View) this.A00);
            case 23:
                AbstractC272018e.A05(67448);
                MultiParticipantView multiParticipantView = (MultiParticipantView) this.A00;
                return new C8Ki(multiParticipantView.getContext(), AbstractC175878It.A01(multiParticipantView, "MultiParticipantView"), (String) multiParticipantView.A0D.getValue());
            case 24:
                View view2 = (View) this.A00;
                FbUserSession fbUserSessionA01 = AbstractC175878It.A01(view2, "MultiParticipantView");
                Context context4 = view2.getContext();
                C24750yX.A0C(context4);
                return AbstractC29061Hl.A04(context4, fbUserSessionA01, 69057);
            case 25:
                C272118f.A01(66852);
                C24750yX.A0G(((C8Ki) this.A00).A02, 0);
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317277088002257L));
            case 26:
                return AbstractC190008xE.A00(((Boolean) ((C8Ki) this.A00).A0L.getValue()).booleanValue());
            case 27:
                C175248Fx c175248Fx = (C175248Fx) this.A00;
                Rational rational = C175248Fx.A0a;
                Context context5 = c175248Fx.A0A;
                C273318u.A05(context5, 68142);
                return new C190048xJ(c175248Fx.A0B, context5);
            case 28:
                AbstractC272018e.A05(68149);
                return new C8IO(((C8GH) this.A00).A06);
            case 29:
                Context context6 = (Context) C273318u.A05(((C8GH) this.A00).A05, 66026);
                C24750yX.A0G(context6, 1);
                return C28231Dh.A01(context6, 66480);
            case 30:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle != null) {
                    return bundle.getString("answerSource");
                }
                return null;
            case 31:
                Bundle bundle2 = ((Fragment) this.A00).mArguments;
                if (bundle2 == null) {
                    throw AnonymousClass001.A0P("args == null in RootCallFragment");
                }
                String string = bundle2.getString("localCallId");
                if (string != null) {
                    return string;
                }
                throw AnonymousClass001.A0P("LOCAL_CALL_ID not present in arguments");
            case 32:
                return AbstractC79973nY.A01(null, ((C175278Gb) this.A00).A0A, false);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return ((C8GU) this.A00).A08.invoke();
            case 34:
                return new C197899Vl(this.A00, 1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C176138Kc c176138Kc = (C176138Kc) this.A00;
                Context context7 = c176138Kc.A04;
                C273318u.A05(context7, 164107);
                return new C190388xs(c176138Kc.A05, context7);
            case 36:
                CallStatusView callStatusView = (CallStatusView) this.A00;
                return AbstractC165617oR.A0D(callStatusView.A0J).A0B(EnumC34131dQ.A1V, EnumC45771zl.SIZE_28, AbstractC165627oS.A0o(callStatusView.A0I).BOd());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                CallStatusView callStatusView2 = (CallStatusView) this.A00;
                return AbstractC165617oR.A0D(callStatusView2.A0J).A0B(EnumC34131dQ.A1U, EnumC45771zl.SIZE_28, AbstractC165627oS.A0o(callStatusView2.A0I).BOd());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC175878It.A01((View) this.A00, "CallStatusView");
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC272018e.A05(164155);
                CallStatusView callStatusView3 = (CallStatusView) this.A00;
                return new C176138Kc(callStatusView3.getContext(), (FbUserSession) callStatusView3.A0N.getValue(), C8J1.A01(callStatusView3));
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C176128Kb c176128Kb = (C176128Kb) this.A00;
                Context context8 = c176128Kb.A06;
                C273318u.A05(context8, 164107);
                return new C190388xs(c176128Kb.A07, context8);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC272018e.A05(164108);
                C176128Kb c176128Kb2 = (C176128Kb) this.A00;
                return new C1928097t(c176128Kb2.A07, c176128Kb2.A06);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((C208379uu) AbstractC272018e.A05(68131)).A00(((C176128Kb) this.A00).A06);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C8Kq) this.A00).A01 = C91U.A00();
                return C0Es.A00;
            case 44:
                return Integer.valueOf(((C176118Ka) this.A00).A0A.getResources().getDimensionPixelSize(2132344937));
            case 45:
                C176118Ka c176118Ka = (C176118Ka) this.A00;
                c176118Ka.A09 = C91U.A00();
                C176118Ka.A01(c176118Ka);
                return C0Es.A00;
            case 46:
                String strA00 = ((C100464mb) ((C8M8) this.A00).A00.A00.get()).A00();
                if (strA00 != null) {
                    z = strA00.length() == 0;
                }
                return Boolean.valueOf(!z);
            case 47:
                AbstractC272018e.A05(68217);
                C8NW c8nw = (C8NW) this.A00;
                Context context9 = c8nw.A00;
                FbUserSession fbUserSession2 = c8nw.A01;
                String str = c8nw.A0C;
                C24750yX.A0G(fbUserSession2, 0);
                return new C8O2(context9, fbUserSession2, AbstractC79973nY.A01(fbUserSession2, str, false));
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC272018e.A05(68205);
                return new C8O7(((C8NW) this.A00).A01);
            default:
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324939309013018L));
        }
    }
}
