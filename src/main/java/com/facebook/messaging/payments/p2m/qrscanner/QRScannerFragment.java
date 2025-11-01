package com.facebook.messaging.payments.p2m.qrscanner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Map;
import p000X.AbstractC1072652a;
import p000X.AbstractC157367Zs;
import p000X.AbstractC16250gj;
import p000X.AbstractC165597oP;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC44921yC;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0X0;
import p000X.C18P;
import p000X.C22415AlF;
import p000X.C22595AoE;
import p000X.C24750yX;
import p000X.C4AH;
import p000X.C6HU;
import p000X.C6HV;
import p000X.C6HY;
import p000X.C6HZ;
import p000X.EnumC131556Ha;
import p000X.InterfaceC875145m;
import p000X.InterfaceC90084Ig;

/* loaded from: classes6.dex */
public final class QRScannerFragment extends SlidingSheetFullScreenDialogFragment implements InterfaceC90084Ig, C4AH {
    public FbUserSession A00;
    public C6HV A01 = C6HV.A0b;
    public Map A02;

    public static final void A06(QRScannerFragment qRScannerFragment) {
        Fragment fragmentA0a;
        View view = qRScannerFragment.mView;
        if (view != null) {
            try {
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00 != null && interfaceC875145mA00.Baj()) {
                    interfaceC875145mA00.Coi(AbstractC165597oP.A00(374), true);
                    C0X0 c0x0BjJ = qRScannerFragment.BjJ();
                    String strA00 = AbstractC93724aA.A00(182);
                    if (c0x0BjJ == null || (fragmentA0a = c0x0BjJ.A0a(strA00)) == null) {
                        return;
                    }
                    interfaceC875145mA00.Coh(strA00);
                    C0X0 c0x0BjJ2 = qRScannerFragment.BjJ();
                    if (c0x0BjJ2 != null) {
                        AbstractC22359AkK.A1D(fragmentA0a, c0x0BjJ2);
                        return;
                    }
                    return;
                }
            } catch (IllegalStateException unused) {
            }
            qRScannerFragment.A0z();
        }
    }

    @Override // p000X.InterfaceC90084Ig
    public C0X0 BjJ() {
        if (isAdded()) {
            return getChildFragmentManager();
        }
        return null;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        A06(this);
        return true;
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(977302737);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(51240243, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2022509528);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        lithoViewA0Q.setClickable(true);
        ArrayList arrayListA1D = AbstractC16250gj.A1D(C6HZ.A02);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        MontageComposerFragmentParams.Builder builder2 = new MontageComposerFragmentParams.Builder();
        builder2.A0b = true;
        builder2.A0B = C6HU.A02;
        EnumC131556Ha enumC131556Ha = EnumC131556Ha.A05;
        builder2.A07 = enumC131556Ha;
        builder2.A03(C24750yX.A07(enumC131556Ha));
        builder2.A04(arrayListA1D);
        builder2.A0E = this.A01;
        builder2.A0D = C6HY.A08;
        builder2.A0S = C22415AlF.A00(this, 37);
        builder2.A0I = AbstractC93744aC.A0R(builder);
        builder2.A0T = C22595AoE.A00(this, 15);
        MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder2.A00();
        C0X0 c0x0BjJ = BjJ();
        if (c0x0BjJ != null) {
            AbstractC157367Zs.A01(c0x0BjJ, montageComposerFragmentParamsA00, NavigationTrigger.A03("qr_code"), 0);
        }
        C0DX.A08(-1065320245, iA02);
        return lithoViewA0Q;
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View currentFocus;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return;
        }
        currentFocus.clearFocus();
        AbstractC1072652a.A01(currentFocus);
    }
}
