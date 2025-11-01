package com.facebook.messaging.highlightstab.xsharelibraries.composer;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.common.BaseHTBottomSheetDialogFragment;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.layouts.HighlightsTabComposerMode;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C137236bs;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C27373Ctm;
import p000X.C4K;
import p000X.DWs;
import p000X.InterfaceC30145EAf;

/* loaded from: classes6.dex */
public final class HighlightsTabComposerBottomSheetFragment extends BaseHTBottomSheetDialogFragment {
    public static View A03;
    public LithoView A00;
    public C137236bs A01;
    public final InterfaceC30145EAf A02 = new C4K(this);
    public C27373Ctm composerController;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(448367057);
        super.onDestroyView();
        this.A00 = null;
        A03 = null;
        C0DX.A08(-178012667, iA02);
    }

    @Override // com.facebook.messaging.highlightstab.xsharelibraries.composer.common.BaseHTBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A00;
        if (lithoView == null) {
            return;
        }
        Bundle bundleRequireArguments = requireArguments();
        HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) bundleRequireArguments.getParcelable("feed_content");
        if (highlightsFeedContent == null) {
            throw AnonymousClass001.A0P("feed_content required");
        }
        String string = bundleRequireArguments.getString("message_recipient_name");
        Parcelable parcelable = bundleRequireArguments.getParcelable(AbstractC93724aA.A00(163));
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        HighlightsTabComposerMode highlightsTabComposerMode = (HighlightsTabComposerMode) bundleRequireArguments.getParcelable("composer_mode");
        if (highlightsTabComposerMode == null) {
            throw AnonymousClass001.A0P("composer_mode required");
        }
        Context contextRequireContext = requireContext();
        C137236bs c137236bs = this.A01;
        if (c137236bs == null) {
            C24750yX.A0O("composerContext");
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = (ThreadKey) bundleRequireArguments.getParcelable("thread_key");
        if (threadKey == null) {
            throw AnonymousClass001.A0P("thread_key required");
        }
        Context contextRequireContext2 = requireContext();
        C0X0 parentFragmentManager = getParentFragmentManager();
        FragmentActivity activity = getActivity();
        View view2 = A03;
        InterfaceC30145EAf interfaceC30145EAf = this.A02;
        DWs dWs = new DWs(activity, contextRequireContext2, view2, parentFragmentManager, fbUserSessionA0L, highlightsFeedContent, interfaceC30145EAf);
        String string2 = bundleRequireArguments.getString("initial_text");
        if (string2 == null) {
            throw AnonymousClass001.A0P("initial_text required");
        }
        this.composerController = new C27373Ctm(contextRequireContext, this, fbUserSessionA0L, lithoView, highlightsFeedContent, dWs, highlightsTabComposerMode, interfaceC30145EAf, threadKey, null, c137236bs, parcelable, string2, string);
    }
}
