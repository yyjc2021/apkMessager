package com.facebook.surveyplatform.remix.p113ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36437HSs;
import p000X.AbstractC48312Ay;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.C09V;
import p000X.C0DX;
import p000X.C38368IIr;
import p000X.C41681s6;
import p000X.C41804Jnv;
import p000X.C5ET;
import p000X.DialogC39085Ifw;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.DialogInterfaceOnDismissListenerC42103JvW;
import p000X.DialogInterfaceOnKeyListenerC42108Jvb;
import p000X.ITW;
import p000X.InterfaceC876245z;
import p000X.JSu;
import p000X.JYO;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class RemixComponentPopupModalFragment extends AbstractC48312Ay implements InterfaceC876245z {
    public JSu A00;
    public JYO A01;
    public DialogC39085Ifw A02;
    public LithoView A03;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        DialogC39085Ifw dialogC39085Ifw = new DialogC39085Ifw(this);
        this.A02 = dialogC39085Ifw;
        dialogC39085Ifw.setOnKeyListener(new DialogInterfaceOnKeyListenerC42108Jvb(this, 2));
        C5ET.A00(this.A02);
        Window window = this.A02.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        A0u(false);
        return this.A02;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        C41804Jnv c41804Jnv = new C41804Jnv(getContext());
        c41804Jnv.A0C(false);
        c41804Jnv.A03(2132031378);
        c41804Jnv.A02(2132031358);
        c41804Jnv.A05(DialogInterfaceOnClickListenerC42096JvP.A00(this, 37), 2132031376);
        c41804Jnv.A04(DialogInterfaceOnClickListenerC42096JvP.A00(this, 36), 2132031369);
        c41804Jnv.A01();
        return true;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-1683515332);
        super.onActivityCreated(bundle);
        DialogC39085Ifw dialogC39085Ifw = this.A02;
        if (dialogC39085Ifw != null) {
            dialogC39085Ifw.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(this, 9));
        }
        if (this.A02 == null || this.A00 == null || this.A01 == null) {
            i = -573280171;
        } else {
            C41681s6 c41681s6A0j = AbstractC36437HSs.A0j(this);
            LithoView lithoView = (LithoView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b12da);
            this.A03 = lithoView;
            int i2 = this.A00.A00;
            ITW itw = new ITW();
            C38368IIr c38368IIr = new C38368IIr(itw, c41681s6A0j, 0, i2);
            String[] strArr = {"dialog", "surveyArchitect", "surveyStyle"};
            c38368IIr.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            c38368IIr.A02 = bitSetA1D;
            c38368IIr.A01 = itw;
            c38368IIr.A00 = c41681s6A0j;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            itw.A04 = this.A01;
            bitSetA1D.set(1);
            itw.A03 = this.A00;
            bitSetA1D.set(2);
            itw.A02 = this.A02;
            bitSetA1D.set(0);
            AbstractC88894Cm.A03(bitSetA1D, strArr);
            c38368IIr.A0D();
            lithoView.A10(c38368IIr.A01);
            i = 2120668170;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1987820536);
        super.onCreate(bundle);
        A0q(2, C01942._name_removed__res_0x7f1f051a);
        setRetainInstance(true);
        A0u(false);
        C0DX.A08(-1802150763, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-967842623);
        View viewInflate = layoutInflater.inflate(2132674249, viewGroup);
        C0DX.A08(-670244269, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1997756005);
        if (this.mDialog != null) {
            C09V.A03(this);
            if (this.mRetainInstance) {
                this.mDialog.setDismissMessage(null);
            }
        }
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null && (activity instanceof RemixSurveyDialogActivity)) {
            activity.finish();
        }
        C0DX.A08(-225260287, iA02);
    }
}
