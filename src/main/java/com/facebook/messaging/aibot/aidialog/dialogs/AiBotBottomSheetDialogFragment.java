package com.facebook.messaging.aibot.aidialog.dialogs;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.MinPrimarySortKeyParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.PromptToTopParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableProfileImgParamsMetadata;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.SkipInlineNuxMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerFocusOnLoad;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerInitialTextMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerShouldFocusOnLoadMetadata;
import java.io.Serializable;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26243CaE;
import p000X.AbstractC27674Czj;
import p000X.AbstractC31971Xk;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass289;
import p000X.C0A7;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C113505Ud;
import p000X.C141006ie;
import p000X.C143036mS;
import p000X.C143516nI;
import p000X.C145176q9;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22424AlO;
import p000X.C22928Au0;
import p000X.C24750yX;
import p000X.C26745Cis;
import p000X.C27098Cop;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28165DOp;
import p000X.C2OO;
import p000X.C34251de;
import p000X.C34781ei;
import p000X.C35811gf;
import p000X.C35821gg;
import p000X.C40501pk;
import p000X.C43421vW;
import p000X.C6CC;
import p000X.C74E;
import p000X.DGE;
import p000X.DialogC36869Hee;
import p000X.E65;
import p000X.EnumC25905CJd;
import p000X.EnumC28021Bz;
import p000X.InterfaceC83863v3;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiBotBottomSheetDialogFragment extends BaseMigBottomSheetDialogFragment implements InterfaceC83863v3 {
    public LiveData A00;
    public E65 A01;
    public C26745Cis A02;
    public C27098Cop A03;
    public FbFrameLayout A04;
    public boolean A05;
    public final C273418w A06 = AbstractC22354AkF.A0G();
    public final C273418w A07 = C273518x.A00(67782);
    public final C273418w A08 = C273518x.A00(67919);
    public final C43421vW A0A = (C43421vW) C272118f.A01(81961);
    public final C273418w A09 = C273318u.A00(82908);
    public final C0K4 A0B = C22424AlO.A00(C0RG.A0C, this, 4);

    public static final EnumC28021Bz A06(AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment) {
        EnumC28021Bz enumC28021Bz;
        Bundle bundle = aiBotBottomSheetDialogFragment.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("thread_view_source") : null;
        return (!(serializable instanceof EnumC28021Bz) || (enumC28021Bz = (EnumC28021Bz) serializable) == null) ? EnumC28021Bz.A1r : enumC28021Bz;
    }

    public static final EnumC25905CJd A0B(AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment) {
        EnumC25905CJd enumC25905CJd;
        Bundle bundle = aiBotBottomSheetDialogFragment.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("ai_bot_bottom_sheet_launch_mode") : null;
        return (!(serializable instanceof EnumC25905CJd) || (enumC25905CJd = (EnumC25905CJd) serializable) == null) ? EnumC25905CJd.A02 : enumC25905CJd;
    }

    private final C74E A0C() {
        EnumC25905CJd enumC25905CJd;
        int iOrdinal;
        Bundle bundle = this.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("ai_bot_bottom_sheet_launch_mode") : null;
        if (!(serializable instanceof EnumC25905CJd) || (enumC25905CJd = (EnumC25905CJd) serializable) == null || (iOrdinal = enumC25905CJd.ordinal()) == 0) {
            return C74E.A02;
        }
        if (iOrdinal == 1) {
            return C74E.A04;
        }
        if (iOrdinal == 2) {
            return C74E.A05;
        }
        throw C18N.A16();
    }

    public static final boolean A0D(AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment) {
        C273418w.A0G(aiBotBottomSheetDialogFragment.A06);
        return C18N.A1X(C1CO.A0A(aiBotBottomSheetDialogFragment.fbUserSession), 36321052383790276L);
    }

    public static final boolean A0E(AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment) {
        C6CC c6cc = (C6CC) C273418w.A0D(aiBotBottomSheetDialogFragment.A08);
        FbUserSession fbUserSession = aiBotBottomSheetDialogFragment.fbUserSession;
        EnumC28021Bz enumC28021BzA06 = A06(aiBotBottomSheetDialogFragment);
        C24750yX.A0G(fbUserSession, 0);
        if (C6CC.A00(c6cc) || !C18N.A1X(C1CO.A08(), 36323766783398514L) || enumC28021BzA06 != EnumC28021Bz.A2R) {
            return false;
        }
        OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = (OnThreadOpenLoadPreviewParamsMetadata) aiBotBottomSheetDialogFragment.A0B.getValue();
        return onThreadOpenLoadPreviewParamsMetadata == null || onThreadOpenLoadPreviewParamsMetadata.A00 == null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0F(OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, boolean z) {
        if (A0B(this) != EnumC25905CJd.A04 && !z) {
            if (!C143036mS.A04(AbstractC22361AkM.A0S(this)).A0J()) {
                C273418w.A0G(this.A06);
                FbUserSession fbUserSession = this.fbUserSession;
                C24750yX.A0G(fbUserSession, 0);
                if (!(C34781ei.A04(fbUserSession) instanceof C113505Ud)) {
                    if (onThreadOpenSendMessageParamsMetadata == null || onThreadOpenSendMessageParamsMetadata.A0G == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.C4C1
    public void A1H(C0X0 c0x0, String str, boolean z) {
        C24750yX.A0G(c0x0, 0);
        if (!z) {
            AbstractC27674Czj.A01(c0x0);
        }
        super.A0x(c0x0, str);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        Bundle bundle = this.mArguments;
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = bundle != null ? (OnThreadOpenSendMessageParamsMetadata) bundle.getParcelable("message_to_send_on_thread_open_metadata") : null;
        Bundle bundle2 = this.mArguments;
        boolean zA0F = A0F(onThreadOpenSendMessageParamsMetadata, bundle2 != null ? bundle2.getBoolean("should_nav_to_tv_directly") : false);
        C74E c74eA0C = A0C();
        C74E c74e = C74E.A02;
        return (c74eA0C == c74e && zA0F) ? "meta_ai_thread_null_state" : c74eA0C != c74e ? (c74eA0C == C74E.A05 || c74eA0C == C74E.A04) ? "meta_ai_voice_sheet" : "agent_thread" : "agent_thread";
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C34251de c34251de;
        C24750yX.A0G(fragment, 0);
        if (!(fragment instanceof C34251de) || (c34251de = (C34251de) fragment) == null) {
            return;
        }
        c34251de.bottomSheetHostDelegate = new C28165DOp(this);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        C27098Cop c27098Cop = this.A03;
        bundle.putFloat("bottom_sheet_slide_offset", c27098Cop != null ? C18N.A00(c27098Cop.A01.getValue()) : 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027c  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        EnumC28021Bz enumC28021Bz;
        ArrayList arrayListA0t;
        boolean z;
        MinPrimarySortKeyParamsMetadata minPrimarySortKeyParamsMetadata;
        C0K4 c0k4;
        Object value;
        FbUserSession fbUserSession;
        FragmentActivity activity;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        DGE dge = new DGE(view, this, 0);
        LiveData liveData = this.A00;
        if (liveData != null) {
            liveData.observe(this, dge);
        }
        Dialog dialog = this.mDialog;
        if (dialog instanceof DialogC36869Hee) {
            C24750yX.A0K(dialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            DialogC36869Hee dialogC36869Hee = (DialogC36869Hee) dialog;
            dialogC36869Hee.A06().A0I(true);
            dialogC36869Hee.A06().A0O = true;
            dialogC36869Hee.A06().A0H = null;
            dialogC36869Hee.setCancelable(true);
            dialogC36869Hee.A06().A0G(new C22928Au0(this, 0));
        }
        this.A03 = (C27098Cop) AbstractC22356AkH.A0l(this, 82907);
        float f = bundle != null ? bundle.getFloat("bottom_sheet_slide_offset") : 0.0f;
        C27098Cop c27098Cop = this.A03;
        if (c27098Cop != null) {
            c27098Cop.A00.D60(Float.valueOf(f));
        }
        if (bundle == null) {
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
            Bundle bundle2 = this.mArguments;
            OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = bundle2 != null ? (OnThreadOpenSendMessageParamsMetadata) bundle2.getParcelable("message_to_send_on_thread_open_metadata") : null;
            Bundle bundle3 = this.mArguments;
            Parcelable parcelable = bundle3 != null ? bundle3.getParcelable("composer_initial_text_metadata") : null;
            Bundle bundle4 = this.mArguments;
            String string = bundle4 != null ? bundle4.getString("extra_contextual_thread_id_params") : null;
            Bundle bundle5 = this.mArguments;
            Serializable serializable = bundle5 != null ? bundle5.getSerializable("thread_view_source") : null;
            if (!(serializable instanceof EnumC28021Bz) || (enumC28021Bz = (EnumC28021Bz) serializable) == null) {
                enumC28021Bz = EnumC28021Bz.A1r;
            }
            Bundle bundle6 = this.mArguments;
            boolean z2 = bundle6 != null ? bundle6.getBoolean("should_nav_to_tv_directly") : false;
            Bundle bundle7 = this.mArguments;
            String string2 = bundle7 != null ? bundle7.getString("anchored_message_id") : null;
            Bundle bundle8 = this.mArguments;
            if (bundle8 == null || (arrayListA0t = bundle8.getParcelableArrayList("anchored_message_matched_ranges")) == null) {
                arrayListA0t = AnonymousClass001.A0t();
            }
            Bundle bundle9 = this.mArguments;
            Long lA0j = bundle9 != null ? AbstractC22356AkH.A0j(bundle9, "min_primary_sort_key") : null;
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            AnonymousClass289 anonymousClass289 = ThreadViewDisableProfileImgParamsMetadata.A01;
            ThreadViewDisableProfileImgParamsMetadata threadViewDisableProfileImgParamsMetadata = new ThreadViewDisableProfileImgParamsMetadata();
            threadViewDisableProfileImgParamsMetadata.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass289, threadViewDisableProfileImgParamsMetadata);
            AnonymousClass289 anonymousClass2892 = ThreadViewAiBotParamsMetadata.A10;
            boolean zA0F = A0F(onThreadOpenSendMessageParamsMetadata, z2);
            C273418w.A0G(this.A07);
            boolean z3 = false;
            if ((!C40501pk.A04(this.fbUserSession) || A0B(this) != EnumC25905CJd.A03) && A0B(this) == EnumC25905CJd.A03) {
                z3 = true;
            }
            C74E c74eA0C = A0C();
            C6CC c6cc = (C6CC) C273418w.A0D(this.A08);
            C24750yX.A0G(this.fbUserSession, 0);
            boolean z4 = false;
            if (!C6CC.A00(c6cc) && C18N.A1X(C1CO.A08(), 36323766783398514L) && enumC28021Bz == EnumC28021Bz.A2R) {
                z4 = true;
            }
            boolean z5 = !z4;
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A06);
            boolean z6 = false;
            if (C18N.A1X(C1CO.A0B(this.fbUserSession, 0), 36321052383069374L)) {
                c0m4A0I.get();
                if (C18N.A1X(C1CO.A0B(this.fbUserSession, 0), 36321052383593667L)) {
                    if (C143036mS.A04(AbstractC22361AkM.A0S(this)).A0J()) {
                        if (enumC28021Bz == EnumC28021Bz.A0B || enumC28021Bz == EnumC28021Bz.A16 || enumC28021Bz == EnumC28021Bz.A2P) {
                            z = true;
                            if ((!z2 && z) || zA0F) {
                            }
                        } else {
                            z = false;
                            if (enumC28021Bz == EnumC28021Bz.A1t) {
                            }
                            z6 = !z2 ? true : true;
                        }
                    }
                }
                if (!A0D(this)) {
                    boolean z7 = ((C145176q9) C273418w.A0D(this.A09)).A00(requireContext());
                    boolean z8 = !A0D(this);
                    C272118f.A01(67782);
                    c35821ggA00.A01(anonymousClass2892, new ThreadViewAiBotParamsMetadata(enumC28021Bz, c74eA0C, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, string, null, z5, zA0F, true, z6, z7, z3, false, false, C40501pk.A04(this.fbUserSession), false, false, false, false, false, false, false, false, false, false, false, z8, false, false, false, false, false, false, false, true, false, false, true, false, false, false, false, false, false));
                    if (A0E(this)) {
                        PromptToTopParamsMetadata promptToTopParamsMetadata = new PromptToTopParamsMetadata();
                        promptToTopParamsMetadata.A00 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c35821ggA00.A01(PromptToTopParamsMetadata.A01, promptToTopParamsMetadata);
                    }
                    if (lA0j == null || lA0j.longValue() <= 0) {
                        if (A0E(this)) {
                            long jNow = C18P.A0P().now() - 3000;
                            AnonymousClass289 anonymousClass2893 = MinPrimarySortKeyParamsMetadata.A01;
                            Long lValueOf = Long.valueOf(jNow);
                            minPrimarySortKeyParamsMetadata = new MinPrimarySortKeyParamsMetadata();
                            minPrimarySortKeyParamsMetadata.A00 = lValueOf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        if (onThreadOpenSendMessageParamsMetadata != null) {
                            c35821ggA00.A01(OnThreadOpenSendMessageParamsMetadata.A0M, onThreadOpenSendMessageParamsMetadata);
                        }
                        c0k4 = this.A0B;
                        value = c0k4.getValue();
                        if (value != null) {
                            c35821ggA00.A01(OnThreadOpenLoadPreviewParamsMetadata.A01, value);
                        }
                        if (parcelable != null) {
                            c35821ggA00.A01(ComposerInitialTextMetadata.A01, parcelable);
                        }
                        if (c0k4.getValue() == null || parcelable != null) {
                            c35821ggA00.A01(ComposerShouldFocusOnLoadMetadata.A01, new ComposerShouldFocusOnLoadMetadata(ComposerFocusOnLoad.A02));
                        }
                        if (C24750yX.areEqual(onThreadOpenSendMessageParamsMetadata != null ? onThreadOpenSendMessageParamsMetadata.A0E : null, C2OO.SUMMARIZE_INBOX_FNF_MESSAGES.toString())) {
                            c35821ggA00.A01(SkipInlineNuxMetadata.A01, SkipInlineNuxMetadata.A00);
                        }
                        fbUserSession = this.fbUserSession;
                        if (fbUserSession != null) {
                            throw AnonymousClass001.A0O();
                        }
                        requireContext();
                        ThreadKey threadKeyA00 = AbstractC26243CaE.A00(fbUserSession);
                        if (threadKeyA00 != null) {
                            C141006ie c141006ie = new C141006ie();
                            c141006ie.A08 = threadKeyA00;
                            c141006ie.A0E = enumC28021Bz;
                            ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
                            C34251de c34251deA00 = C143516nI.A00(string2 != null ? Either.A00(string2) : null, threadViewParams.A08, threadViewParams.A0E, c35821ggA00.A00(), null, null, arrayListA0t, R.id._name_removed__res_0x7f0b0d28, false);
                            if ((AbstractC31971Xk.A00(AbstractC93734aB.A0B(view)) || ((activity = getActivity()) != null && !activity.isFinishing())) && !c0x0A0C.A1S()) {
                                C0A7 c0a7 = new C0A7(c0x0A0C);
                                c0a7.A0T(c34251deA00, AbstractC93744aC.A0s(c34251deA00), R.id._name_removed__res_0x7f0b00d7);
                                c0a7.A0X(AbstractC93744aC.A0s(c34251deA00));
                                c0a7.A06();
                            }
                        }
                    } else {
                        minPrimarySortKeyParamsMetadata = new MinPrimarySortKeyParamsMetadata();
                        minPrimarySortKeyParamsMetadata.A00 = lA0j;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    c35821ggA00.A01(MinPrimarySortKeyParamsMetadata.A01, minPrimarySortKeyParamsMetadata);
                    if (onThreadOpenSendMessageParamsMetadata != null) {
                    }
                    c0k4 = this.A0B;
                    value = c0k4.getValue();
                    if (value != null) {
                    }
                    if (parcelable != null) {
                    }
                    if (c0k4.getValue() == null) {
                        c35821ggA00.A01(ComposerShouldFocusOnLoadMetadata.A01, new ComposerShouldFocusOnLoadMetadata(ComposerFocusOnLoad.A02));
                        if (C24750yX.areEqual(onThreadOpenSendMessageParamsMetadata != null ? onThreadOpenSendMessageParamsMetadata.A0E : null, C2OO.SUMMARIZE_INBOX_FNF_MESSAGES.toString())) {
                        }
                        fbUserSession = this.fbUserSession;
                        if (fbUserSession != null) {
                        }
                    }
                }
            }
        }
        AbstractC165627oS.A0z().A0E();
    }
}
