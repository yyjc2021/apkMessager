package com.facebook.messaging.messengerprefs.advancedcrypto.activesessions;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C25159BrQ;
import p000X.C26929Cls;
import p000X.C62112rg;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC30076E7n;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ActiveSessionsDetailMenuFragment extends MigBottomSheetDialogFragment {
    public InterfaceC30076E7n A00;
    public boolean A01;
    public PeerDevice A02;
    public InterfaceC12540aG A03;
    public String A04;

    public static final void A06(ActiveSessionsDetailMenuFragment activeSessionsDetailMenuFragment, String str) {
        InterfaceC12540aG interfaceC12540aGA0K = activeSessionsDetailMenuFragment.A03;
        if (interfaceC12540aGA0K == null) {
            interfaceC12540aGA0K = AbstractC93754aD.A0K();
            activeSessionsDetailMenuFragment.A03 = interfaceC12540aGA0K;
        }
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aGA0K, "messenger_armadillo_md_active_sessions");
        if (c62112rgA0A.isSampled()) {
            String str2 = activeSessionsDetailMenuFragment.A04;
            if (str2 != null) {
                if (str2.equals("")) {
                    return;
                }
                c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str);
                String str3 = activeSessionsDetailMenuFragment.A04;
                if (str3 != null) {
                    c62112rgA0A.A7f("flow_id", str3);
                    c62112rgA0A.Beo();
                    return;
                }
            }
            C24750yX.A0O("loggerFlowId");
            throw C0RU.createAndThrow();
        }
    }

    public final C25159BrQ A1e() {
        FbUserSession fbUserSession = this.fbUserSession;
        MigColorScheme migColorSchemeA1U = A1U();
        PeerDevice peerDevice = this.A02;
        if (peerDevice == null) {
            C24750yX.A0O("peerDevice");
            throw C0RU.createAndThrow();
        }
        C26929Cls c26929Cls = new C26929Cls(this);
        C18P.A1I(fbUserSession, migColorSchemeA1U);
        C25159BrQ c25159BrQ = new C25159BrQ();
        c25159BrQ.A01 = fbUserSession;
        c25159BrQ.A03 = migColorSchemeA1U;
        c25159BrQ.A00 = peerDevice;
        c25159BrQ.A02 = c26929Cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25159BrQ;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(994265108);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("CONTENT_PEER_DEVICE_ARG");
        if (parcelable != null) {
            this.A02 = (PeerDevice) parcelable;
            String string = bundleRequireArguments.getString("CONTENT_LOGGER_FLOW_ID_ARG");
            if (string != null) {
                this.A04 = string;
                PeerDevice peerDevice = this.A02;
                if (peerDevice == null) {
                    C24750yX.A0O("peerDevice");
                    throw C0RU.createAndThrow();
                }
                this.A01 = C18O.A1W(peerDevice.A00(), C0RG.A01);
                C0DX.A08(344875647, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1351478888;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1500493386;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-794572385);
        super.onStart();
        A06(this, "armadillo_active_sessions_info_page_open");
        C0DX.A08(-1229740460, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-83265525);
        super.onStop();
        A06(this, "armadillo_active_sessions_info_page_close");
        C0DX.A08(1843886706, iA02);
    }
}
