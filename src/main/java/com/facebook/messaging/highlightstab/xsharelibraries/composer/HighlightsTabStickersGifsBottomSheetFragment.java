package com.facebook.messaging.highlightstab.xsharelibraries.composer;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.layouts.HighlightsTabComposerMode;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import p000X.AbstractC22355AkG;
import p000X.AbstractC26704CiC;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0X0;
import p000X.C137236bs;
import p000X.C24750yX;
import p000X.C27373Ctm;
import p000X.C4L;
import p000X.CHG;
import p000X.DWs;
import p000X.InterfaceC30145EAf;

/* loaded from: classes6.dex */
public final class HighlightsTabStickersGifsBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public static View A02;
    public static final CHG A03 = new CHG(0);
    public LithoView A00;
    public final InterfaceC30145EAf A01 = new C4L(this);
    public C27373Ctm composerController;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1577079994);
        super.onCreate(bundle);
        this.addNestedScrollContainer = true;
        C0DX.A08(1642136374, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1383024647);
        super.onDestroyView();
        this.A00 = null;
        A02 = null;
        C0DX.A08(-615491590, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A1V().A0G(A03);
        LithoView lithoView = this.A00;
        if (lithoView == null) {
            return;
        }
        Bundle bundleRequireArguments = requireArguments();
        HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) bundleRequireArguments.getParcelable("feed_content");
        if (highlightsFeedContent == null) {
            throw AnonymousClass001.A0P("feed_content required");
        }
        HighlightsTabComposerMode highlightsTabComposerMode = (HighlightsTabComposerMode) bundleRequireArguments.getParcelable("composer_mode");
        if (highlightsTabComposerMode == null) {
            throw AnonymousClass001.A0P("composer_mode required");
        }
        Context contextA0B = AbstractC93734aB.A0B(lithoView);
        C137236bs c137236bs = new C137236bs(contextA0B);
        ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundleRequireArguments);
        if (threadKeyA0T == null) {
            throw AnonymousClass001.A0P("thread_key required");
        }
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.fbUserSession;
        C0X0 parentFragmentManager = getParentFragmentManager();
        FragmentActivity activity = getActivity();
        View view2 = A02;
        InterfaceC30145EAf interfaceC30145EAf = this.A01;
        this.composerController = new C27373Ctm(contextA0B, this, this.fbUserSession, lithoView, highlightsFeedContent, new DWs(activity, contextRequireContext, view2, parentFragmentManager, fbUserSession, highlightsFeedContent, interfaceC30145EAf), highlightsTabComposerMode, interfaceC30145EAf, threadKeyA0T, highlightsTabComposerMode == HighlightsTabComposerMode.A02 ? AbstractC26704CiC.A00 : (NavigationTrigger) AbstractC93744aC.A0h(AbstractC26704CiC.A01, highlightsFeedContent.A01), c137236bs, null, "", null);
    }
}
