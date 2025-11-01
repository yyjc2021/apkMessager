package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.activecall.RTCCallStartUpComplete;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallCreateView;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderEnd;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallRenderStart;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallViewCreatedEnd;
import com.facebook.messaging.analytics.ttrc.surface.rtccall.event.incomingcall.IncomingCallViewCreatedStart;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.rsys.call.gen.CallModel;

/* renamed from: X.97q */
/* loaded from: classes5.dex */
public final class C1927997q extends C62082rd implements InterfaceC21975AdY {
    public static final String __redex_internal_original_name = "IncomingCallFragment";
    public View A00;
    public InterfaceC22168Agw A01;
    public C97r A02;
    public C8GE A03;
    public C43961wV A04;
    public final C273418w A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final FbUserSession A0A;

    public C1927997q() {
        C273418w c273418wA00 = C273518x.A00(66011);
        this.A05 = c273418wA00;
        this.A0A = ((C19p) C273418w.A0D(c273418wA00)).A05(this);
        Integer num = C0RG.A0C;
        this.A09 = C187138rF.A00(num, this, 38);
        this.A06 = C187138rF.A00(num, this, 35);
        this.A07 = C187138rF.A00(num, this, 36);
        this.A08 = C187138rF.A01(this, 37);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C1928297w c1928297w = (C1928297w) interfaceC21880Abz;
        C24750yX.A0G(c1928297w, 0);
        InterfaceC22168Agw interfaceC22168Agw = this.A01;
        if (interfaceC22168Agw != null) {
            interfaceC22168Agw.D6A(c1928297w.A01);
        }
        InterfaceC22168Agw interfaceC22168Agw2 = this.A01;
        if (interfaceC22168Agw2 != null) {
            interfaceC22168Agw2.D3F(c1928297w.A00);
        }
        C1ON.A00().Cjl(new IncomingCallRenderStart("incoming_call/render", "_start"));
        View view = this.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        view.setVisibility(0);
        C1ON.A00().Cjl(new IncomingCallRenderEnd());
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        C8GE c8ge = this.A03;
        if (c8ge == null) {
            ((C19p) C273418w.A0D(this.A05)).A05(this);
            Context context = super.getContext();
            if (context != null) {
                String string = requireArguments().getString("local_call_id");
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                c8ge = new C8GE(context, string, C18N.A1X(C1CO.A08(), 36323887043531599L));
            } else {
                c8ge = null;
            }
            this.A03 = c8ge;
        }
        return c8ge;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1402733732);
        C24750yX.A0G(layoutInflater, 0);
        C1ON.A00().Cjl(new IncomingCallCreateView());
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e03ac, viewGroup, false);
        C0DX.A08(-1057515328, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1205540763);
        C8r3.A0R(this.A09);
        super.onDestroyView();
        C0DX.A08(-1619866301, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(2107089706);
        this.A03 = null;
        super.onDetach();
        C0DX.A08(1659219496, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(897057585);
        super.onPause();
        C0DX.A08(-1687675406, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1110866106);
        super.onStart();
        String string = requireArguments().getString("local_call_id");
        if (string == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(1422527363, iA02);
            throw illegalStateExceptionA0O;
        }
        ((C191158zE) this.A07.getValue()).A04(string, 21);
        AbstractC165627oS.A0q(string).A00(CallModel.class);
        C186958qt c186958qt = (C186958qt) this.A06.getValue();
        int iHashCode = string.hashCode();
        if (C186958qt.A09(c186958qt, Integer.valueOf(iHashCode), 16252930)) {
            C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, "notif_type", "full_screen");
            C186958qt.A04(c186958qt, iHashCode);
        }
        C1ON.A00().Cjl(new RTCCallStartUpComplete("incoming_call_full_screen"));
        C8J3 c8j3 = (C8J3) C273418w.A0D(((C176148Kd) this.A09.getValue()).A06);
        c8j3.A00 = C273418w.A01(c8j3.A01) + 700;
        C0DX.A08(-1743371064, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = C62082rd.A0U(this, R.id._name_removed__res_0x7f0b039d);
        AbstractC175878It.A02(this, __redex_internal_original_name);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36326176259595235L);
        AbstractC186988qx abstractC186988qx = AbstractC165627oS.A0q(C8J1.A02(this)).A00;
        boolean z = mobileConfigUnsafeContext.Ac4(36326176259857383L) && (!mobileConfigUnsafeContext.Ac4(36326176259922920L) || C8R2.A0K(abstractC186988qx != null ? C8QN.A01(abstractC186988qx) : null));
        C1ON.A00().Cjl(new IncomingCallViewCreatedStart("incoming_call/view_created", "_start"));
        int i = R.id._name_removed__res_0x7f0b0a62;
        if (!z) {
            i = R.id._name_removed__res_0x7f0b0a63;
        }
        C43961wV c43961wVA0e = AbstractC93754aD.A0e(this.mView, i);
        c43961wVA0e.A01();
        KeyEvent.Callback callbackA01 = c43961wVA0e.A01();
        C24750yX.A0F(callbackA01);
        InterfaceC22168Agw interfaceC22168Agw = (InterfaceC22168Agw) callbackA01;
        this.A01 = interfaceC22168Agw;
        if (interfaceC22168Agw != null) {
            interfaceC22168Agw.D0m(new C1928197v(this));
        }
        if (zAc4) {
            C43961wV c43961wVA0e2 = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b0760);
            this.A04 = c43961wVA0e2;
            c43961wVA0e2.A01();
        }
        C8r3.A0Q(this, this.A09);
        C1ON.A00().Cjl(new IncomingCallViewCreatedEnd());
    }
}
