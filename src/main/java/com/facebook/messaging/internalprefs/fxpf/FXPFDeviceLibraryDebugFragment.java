package com.facebook.messaging.internalprefs.fxpf;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import libraries.access.src.main.base.common.FXDeviceItem;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36434HSp;
import p000X.C24750yX;
import p000X.EnumC1081956b;
import p000X.GC6;
import p000X.HEZ;
import p000X.MHI;
import p000X.NEm;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class FXPFDeviceLibraryDebugFragment extends FbFragmentActivity {
    public final FXPFDeviceLibraryDebugFragment A01 = this;
    public final LinearLayout.LayoutParams A02 = new LinearLayout.LayoutParams(-1, -2);
    public final LinearLayout.LayoutParams A00 = new LinearLayout.LayoutParams(-2, -2);

    public static final FbLinearLayout A1A(FXPFDeviceLibraryDebugFragment fXPFDeviceLibraryDebugFragment, String str, List list) {
        String strName;
        FXPFDeviceLibraryDebugFragment fXPFDeviceLibraryDebugFragment2 = fXPFDeviceLibraryDebugFragment.A01;
        String strA00 = AbstractC36434HSp.A00(6);
        C24750yX.A0K(fXPFDeviceLibraryDebugFragment2, strA00);
        FbLinearLayout fbLinearLayout = new FbLinearLayout(fXPFDeviceLibraryDebugFragment2);
        fbLinearLayout.setOrientation(1);
        C24750yX.A0K(fXPFDeviceLibraryDebugFragment2, strA00);
        View view = new View(fXPFDeviceLibraryDebugFragment2);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, 4));
        view.setBackgroundResource(C01872._name_removed__res_0x7f180188);
        fbLinearLayout.addView(view);
        LinearLayout.LayoutParams layoutParams = fXPFDeviceLibraryDebugFragment.A00;
        C24750yX.A0K(fXPFDeviceLibraryDebugFragment2, strA00);
        FbTextView fbTextView = new FbTextView(fXPFDeviceLibraryDebugFragment2);
        fbTextView.setText(str);
        fbTextView.setLayoutParams(layoutParams);
        fbTextView.setTypeface(null, 1);
        fbLinearLayout.addView(fbTextView);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FXDeviceItem fXDeviceItem = (FXDeviceItem) it.next();
                MHI mhi = fXDeviceItem.A03;
                if (mhi == null || (strName = mhi.name()) == null) {
                    strName = "NULL";
                }
                String str2 = fXDeviceItem.A02;
                fbLinearLayout.addView(fXPFDeviceLibraryDebugFragment.A1B(strName, str2 != null ? str2 : "NULL"));
                Long l = fXDeviceItem.A01;
                if (l != null) {
                    fbLinearLayout.addView(fXPFDeviceLibraryDebugFragment.A1B("CREATED_TIMESTAMP", String.valueOf(l)));
                }
            }
        }
        return fbLinearLayout;
    }

    private final FbLinearLayout A1B(String str, String str2) {
        FXPFDeviceLibraryDebugFragment fXPFDeviceLibraryDebugFragment = this.A01;
        String strA00 = AbstractC36434HSp.A00(6);
        C24750yX.A0K(fXPFDeviceLibraryDebugFragment, strA00);
        FbLinearLayout fbLinearLayout = new FbLinearLayout(fXPFDeviceLibraryDebugFragment);
        fbLinearLayout.setOrientation(0);
        fbLinearLayout.setLayoutParams(this.A02);
        String strA0M = AbstractC10760Rg.A0M(str, ':');
        LinearLayout.LayoutParams layoutParams = this.A00;
        C24750yX.A0K(fXPFDeviceLibraryDebugFragment, strA00);
        FbTextView fbTextView = new FbTextView(fXPFDeviceLibraryDebugFragment);
        fbTextView.setText(strA0M);
        fbTextView.setLayoutParams(layoutParams);
        fbTextView.setTypeface(null, 1);
        fbLinearLayout.addView(fbTextView);
        C24750yX.A0K(fXPFDeviceLibraryDebugFragment, strA00);
        FbTextView fbTextView2 = new FbTextView(fXPFDeviceLibraryDebugFragment);
        fbTextView2.setText(str2);
        fbTextView2.setLayoutParams(layoutParams);
        fbLinearLayout.addView(fbTextView2);
        return fbLinearLayout;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0256);
        Toolbar toolbar = (Toolbar) A2e(R.id._name_removed__res_0x7f0b1731);
        toolbar.A0S(getTitle().toString());
        toolbar.A0P(ViewOnClickListenerC34510Gai.A00(this, 54));
        this.A02.setMargins(32, 8, 4, 8);
        this.A00.setMargins(16, 0, 4, 0);
        NEm nEm = new NEm();
        GC6 gc6 = new GC6();
        EnumC1081956b enumC1081956b = EnumC1081956b.A03;
        MHI mhi = MHI.A02;
        gc6.A01(enumC1081956b, mhi);
        MHI mhi2 = MHI.A03;
        gc6.A01(enumC1081956b, mhi2);
        ArrayList arrayListA00 = nEm.A00(this, gc6.A00());
        NEm nEm2 = new NEm();
        GC6 gc62 = new GC6();
        EnumC1081956b enumC1081956b2 = EnumC1081956b.A0B;
        gc62.A01(enumC1081956b2, mhi);
        gc62.A01(enumC1081956b2, mhi2);
        ArrayList arrayListA002 = nEm2.A00(this, gc62.A00());
        NEm nEm3 = new NEm();
        GC6 gc63 = new GC6();
        EnumC1081956b enumC1081956b3 = EnumC1081956b.A09;
        gc63.A01(enumC1081956b3, mhi);
        gc63.A01(enumC1081956b3, mhi2);
        runOnUiThread(new HEZ(this, arrayListA002, arrayListA00, nEm3.A00(this, gc63.A00())));
    }
}
