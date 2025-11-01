package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.events.extension.eventrsvp.viewdata.uimodel.EventRsvpState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.style.layers.Property;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5k, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23364B5k extends C62082rd implements InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "EventRsvpExtensionFragment";
    public long A00;
    public long A01;
    public InterfaceC44599KzJ A02;
    public String A03;
    public String A04;
    public FbUserSession A05;
    public LithoView A06;
    public String A07;
    public final C273418w A0B = C273318u.A00(82866);
    public final C273418w A0A = C273318u.A00(82864);
    public final C273418w A08 = AbstractC22354AkF.A0V(this);
    public final C273418w A09 = C273318u.A00(69466);

    public static final void A01(C23364B5k c23364B5k) {
        String str;
        InterfaceC44599KzJ interfaceC44599KzJ = c23364B5k.A02;
        if (interfaceC44599KzJ != null) {
            interfaceC44599KzJ.D5a(((C27581Cxz) C273418w.A0D(c23364B5k.A0A)).A00().A02);
        }
        CLH[] clhArr = C25037BpS.A08;
        FbUserSession fbUserSession = c23364B5k.A05;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23364B5k.A08);
            BQZ bqz = ((C27224Cqt) C273418w.A0D(c23364B5k.A0B)).A01;
            boolean z = bqz != null ? bqz.A0A : false;
            C0M4 c0m4 = c23364B5k.A0A.A00;
            CLH clh = ((C27581Cxz) c0m4.get()).A00().A00;
            CLH clh2 = ((C27581Cxz) c0m4.get()).A00().A01;
            C18O.A1M(migColorSchemeA0o, 2, clh);
            C25037BpS c25037BpS = new C25037BpS();
            c25037BpS.A00 = fbUserSession;
            c25037BpS.A04 = migColorSchemeA0o;
            c25037BpS.A05 = z;
            c25037BpS.A03 = clh;
            c25037BpS.A02 = clh2;
            c25037BpS.A01 = c23364B5k;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LithoView lithoView = c23364B5k.A06;
            if (lithoView != null) {
                lithoView.A11(c25037BpS);
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        this.A05 = C18P.A0L(this);
        String string = requireArguments().getString("arg_parent_surface");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A04 = string;
        this.A01 = requireArguments().getLong("arg_thread_id");
        this.A00 = requireArguments().getLong("arg_event_id");
        this.A03 = requireArguments().getString("arg_community_id");
        String string2 = requireArguments().getString("arg_source");
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A07 = string2;
        C27438Cv6 c27438Cv6 = (C27438Cv6) C273418w.A0D(this.A09);
        if (this.A05 == null) {
            str = "fbUserSession";
        } else {
            String strValueOf = String.valueOf(this.A00);
            String str2 = this.A03;
            String str3 = this.A07;
            if (str3 == null) {
                str = Property.SYMBOL_Z_ORDER_SOURCE;
            } else {
                String str4 = this.A04;
                if (str4 != null) {
                    AbstractC22357AkI.A0S(c27438Cv6.A00).A02(new CommunityMessagingLoggerModel(str4.equals("thread_view") ? CO8.A0m : str4.equals("qp_banner") ? CO8.A0c : null, null, str2, null, null, null, str3, "rsvp_sheet", "event_rsvp_sheet_rendered", null, null, C18O.A0x("event_id", strValueOf)));
                    return;
                }
                str = "parentSurface";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A02 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(847901585);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A06 = lithoViewA0Q;
        C0DX.A08(-656969340, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1769379023);
        super.onResume();
        A01(this);
        C0DX.A08(1774345468, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("arg_rsvp_state", ((C27581Cxz) C273418w.A0D(this.A0A)).A00());
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("arg_rsvp_state");
            if (parcelable == null) {
                throw AnonymousClass001.A0O();
            }
            ((C27581Cxz) C273418w.A0D(this.A0A)).A01((EventRsvpState) parcelable);
        }
        C27224Cqt c27224Cqt = (C27224Cqt) C273418w.A0D(this.A0B);
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        long j = this.A00;
        long j2 = this.A01;
        C0M4 c0m4 = this.A0A.A00;
        C27581Cxz c27581Cxz = (C27581Cxz) c0m4.get();
        C24750yX.A0G(c27581Cxz, 3);
        c27224Cqt.A00 = c27581Cxz;
        if (bundle == null) {
            DGJ.A01(this, Transformations.map(((N3J) C1C7.A05(fbUserSession, 131658)).A01(j2), new C29698Dwr(j, 0)), c27224Cqt, 9);
        }
        DGL.A00(getViewLifecycleOwner(), ((C27581Cxz) c0m4.get()).A00, C29968E3j.A00(this, 29), 25);
    }
}
