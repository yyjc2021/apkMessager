package com.facebook.rtc.views;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import p000X.AbstractC48312Ay;
import p000X.C18O;
import p000X.C41804Jnv;
import p000X.GUQ;

/* loaded from: classes7.dex */
public final class RtcUnsupportedRingTypeDialogFragment extends AbstractC48312Ay {
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String string = requireArguments().getString("name");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        C41804Jnv c41804Jnv = new C41804Jnv(fragmentActivityRequireActivity);
        c41804Jnv.A0B(fragmentActivityRequireActivity.getString(2132035483));
        c41804Jnv.A0A(C18O.A0f(fragmentActivityRequireActivity, string, 2132035503));
        c41804Jnv.A08(GUQ.A00, fragmentActivityRequireActivity.getString(2132029486));
        return c41804Jnv.A00();
    }
}
