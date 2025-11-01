package com.facebook.messaging.communitymessaging.directadd.aboutcommunity;

import android.app.Dialog;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.jvm.functions.Function0;
import p000X.C22592AoB;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes6.dex */
public final class AboutCommunityFragment extends MigBottomSheetDialogFragment {
    public final C273418w A00 = C273518x.A00(82095);
    public final Function0 A01;

    public AboutCommunityFragment() {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        this.A01 = C22592AoB.A00(this, 6);
    }
}
