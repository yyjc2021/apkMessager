package com.facebook.messaging.publicchats.join;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0DX;
import p000X.C179708cY;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30185ECc;

/* loaded from: classes4.dex */
public final class DiscoverablePublicChatJoinNuxFragment extends MigBottomSheetDialogFragment {
    public Long A00;
    public final C273418w A01 = C273518x.A00(68129);

    @NeverInline
    public DiscoverablePublicChatJoinNuxFragment() {
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-350562264);
        C272118f.A01(100340);
        FbUserSession fbUserSession = this.fbUserSession;
        Long l = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        C30185ECc.A03(fbUserSession, l, 34, 9);
        ((C179708cY) C273418w.A0D(this.A01)).A0B("showing_join_nux_ended");
        super.onDestroy();
        C0DX.A08(-768092376, iA02);
    }
}
