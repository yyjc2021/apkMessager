package com.facebook.messaging.livelocation.bindings;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.BXZ;
import p000X.BuK;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C186188pa;
import p000X.C18O;
import p000X.C271918d;
import p000X.C40725JPu;
import p000X.C41681s6;
import p000X.C41731sB;
import p000X.C93814aK;
import p000X.EnumC34131dQ;
import p000X.K09;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class LocationSharingNuxFragment extends FullScreenDialogFragment {
    public C40725JPu A00;
    public FbUserSession A01;
    public C93814aK A02;
    public final C0M4 A03 = C271918d.A00(147767);

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2041075035);
        super.onCreate(bundle);
        this.A01 = C18O.A0C().A05(this);
        C0DX.A08(201227069, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-412184768);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        Context contextRequireContext = requireContext();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
        BuK buK = new BuK();
        BXZ bxz = new BXZ(buK, c41681s6A0L, 0, 0);
        bxz.A03 = new String[]{"allowButtonText", "allowClickListener", "colorScheme", "fbUserSession", "firstHighlightRowBodyText", "firstHighlightRowIconName", "firstHighlightRowTitleText", "headerImageRes", "notNowButtonText", "notNowClickListener", "secondHighlightRowBodyText", "secondHighlightRowIconName", "secondHighlightRowTitleText", "thirdHighlightRowBodyText", "thirdHighlightRowIconName", "thirdHighlightRowTitleText", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(17);
        bxz.A02 = bitSetA1D;
        bxz.A01 = buK;
        bxz.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        BuK buK2 = bxz.A01;
        buK2.A03 = fbUserSession;
        BitSet bitSet = bxz.A02;
        bitSet.set(3);
        buK2.A00 = C01892.live_location_epd_nux_illustration;
        bitSet.set(7);
        C0M4 c0m4 = this.A03;
        c0m4.get();
        BuK buK3 = bxz.A01;
        C41731sB c41731sB = ((AbstractC88894Cm) bxz).A02;
        buK3.A0G = c41731sB.A0C(2132024739);
        bxz.A02.set(16);
        bxz.A01.A0A = c41731sB.A0C(2132024733);
        bxz.A02.set(6);
        c0m4.get();
        bxz.A01.A09 = c41731sB.A0C(2132024732);
        BitSet bitSet2 = bxz.A02;
        bitSet2.set(4);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4M;
        BuK buK4 = bxz.A01;
        buK4.A04 = enumC34131dQ;
        bitSet2.set(5);
        buK4.A0D = c41731sB.A0C(2132024736);
        bxz.A02.set(12);
        bxz.A01.A0C = c41731sB.A0C(2132024735);
        BitSet bitSet3 = bxz.A02;
        bitSet3.set(10);
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A7K;
        BuK buK5 = bxz.A01;
        buK5.A05 = enumC34131dQ2;
        bitSet3.set(11);
        buK5.A0F = c41731sB.A0C(2132024738);
        bxz.A02.set(15);
        c0m4.get();
        bxz.A01.A0E = c41731sB.A0C(2132024737);
        BitSet bitSet4 = bxz.A02;
        bitSet4.set(13);
        EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A6m;
        BuK buK6 = bxz.A01;
        buK6.A06 = enumC34131dQ3;
        bitSet4.set(14);
        buK6.A07 = migColorScheme;
        bitSet4.set(2);
        buK6.A08 = c41731sB.A0C(2132024731);
        BitSet bitSet5 = bxz.A02;
        bitSet5.set(0);
        K09 k09 = new K09(this, 69);
        BuK buK7 = bxz.A01;
        buK7.A01 = k09;
        bitSet5.set(1);
        buK7.A0B = c41731sB.A0C(2132024734);
        BitSet bitSet6 = bxz.A02;
        bitSet6.set(8);
        bxz.A01.A02 = new K09(this, 68);
        bitSet6.set(9);
        AbstractC88894Cm.A05(bitSet6, bxz.A03, 17);
        bxz.A0D();
        LithoView lithoViewA01 = LithoView.A01(contextRequireContext, bxz.A01);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.addView(lithoViewA01);
        C0DX.A08(-1941667791, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1961327600);
        C93814aK c93814aK = this.A02;
        if (c93814aK != null) {
            c93814aK.A05(-1);
            this.A02 = null;
        }
        super.onDestroyView();
        C0DX.A08(1851467455, iA02);
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C93814aK c93814aKA00 = ((C186188pa) AbstractC272018e.A05(65538)).A00(getContext());
        this.A02 = c93814aKA00;
        c93814aKA00.A02();
    }
}
