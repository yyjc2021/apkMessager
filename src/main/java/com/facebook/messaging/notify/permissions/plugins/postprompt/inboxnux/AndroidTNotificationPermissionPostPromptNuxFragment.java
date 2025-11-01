package com.facebook.messaging.notify.permissions.plugins.postprompt.inboxnux;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.AbstractC29301Ir;
import p000X.AbstractC43401vU;
import p000X.AbstractC44809L6o;
import p000X.BSR;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C25014Bp5;
import p000X.C26D;
import p000X.C26u;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C29T;
import p000X.C29V;
import p000X.C29X;
import p000X.C29Y;
import p000X.C41681s6;
import p000X.C43411vV;
import p000X.C4HN;
import p000X.CAZ;
import p000X.CJ9;
import p000X.COA;
import p000X.DFH;
import p000X.EnumC34131dQ;
import p000X.EnumC45451zD;
import p000X.InterfaceC879447u;
import p000X.N3U;
import p000X.NQE;

/* loaded from: classes6.dex */
public final class AndroidTNotificationPermissionPostPromptNuxFragment extends NuxFragment implements INeueNuxMilestoneFragment {
    public FbUserSession A00;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C273418w A06 = C273318u.A02(this, 132369);
    public final C273418w A07 = C27791Ba.A01(this, 132370);
    public final C273418w A08 = C273318u.A02(this, 67053);
    public final C273418w A04 = C273318u.A02(this, 66318);
    public final C273418w A05 = C273518x.A00(66066);
    public final View.OnClickListener A02 = DFH.A01(this, 64);
    public final View.OnClickListener A01 = DFH.A01(this, 63);

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return AbstractC44809L6o.A00(60);
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public void A1c(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        ((NQE) C273418w.A0D(this.A07)).A09 = getClass();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && ((InterfaceC879447u) C273418w.A0D(this.A05)).BZb()) {
            N3U n3u = (N3U) C273418w.A0D(this.A06);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            N3U.A00(n3u, "notifications_permission_granted", null);
            ((C4HN) C273418w.A0D(this.A04)).DGh();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1667502372);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(layoutInflater.getContext());
        C0DX.A08(1229755414, iA05);
        return lithoViewA0N;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = (LithoView) view;
        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
        C0M4 c0m4 = this.A03.A00;
        C18P.A11(lithoView, AbstractC22354AkF.A0i(c0m4));
        if (Build.VERSION.SDK_INT >= 35 && view.getContext().getApplicationInfo().targetSdkVersion >= 35 && (activity = getActivity()) != null && (window = activity.getWindow()) != null) {
            C43411vV.A02(window, AbstractC22354AkF.A0i(c0m4).BHB());
            AbstractC43401vU.A03(window, AbstractC22354AkF.A0i(c0m4).BHB());
        }
        C26u c26uA01 = C26D.A01(c41681s6A0O, null, 0);
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        String strA0u = AbstractC165617oR.A0u(c41681s6A0O, AbstractC22360AkL.A0q(c41681s6A0O.A0C), 2132029347);
        CAZ cazA00 = CAZ.A00(COA.A0E, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A6J;
        String strA0P = c41681s6A0O.A0P(2132029343);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BW5 bw5 = new BW5(new BT7(this.A02, this.A01, c41681s6A0O.A0P(2132029348), c41681s6A0O.A0P(2132029346), true), cazA00, null, null, strA0u, AbstractC29301Ir.A03(new BSR(enumC34131dQ, c29v, c29t, strA0P, null, null), new BSR(EnumC34131dQ.A3d, c29v, c29t, c41681s6A0O.A0P(2132029344), null, null), new BSR(EnumC34131dQ.A6h, c29v, c29t, c41681s6A0O.A0P(2132029345), null, null)), true, true);
        C29Y c29y = C29X.A02;
        lithoView.A11(AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(AbstractC22363AkO.A0K(null, EnumC45451zD.A06, 0), CJ9.A02, bw5, null, migColorSchemeA0i, false)));
        C0M4 c0m42 = this.A07.A00;
        NQE nqe = (NQE) c0m42.get();
        if (this.A00 != null) {
            nqe.A0F(AbstractC44809L6o.A00(60));
            ((NQE) c0m42.get()).A09 = getClass();
            N3U n3u = (N3U) C273418w.A0D(this.A06);
            if (this.A00 != null) {
                N3U.A00(n3u, "notifications_permission", null);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
