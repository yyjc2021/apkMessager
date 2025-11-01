package com.facebook.runtimepermissions.devicepermissionkit.katana.location;

import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC10200Or;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C48059Mst;
import p000X.InterfaceC50480OUr;

/* loaded from: classes9.dex */
public final class DPKDetectFromBackgroundActivity extends FbFragmentActivity {
    public static volatile C48059Mst A00;
    public static volatile InterfaceC50480OUr A01;
    public static volatile boolean A02;

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1950263080);
        super.onResume();
        if (A02) {
            InterfaceC50480OUr interfaceC50480OUr = A01;
            if (interfaceC50480OUr != null) {
                interfaceC50480OUr.BwM();
            }
            A02 = false;
            A01 = null;
            finish();
        } else {
            A02 = true;
            C48059Mst c48059Mst = A00;
            if (c48059Mst != null) {
                if (c48059Mst.A02 == C0RG.A00) {
                    AbstractC10200Or.A0B(c48059Mst.A01.A00, AnonymousClass001.A08("android.settings.LOCATION_SOURCE_SETTINGS"));
                } else {
                    c48059Mst.A00.A02();
                }
            }
            A00 = null;
        }
        C0DX.A07(597985813, iA00);
    }
}
