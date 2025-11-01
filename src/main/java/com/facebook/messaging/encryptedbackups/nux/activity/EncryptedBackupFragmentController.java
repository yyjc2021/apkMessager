package com.facebook.messaging.encryptedbackups.nux.activity;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.base.fragment.DefaultNavigableFragmentController;
import com.facebook.orca.R;
import p000X.AbstractC272018e;
import p000X.InterfaceC50462OTv;

/* loaded from: classes9.dex */
public final class EncryptedBackupFragmentController extends DefaultNavigableFragmentController {
    @Override // p000X.LSz
    public boolean A1X() {
        if (getContext() != null) {
            AbstractC272018e.A05(82180);
            LifecycleOwner lifecycleOwnerA0X = getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b0cf7);
            if (lifecycleOwnerA0X != null && (lifecycleOwnerA0X instanceof InterfaceC50462OTv)) {
                ((InterfaceC50462OTv) lifecycleOwnerA0X).Bqr();
            }
        }
        return super.A1X();
    }
}
