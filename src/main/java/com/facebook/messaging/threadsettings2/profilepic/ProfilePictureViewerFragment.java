package com.facebook.messaging.threadsettings2.profilepic;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC43401vU;
import p000X.AbstractC48312Ay;
import p000X.AbstractC53282Ze;
import p000X.AbstractC76793hO;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C25126Bqt;
import p000X.C26D;
import p000X.C26u;
import p000X.C28260DSg;
import p000X.C41681s6;
import p000X.C53382Zo;
import p000X.C53402Zq;
import p000X.C93774aF;
import p000X.EnumC34121dP;
import p000X.EnumC53302Zg;
import p000X.EnumC53342Zk;
import p000X.EnumC53392Zp;
import p000X.EnumC93924aW;

/* loaded from: classes6.dex */
public final class ProfilePictureViewerFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public UserKey A01;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(requireContext());
        Window window = dialogA0y.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        Window window2 = dialogA0y.getWindow();
        if (window2 != null) {
            AbstractC272018e.A05(49152);
            C93774aF.A00(A1J(), window2, migColorSchemeA0Y.BHB(), migColorSchemeA0Y.BHB());
        }
        Window window3 = dialogA0y.getWindow();
        if (window3 != null) {
            AbstractC43401vU.A03(window3, migColorSchemeA0Y.BHB());
        }
        return dialogA0y;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(1184444832);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A01 = (UserKey) bundle2.getParcelable(AbstractC76793hO.A00(232));
            this.A00 = (FbUserSession) bundle2.getParcelable(C18M.A00(415));
        }
        if (this.A01 == null || this.A00 == null) {
            A0z();
            i = 2003304024;
        } else {
            i = -1404425232;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1776903961);
        C24750yX.A0G(layoutInflater, 0);
        Context contextRequireContext = requireContext();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
        C28260DSg c28260DSgA00 = C28260DSg.A00(this, 51);
        C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
        AbstractC22353AkE.A1G(c26uA01, migColorSchemeA0Y);
        c26uA01.A2P(new C25126Bqt(null, migColorSchemeA0Y, EnumC93924aW.A02, EnumC34121dP.A02, c28260DSgA00, null, null, null, 0, true, false, false, false));
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6A0L);
        c53402ZqA05.A2P(this.A00);
        c53402ZqA05.A2S(this.A01);
        c53402ZqA05.A2Q(AbstractC53282Ze.A05);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        C53382Zo c53382Zo = c53402ZqA05.A01;
        c53382Zo.A07 = enumC53342Zk;
        c53382Zo.A08 = enumC53342Zk;
        c53382Zo.A09 = EnumC53392Zp.A04;
        c53382Zo.A00 = 0;
        c53382Zo.A06 = EnumC53302Zg.CIRCULAR;
        c53402ZqA05.A2R(migColorSchemeA0Y);
        C53382Zo c53382ZoA2N = c53402ZqA05.A2N();
        C26u c26uA012 = C26D.A01(c41681s6A0L, null, 0);
        c26uA012.A2V();
        c26uA012.A2U();
        AbstractC165617oR.A1A(c26uA012);
        AbstractC22355AkG.A1C(c26uA012, c26uA01, c53382ZoA2N);
        LithoView lithoViewA03 = LithoView.A03(c26uA01.A00, c41681s6A0L);
        C0DX.A08(-1573147606, iA02);
        return lithoViewA03;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        int iA02 = C0DX.A02(1307336203);
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        C0DX.A08(978542540, iA02);
    }
}
