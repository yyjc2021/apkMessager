package com.facebook.messaging.media.mediatraydialogfragment;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.KCI;
import p000X.KCK;
import p000X.KCM;

/* loaded from: classes8.dex */
public abstract class MediaTrayDialogFragment extends ExpandableBottomSheetDialogFragment {
    public FbUserSession A00;
    public SwipeableMediaTrayContainerView A01;
    public ThreadKey A02;
    public ThreadSummary A03;

    public void A1c() {
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = this.A01;
        if (swipeableMediaTrayContainerView != null) {
            ThreadKey threadKey = this.A02;
            if (threadKey != null) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                swipeableMediaTrayContainerView.A0Y(fbUserSession, threadKey, this.A03);
            }
            swipeableMediaTrayContainerView.A0U().A0Y = new KCK(this);
            ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = ComposerInitParamsSpec$ComposerLaunchSource.A06;
            swipeableMediaTrayContainerView.A02 = composerInitParamsSpec$ComposerLaunchSource;
            swipeableMediaTrayContainerView.A0U().A0R = composerInitParamsSpec$ComposerLaunchSource;
            KCI kci = new KCI(this);
            swipeableMediaTrayContainerView.A04 = kci;
            swipeableMediaTrayContainerView.A0U().A0U = kci;
            KCM kcm = new KCM(this);
            swipeableMediaTrayContainerView.A07 = kcm;
            swipeableMediaTrayContainerView.A0U().A0Z = kcm;
            swipeableMediaTrayContainerView.A0W(getParentFragmentManager());
            swipeableMediaTrayContainerView.A0V();
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 0);
            swipeableMediaTrayContainerView.A0U().A0V(num);
        }
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1454079802);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(-1827397429, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(339592148);
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = this.A01;
        if (swipeableMediaTrayContainerView != null) {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            swipeableMediaTrayContainerView.A0X(fbUserSession);
        }
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(868759369, iA02);
    }
}
