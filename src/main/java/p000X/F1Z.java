package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.model.IGCrossPostEligibleContent;
import com.facebook.messaging.montage.model.MontageSelfPogIGCrossPostBucketPreview;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbButton;

/* loaded from: classes7.dex */
public final class F1Z extends EW8 {
    public static final String __redex_internal_original_name = "IGCrossPostFromSelfPOGFragment";
    public View A00;
    public View A01;
    public FbUserSession A02;
    public MontageSelfPogIGCrossPostBucketPreview A03;
    public MontageViewerControlsContainer A04;
    public C81403qE A05;
    public MontageProgressIndicatorView A06;
    public FbButton A07;
    public FbButton A08;
    public String A09;
    public final C273418w A0C = C273318u.A00(101270);
    public final Handler A0A = (Handler) AbstractC272018e.A05(16396);
    public final InterfaceC17960lN A0B = C18P.A0P();
    public final HXO A0D = (HXO) AbstractC272018e.A05(100821);

    public static final SpannableStringBuilder A01(String str, String str2) {
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) str).append((CharSequence) " ");
        C24750yX.A0C(spannableStringBuilderAppend);
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilderAppend.length();
        spannableStringBuilderAppend.append((CharSequence) str2);
        spannableStringBuilderAppend.setSpan(styleSpan, length, spannableStringBuilderAppend.length(), 17);
        return spannableStringBuilderAppend;
    }

    private final EnumC143056mU A02() {
        Bundle bundle = this.mArguments;
        if (bundle == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String string = bundle.getString("montage_viewer_launch_source_arg");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        try {
            return EnumC143056mU.valueOf(AbstractC93754aD.A0t(string));
        } catch (IllegalArgumentException unused) {
            return EnumC143056mU.A0X;
        }
    }

    public static final void A03(EnumC81693qi enumC81693qi, F1Z f1z) {
        C33826FwN c33826FwN = (C33826FwN) C273418w.A0D(f1z.A0C);
        FbUserSession fbUserSession = f1z.A02;
        if (fbUserSession == null) {
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        long j = str.length() == 0 ? 0L : Long.parseLong(str);
        EnumC143056mU enumC143056mUA02 = f1z.A02();
        C24750yX.A0G(enumC143056mUA02, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33826FwN.A00), "messenger_meta_ig_cross_posting_click_event");
        if (c62112rgA0A.isSampled()) {
            C30558ESl c30558ESl = new C30558ESl();
            c30558ESl.A01(C2KS.A06, "type");
            AbstractC22355AkG.A19(enumC81693qi, new C30557ESk(), c30558ESl);
            C30559ESm c30559ESm = new C30559ESm();
            AbstractC22358AkJ.A16(c30559ESm, j);
            c30558ESl.A02(c30559ESm, "user");
            C30556ESj c30556ESj = new C30556ESj();
            ECF.A1M(C2KN.A0V, c30556ESj);
            ECK.A1P(C2KO.A0f, c30556ESj, enumC143056mUA02);
            c62112rgA0A.A0C();
            C62112rg.A01(c30556ESj, c30558ESl, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }

    public static final void A04(F1Z f1z) {
        MontageViewerControlsContainer montageViewerControlsContainer = f1z.A04;
        MontageProgressIndicatorView montageProgressIndicatorView = f1z.A06;
        View view = f1z.A01;
        if (montageViewerControlsContainer == null || montageProgressIndicatorView == null || view == null) {
            return;
        }
        int i = montageViewerControlsContainer.A03() ? 4 : 0;
        montageProgressIndicatorView.setVisibility(i);
        view.setVisibility(i);
    }

    public static final void A05(F1Z f1z, String str) {
        View view;
        if (!f1z.isAdded() || (view = f1z.mView) == null) {
            return;
        }
        try {
            View viewA02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b05f8);
            View viewA07 = AbstractC22352AkD.A07(f1z, R.id._name_removed__res_0x7f0b05f7);
            TextView textView = (TextView) AbstractC22352AkD.A07(f1z, R.id._name_removed__res_0x7f0b0601);
            viewA07.setVisibility(0);
            textView.setText(str);
            textView.setVisibility(0);
            viewA02.setVisibility(0);
            viewA02.setAlpha(0.0f);
            viewA02.animate().alpha(1.0f).setDuration(500L).start();
            Handler handler = f1z.A0A;
            if (handler != null) {
                handler.postDelayed(new HAR(f1z), 2000L);
            }
        } catch (IllegalStateException e) {
            C18960nH.A0I(__redex_internal_original_name, "Failed to show custom toast - view may have been destroyed", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(F1Z f1z, boolean z) {
        String strA0x;
        String str;
        MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = f1z.A03;
        if (montageSelfPogIGCrossPostBucketPreview == null) {
            str = "montageSelfPogIGCrossPostBucketPreview";
        } else {
            IGCrossPostEligibleContent iGCrossPostEligibleContentA00 = montageSelfPogIGCrossPostBucketPreview.A00;
            if (iGCrossPostEligibleContentA00 != null) {
                if (iGCrossPostEligibleContentA00 != null) {
                    strA0x = "No eligible content available for cross posting";
                } else {
                    String str2 = iGCrossPostEligibleContentA00.A01;
                    String str3 = iGCrossPostEligibleContentA00.A04;
                    if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
                        strA0x = AbstractC10760Rg.A0x("Missing required parameters for cross posting: igMediaFbid=", str2, ", fbCrosspostDestinationObid=", str3);
                    } else {
                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "ig_media_fbid");
                        C06T.A00(c06tA0Q, str3, "fb_crosspost_destination_obid");
                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, Boolean.valueOf(z), "turn_on_ig_to_fb_story_auto_crossposting");
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                        C99824lL c99824lLA00 = AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C31194Eic.class, "PostMediaForCrossPostingMutation", null, null, "fbandroid", 1004146212, 0, 3058786175L, 3058786175L, false, true));
                        AbstractC93734aB.A1N(c99824lLA00, 980316906752658L);
                        FbUserSession fbUserSession = f1z.A02;
                        if (fbUserSession != null) {
                            f1z.requireContext();
                            C1O9.A02(fbUserSession).A06(c99824lLA00);
                            return;
                        }
                        str = "fbUserSession";
                    }
                }
                C18960nH.A0F(__redex_internal_original_name, strA0x);
                return;
            }
            C81403qE c81403qE = f1z.A05;
            if (c81403qE != null) {
                iGCrossPostEligibleContentA00 = c81403qE.A00();
                if (iGCrossPostEligibleContentA00 != null) {
                }
                C18960nH.A0F(__redex_internal_original_name, strA0x);
                return;
            }
            str = "crossPostManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EW8, p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        if (z) {
            C33826FwN c33826FwN = (C33826FwN) C273418w.A0D(this.A0C);
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            String str = ((FbUserSessionImpl) fbUserSession).A00;
            long j = str.length() == 0 ? 0L : Long.parseLong(str);
            EnumC143056mU enumC143056mUA02 = A02();
            C24750yX.A0G(enumC143056mUA02, 1);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c33826FwN.A00), C18M.A00(1730));
            if (c62112rgA0A.isSampled()) {
                C30561ESo c30561ESo = new C30561ESo();
                AbstractC22352AkD.A1A(C2KS.A0R, c30561ESo);
                C30562ESp c30562ESp = new C30562ESp();
                AbstractC22358AkJ.A16(c30562ESp, j);
                c30561ESo.A02(c30562ESp, "user");
                C30560ESn c30560ESn = new C30560ESn();
                ECF.A1M(C2KN.A0V, c30560ESn);
                ECK.A1P(C2KO.A0f, c30560ESn, enumC143056mUA02);
                AbstractC22362AkN.A1F(c30560ESn, c30561ESo, c62112rgA0A);
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview;
        String str;
        Bundle bundle2 = this.mArguments;
        String string = bundle2 != null ? bundle2.getString("user_display_name") : null;
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A09 = string;
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || (montageSelfPogIGCrossPostBucketPreview = (MontageSelfPogIGCrossPostBucketPreview) bundle3.getParcelable("montage_self_pog_ig_cross_post_bucket_preview")) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = montageSelfPogIGCrossPostBucketPreview;
        this.A02 = C18P.A0L(this);
        C81403qE c81403qE = (C81403qE) AbstractC165607oQ.A13(AbstractC22357AkI.A0I(this).A0C, 101268);
        this.A05 = c81403qE;
        try {
            MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview2 = this.A03;
            if (montageSelfPogIGCrossPostBucketPreview2 != null) {
                IGCrossPostEligibleContent iGCrossPostEligibleContentA00 = montageSelfPogIGCrossPostBucketPreview2.A00;
                if (iGCrossPostEligibleContentA00 == null) {
                    if (c81403qE == null) {
                        C24750yX.A0O("crossPostManager");
                    } else {
                        iGCrossPostEligibleContentA00 = c81403qE.A00();
                        if (iGCrossPostEligibleContentA00 == null) {
                            return;
                        }
                    }
                }
                CallerContext callerContextA0B = CallerContext.A0B(__redex_internal_original_name);
                InterfaceC164697mc interfaceC164697mcA02 = C1075053c.A02();
                String str2 = iGCrossPostEligibleContentA00.A03;
                if (str2 != null) {
                    try {
                        Uri uriA04 = C0C4.A04(str2);
                        if (uriA04 != null) {
                            C53F c53f = C53F.A0P;
                            interfaceC164697mcA02.CiJ(uriA04, new C53F(C53T.A00(c53f)), callerContextA0B, "IGCrossPostFromSelfPOGFragment_main_media");
                            C53G c53gA00 = C53T.A00(c53f);
                            int[] iArr = BPC.A03;
                            requireContext();
                            ((HTF) c53gA00).A0A = new BPC();
                            interfaceC164697mcA02.CiJ(uriA04, new C53F(c53gA00), callerContextA0B, "IGCrossPostFromSelfPOGFragment_blurred_media");
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                String str3 = iGCrossPostEligibleContentA00.A02;
                if (!C24750yX.areEqual(str3 != null ? C24750yX.A04(str3) : null, "video") || (str = iGCrossPostEligibleContentA00.A05) == null) {
                    return;
                }
                try {
                    Uri uriA042 = C0C4.A04(str);
                    if (uriA042 != null) {
                        C53F c53f2 = C53F.A0P;
                        interfaceC164697mcA02.CiJ(uriA042, new C53F(C53T.A00(c53f2)), callerContextA0B, "IGCrossPostFromSelfPOGFragment_thumbnail");
                        C53G c53gA002 = C53T.A00(c53f2);
                        int[] iArr2 = BPC.A03;
                        requireContext();
                        ((HTF) c53gA002).A0A = new BPC();
                        interfaceC164697mcA02.CiJ(uriA042, new C53F(c53gA002), callerContextA0B, "IGCrossPostFromSelfPOGFragment_blurred_thumbnail");
                        return;
                    }
                    return;
                } catch (SecurityException | UnsupportedOperationException unused2) {
                    return;
                }
            }
            C24750yX.A0O("montageSelfPogIGCrossPostBucketPreview");
            throw C0RU.createAndThrow();
        } catch (Exception e) {
            C18960nH.A0I(__redex_internal_original_name, "Failed to preload media content", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1356466566);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.cloneInContext(requireContext()).inflate(C01932._name_removed__res_0x7f1e023b, viewGroup, false);
        C0DX.A08(2117023024, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(894228843);
        super.onDestroyView();
        Handler handler = this.A0A;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        C81403qE c81403qE = this.A05;
        if (c81403qE == null) {
            C24750yX.A0O("crossPostManager");
            throw C0RU.createAndThrow();
        }
        C34671GdP c34671GdP = c81403qE.A01;
        if (c34671GdP != null) {
            c34671GdP.A00.A0E(C34671GdP.__redex_internal_original_name);
        }
        c81403qE.A01 = null;
        c81403qE.A00 = null;
        this.A04 = null;
        this.A00 = null;
        this.A06 = null;
        this.A01 = null;
        this.A07 = null;
        this.A08 = null;
        C0DX.A08(-1243735343, iA02);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:135:0x013e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Path cross not found for [B:103:0x008f, B:118:0x013e], limit reached: 69 */
    /* JADX WARN: Path cross not found for [B:118:0x013e, B:107:0x00b6], limit reached: 69 */
    /* JADX WARN: Path cross not found for [B:84:0x0026, B:118:0x013e], limit reached: 69 */
    /* JADX WARN: Path cross not found for [B:84:0x0026, B:79:0x0019], limit reached: 69 */
    /* JADX WARN: Path cross not found for [B:92:0x006a, B:101:0x0087], limit reached: 69 */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0163  */
    @Override // p000X.EW8, p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(android.view.View r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.F1Z.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
