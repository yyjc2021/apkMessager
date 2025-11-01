package com.facebook.messaging.neue.threadsettings;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC10200Or;
import p000X.AbstractC165597oP;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C31953EwJ;
import p000X.C34692Gdk;
import p000X.C36021h2;
import p000X.C36051h5;
import p000X.C36061h6;
import p000X.C36171hI;
import p000X.C41681s6;
import p000X.ECG;

/* loaded from: classes7.dex */
public class ThreadSettingsRtcIntentLoadingActivity extends MessengerSettingActivity {
    public C36051h5 A00;
    public C0M4 A01;
    public boolean A02;
    public final C0M4 A03 = C271818c.A00(99344);

    public static void A1A(C36061h6 c36061h6, ThreadSettingsRtcIntentLoadingActivity threadSettingsRtcIntentLoadingActivity) {
        C36171hI c36171hI;
        ImmutableList immutableList;
        if (threadSettingsRtcIntentLoadingActivity.A02 || (c36171hI = c36061h6.A01) == null || (immutableList = c36171hI.A00) == null || immutableList.isEmpty()) {
            return;
        }
        threadSettingsRtcIntentLoadingActivity.A02 = true;
        C36051h5 c36051h5 = threadSettingsRtcIntentLoadingActivity.A00;
        if (c36051h5 != null) {
            c36051h5.AEA();
        }
        ThreadKey threadKeyA0N = ThreadKey.A0N(Long.parseLong(((User) C18N.A0p(immutableList)).A17), Long.parseLong(((User) ECG.A0t(threadSettingsRtcIntentLoadingActivity.A01)).A17));
        Intent intentA0D = AbstractC93734aB.A0D(new Uri.Builder().scheme("fb-messenger-secure").authority("threadsettings").build());
        intentA0D.putExtra(AbstractC165597oP.A00(19), threadKeyA0N);
        AbstractC10200Or.A09(threadSettingsRtcIntentLoadingActivity, intentA0D);
    }

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = C271918d.A00(66265);
        C36051h5 c36051h5A00 = this.A00;
        if (c36051h5A00 == null) {
            this.A03.get();
            A2g();
            c36051h5A00 = C36021h2.A00();
            this.A00 = c36051h5A00;
        }
        c36051h5A00.A01 = new C34692Gdk(this, 10);
        c36051h5A00.A0A();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        setContentView(LithoView.A04(c41681s6A0L, ComponentTree.A01(new C31953EwJ(), c41681s6A0L).A00()));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-1363869873);
        super.onPause();
        C36051h5 c36051h5 = this.A00;
        if (c36051h5 != null) {
            c36051h5.AEA();
        }
        finish();
        overridePendingTransition(0, 0);
        C0DX.A07(112930341, iA00);
    }
}
