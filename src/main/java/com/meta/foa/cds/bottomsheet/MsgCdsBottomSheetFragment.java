package com.meta.foa.cds.bottomsheet;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.dsp.core.ColorData;
import com.facebook.messaging.caa.common.p032ui.MaaMessengerBrandingBackgroundDrawable;
import com.facebook.orca.R;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36836He5;
import p000X.AbstractC36863HeY;
import p000X.AbstractC36971HgL;
import p000X.AbstractC36981HgV;
import p000X.AbstractC37057Hhq;
import p000X.AbstractC42008Jth;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44947LDr;
import p000X.AbstractC44978LFp;
import p000X.AbstractC44979LFr;
import p000X.AbstractC47119Mcf;
import p000X.AbstractC47442MiC;
import p000X.AbstractC47443MiD;
import p000X.AbstractC47444MiE;
import p000X.AbstractC47549MkF;
import p000X.AbstractC47550MkG;
import p000X.AbstractC48312Ay;
import p000X.AbstractC48468N6i;
import p000X.AbstractC55342df;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1HA;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28901Gt;
import p000X.C36809Hdd;
import p000X.C36830Hdz;
import p000X.C36857HeS;
import p000X.C36858HeT;
import p000X.C36859HeU;
import p000X.C36860HeV;
import p000X.C36872Heh;
import p000X.C44934LDc;
import p000X.C44935LDd;
import p000X.C44937LDf;
import p000X.C44939LDj;
import p000X.C44943LDn;
import p000X.C44944LDo;
import p000X.C46528MEa;
import p000X.C46529MEb;
import p000X.C46530MEc;
import p000X.C47642Mll;
import p000X.C47871Mpg;
import p000X.C48180MvQ;
import p000X.C48945Ndp;
import p000X.C48948Nds;
import p000X.C49952O5p;
import p000X.C49953O5q;
import p000X.C49954O5r;
import p000X.C4AH;
import p000X.C50368OOe;
import p000X.C56252Rz4;
import p000X.DialogInterfaceOnShowListenerC36994Hgi;
import p000X.EnumC36980HgU;
import p000X.EnumC36988Hgc;
import p000X.EnumC39955Ixc;
import p000X.EnumC46564MFr;
import p000X.HY6;
import p000X.InterfaceC44388Kvr;
import p000X.InterfaceC48512Bs;
import p000X.InterfaceC50440OSt;
import p000X.InterfaceC50492OVf;
import p000X.InterfaceC50494OVh;
import p000X.InterfaceC50499OVq;
import p000X.InterfaceC50568OZd;
import p000X.InterfaceC50854OfQ;
import p000X.InterfaceC83863v3;
import p000X.LBN;
import p000X.LDJ;
import p000X.LDV;
import p000X.LDX;
import p000X.LDY;
import p000X.LE0;
import p000X.LE4;
import p000X.LE5;
import p000X.LE8;
import p000X.LEA;
import p000X.LEB;
import p000X.LEC;
import p000X.LED;
import p000X.LEH;
import p000X.LEK;
import p000X.LES;
import p000X.LFq;
import p000X.LG3;
import p000X.LG4;
import p000X.MI1;
import p000X.MJ6;
import p000X.MJA;
import p000X.MZN;
import p000X.MZX;
import p000X.MaB;
import p000X.MaC;
import p000X.N4F;
import p000X.N4H;
import p000X.NH1;
import p000X.O9N;
import p000X.OOZ;
import p000X.OSW;
import p000X.OYW;
import p000X.RunnableC36985HgZ;
import p000X.RunnableC44946LDq;
import p000X.RunnableC44948LDs;
import p000X.RunnableC44951LDw;
import p000X.S27;
import p000X.S2E;
import p000X.SXB;
import p000X.ViewTreeObserverOnPreDrawListenerC11420Ug;
import p000X.ViewTreeObserverOnPreDrawListenerC36989Hgd;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MsgCdsBottomSheetFragment extends AbstractC48312Ay implements InterfaceC83863v3, InterfaceC50494OVh, InterfaceC48512Bs, C4AH, InterfaceC50440OSt, InterfaceC50499OVq {
    public LDX A01;
    public C44944LDo A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public MZX A06;
    public boolean A08;
    public boolean A09;
    public final C273418w A0A = C273318u.A00(49152);
    public final C47871Mpg A0B = new C47871Mpg(this);
    public EnumC39955Ixc A07 = EnumC39955Ixc.A02;
    public int A00 = -1;

    public static final void A06(Bundle bundle, MsgCdsBottomSheetFragment msgCdsBottomSheetFragment) throws NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        C50368OOe c50368OOe = new C50368OOe(msgCdsBottomSheetFragment, 45);
        if (bundle != null ? !bundle.getBoolean("is_fullscreen") : msgCdsBottomSheetFragment.mShowsDialog) {
            msgCdsBottomSheetFragment.A0z();
        } else {
            c50368OOe.invoke();
        }
        NH1 nh1A00 = AbstractC44978LFp.A03().A00();
        C24750yX.A0G(nh1A00, 0);
        msgCdsBottomSheetFragment.A01 = new LDX(nh1A00);
    }

    public static final void A08(MsgCdsBottomSheetFragment msgCdsBottomSheetFragment, boolean z) {
        if (msgCdsBottomSheetFragment.isAdded()) {
            C0X0 parentFragmentManager = msgCdsBottomSheetFragment.getParentFragmentManager();
            if (msgCdsBottomSheetFragment.A08 && parentFragmentManager.A0T() == 1) {
                FragmentActivity activity = msgCdsBottomSheetFragment.getActivity();
                if (activity != null) {
                    activity.finishAfterTransition();
                    return;
                }
                return;
            }
            if (parentFragmentManager.A0T() > 1 && !parentFragmentManager.A0B && !z) {
                parentFragmentManager.A0v();
                return;
            }
            FragmentActivity activity2 = msgCdsBottomSheetFragment.getActivity();
            if (activity2 != null) {
                activity2.finish();
                if (msgCdsBottomSheetFragment.A09) {
                    activity2.overridePendingTransition(R.anim._name_removed__res_0x7f01001a, R.anim._name_removed__res_0x7f01001a);
                } else {
                    activity2.overridePendingTransition(R.anim._name_removed__res_0x7f01001a, R.anim._name_removed__res_0x7f01001d);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x0335, code lost:
    
        if (r51.A06 == null) goto L238;
     */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0347  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A09(Bundle bundle, MsgCdsBottomSheetFragment msgCdsBottomSheetFragment, boolean z) {
        MZX mzx;
        LDX ldx;
        Deque<C44937LDf> deque;
        LDX ldx2;
        EnumC39955Ixc enumC39955IxcValueOf;
        MI1 mi1;
        msgCdsBottomSheetFragment.A08 = bundle.getBoolean("shared_element_enabled", false);
        msgCdsBottomSheetFragment.A00 = z ? bundle.getInt("bottom_sheet_id", -1) : AbstractC47549MkF.A00.incrementAndGet();
        if (z) {
            Context contextRequireContext = msgCdsBottomSheetFragment.requireContext();
            mzx = null;
            NH1 nh1 = (NH1) N4H.A01(bundle, NH1.class, "bottom_sheet_config");
            if (nh1 != null) {
                ldx = new LDX(nh1);
                Object objA01 = N4H.A01(bundle, Deque.class, "nav_stack");
                if ((objA01 instanceof Deque) && (deque = (Deque) objA01) != null) {
                    int i = bundle.getInt("bottom_sheet_id", -1);
                    Deque deque2 = ldx.A0O;
                    deque2.clear();
                    ldx.A0L = true;
                    if (!(deque instanceof Collection) || !deque.isEmpty()) {
                        for (C44937LDf c44937LDf : deque) {
                            if (!c44937LDf.A03.Clf(contextRequireContext, i)) {
                                break;
                            }
                            c44937LDf.A00 = null;
                            deque2.add(c44937LDf);
                        }
                    }
                }
            }
            return false;
        }
        Bundle bundle2 = bundle.getBundle("foa_bottom_sheet_config");
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Open sheet config should be present in the bundle with 'foa_bottom_sheet_config' key");
        }
        AbstractC44810L6p.A17(bundle2, NH1.class);
        bundle2.getInt("container_identifier");
        String string = bundle2.getString("layout_config_type");
        OYW c49952O5p = LE0.A00;
        if (!C24750yX.areEqual(string, "full_screen")) {
            c49952O5p = C49953O5q.A00;
            if (!C24750yX.areEqual(string, "full_screen_dialog")) {
                if (C24750yX.areEqual(string, "full_sheet_dialog")) {
                    Bundle bundle3 = bundle2.getBundle("layout_config");
                    if (bundle3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC44810L6p.A17(bundle3, LES.class);
                    c49952O5p = new LES(bundle3.containsKey("start_anchor_height_fraction") ? Float.valueOf(bundle3.getFloat("start_anchor_height_fraction")) : null, bundle3.getBoolean("resist_dismiss_above_start_anchor"), bundle3.getBoolean("support_underlay", false));
                } else if (C24750yX.areEqual(string, "fixed_height_dialog")) {
                    Bundle bundle4 = bundle2.getBundle("layout_config");
                    if (bundle4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC44810L6p.A17(bundle4, LG3.class);
                    c49952O5p = new LG3(bundle4.getFloat("height_fraction"), bundle4.getBoolean("support_underlay"));
                } else {
                    if (!C24750yX.areEqual(string, "wraps_content_dialog")) {
                        throw C18O.A0W("Unknown layout type: ", string);
                    }
                    Bundle bundle5 = bundle2.getBundle("layout_config");
                    if (bundle5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    AbstractC44810L6p.A17(bundle5, C49952O5p.class);
                    c49952O5p = new C49952O5p(bundle5.getFloat("height_fraction"), bundle5.getBoolean("support_underlay"));
                }
            }
        }
        OYW oyw = c49952O5p;
        String string2 = bundle2.getString("dark_mode");
        if (string2 == null || (enumC39955IxcValueOf = EnumC39955Ixc.valueOf(string2)) == null) {
            enumC39955IxcValueOf = EnumC39955Ixc.A02;
        }
        LFq lFqA00 = AbstractC44979LFr.A00(AbstractC44810L6p.A0i(bundle2, "drag_to_dismiss", LFq.A03.toString()));
        MJA mjaA00 = AbstractC47442MiC.A00(AbstractC44810L6p.A0i(bundle2, "background_mode", MJA.A07.toString()));
        MJ6 mj6A00 = AbstractC47444MiE.A00(AbstractC44810L6p.A0i(bundle2, "dimmed_background_tap_to_dismiss", MJ6.A03.toString()));
        String string3 = EnumC36980HgU.A02.toString();
        EnumC36980HgU enumC36980HgUA00 = AbstractC36981HgV.A00(AbstractC44810L6p.A0i(bundle2, "animation_type", string3));
        EnumC36980HgU enumC36980HgUA002 = AbstractC36981HgV.A00(AbstractC44810L6p.A0i(bundle2, "dismiss_animation_type", string3));
        boolean z2 = bundle2.getBoolean("should_clear_top_activity", false);
        boolean z3 = bundle2.getBoolean("activity_clear_task", false);
        ColorData colorData = (ColorData) bundle2.getParcelable("dimmed_background_color");
        ColorData colorData2 = (ColorData) bundle2.getParcelable("background_overlay_color");
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = (CdsOpenScreenConfig$BottomSheetMargins) bundle2.getParcelable("bottom_sheet_margins");
        LEA leaA00 = AbstractC47443MiD.A00(AbstractC44810L6p.A0i(bundle2, "corner_style", LEA.A03.toString()));
        Float fValueOf = bundle2.containsKey("corner_radius") ? Float.valueOf(bundle2.getFloat("corner_radius")) : null;
        CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback = (CdsOpenScreenDismissCallback) N4H.A01(bundle2, CdsOpenScreenDismissCallback.class, "on_dismiss_callback");
        N4H.A01(bundle2, OSW.class, "native_custom_loading_view_resolver");
        boolean z4 = bundle2.getBoolean("native_use_slide_animation_for_full_screen", false);
        boolean z5 = bundle2.getBoolean("disable_loading_screen_cancel_button", false);
        String string4 = bundle2.getString("bloks_screen_id", null);
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan = (CdsBottomSheetTopSpan) bundle2.getParcelable("bottom_sheet_top_span");
        boolean z6 = bundle2.getBoolean("slide_to_anchor_immediately");
        boolean z7 = bundle2.getBoolean("render_behind_navbar");
        boolean z8 = bundle2.getBoolean("disable_fade_out_gradient_background");
        boolean z9 = bundle2.getBoolean("remove_gradient_background");
        CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = (CdsBottomSheetDimmingBehaviour) bundle2.getParcelable("dimming_behaviour");
        if (cdsBottomSheetDimmingBehaviour == null) {
            cdsBottomSheetDimmingBehaviour = CdsBottomSheetDimmingBehaviour.Default.A00;
        }
        String string5 = bundle2.getString("keyboard_mode");
        Integer numA00 = string5 != null ? AbstractC48468N6i.A00(string5) : C0RG.A00;
        ColorData colorData3 = bundle2.containsKey("solid_background_color") ? (ColorData) bundle2.getParcelable("solid_background_color") : null;
        boolean z10 = bundle2.getBoolean("skip_exit_animation", false);
        boolean z11 = bundle2.getBoolean("enable_full_screen_edge_to_edge");
        ColorData colorData4 = bundle2.containsKey("drag_handle_color") ? (ColorData) bundle2.getParcelable("drag_handle_color") : null;
        Float fValueOf2 = bundle2.containsKey("drag_handle_top_bound_px") ? Float.valueOf(bundle2.getFloat("drag_handle_top_bound_px", 0.0f)) : null;
        String strA0i = AbstractC44810L6p.A0i(bundle2, "bottom_sheet_top_margins", "EMPTY");
        int i2 = 0;
        MI1[] mi1Arr = (MI1[]) MI1.A00.toArray(new MI1[0]);
        int length = mi1Arr.length;
        while (true) {
            if (i2 >= length) {
                C28901Gt.A01(C1HA.A03, LG4.A0d, AbstractC10760Rg.A0Z("Error finding BottomSheetTopMargin enum value for ", strA0i), null);
                mi1 = MI1.A04;
                break;
            }
            mi1 = mi1Arr[i2];
            if (C24750yX.areEqual(mi1.name(), strA0i)) {
                break;
            }
            i2++;
        }
        NH1 nh12 = new NH1(enumC36980HgUA00, enumC36980HgUA002, colorData, colorData2, colorData3, colorData4, mi1, cdsBottomSheetDimmingBehaviour, cdsBottomSheetTopSpan, mjaA00, cdsOpenScreenConfig$BottomSheetMargins, leaA00, mj6A00, lFqA00, cdsOpenScreenDismissCallback, oyw, enumC39955IxcValueOf, fValueOf, fValueOf2, numA00, string4, (Function1) N4H.A01(bundle2, Function1.class, "on_back_pressed"), z2, z3, z4, z5, z6, z7, z8, z9, z11, z10);
        msgCdsBottomSheetFragment.A07 = nh12.A0H;
        msgCdsBottomSheetFragment.A09 = nh12.A0U;
        mzx = null;
        ldx = new LDX(nh12);
        msgCdsBottomSheetFragment.A01 = ldx;
        int i3 = bundle.getInt("containerArguments", -1);
        Object objA02 = i3 == -1 ? null : AbstractC42008Jth.A02(MZX.class, Integer.valueOf(i3));
        msgCdsBottomSheetFragment.A06 = objA02 instanceof MZX ? (MZX) objA02 : mzx;
        if (z) {
            LDX ldx3 = msgCdsBottomSheetFragment.A01;
            if (ldx3 != null) {
                if (ldx3.A0C()) {
                }
                ldx2 = msgCdsBottomSheetFragment.A01;
                if (ldx2 != null) {
                }
            }
        } else {
            ldx2 = msgCdsBottomSheetFragment.A01;
            if (ldx2 != null) {
                C50368OOe c50368OOe = new C50368OOe(msgCdsBottomSheetFragment, 46);
                C44944LDo c44944LDo = new C44944LDo();
                C56252Rz4 c56252Rz4 = new C56252Rz4(msgCdsBottomSheetFragment, 44);
                C49954O5r c49954O5r = new C49954O5r();
                c49954O5r.A00 = ldx2;
                c49954O5r.A01 = "msg_cds_fragment_screen_uninitialized";
                c49954O5r.A02 = c56252Rz4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c44944LDo.A04 = c49954O5r;
                c44944LDo.A00 = msgCdsBottomSheetFragment;
                c44944LDo.A01 = ldx2;
                c44944LDo.A03 = c50368OOe;
                C48180MvQ c48180MvQ = new C48180MvQ();
                c48180MvQ.A00 = msgCdsBottomSheetFragment;
                c48180MvQ.A02 = c44944LDo;
                c48180MvQ.A07 = z;
                c48180MvQ.A06 = new ArrayMap(EnumC46564MFr.A00.size());
                LE5 le5 = new LE5(c48180MvQ, 0);
                c48180MvQ.A03 = le5;
                msgCdsBottomSheetFragment.getLifecycle().addObserver(le5);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c44944LDo.A02 = c48180MvQ;
                ldx2.A04 = c48180MvQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                msgCdsBottomSheetFragment.A02 = c44944LDo;
                if (bundle.getBoolean("new_full_screen_activity") && A0A(msgCdsBottomSheetFragment)) {
                    msgCdsBottomSheetFragment.A05 = MaC.A00(AbstractC44810L6p.A0i(bundle, "renders_in_unsafe_area", "none"));
                }
                new LDJ(z ? bundle : null, msgCdsBottomSheetFragment, msgCdsBottomSheetFragment);
                return true;
            }
        }
        C24750yX.A0O("bottomSheetDelegate");
        throw C0RU.createAndThrow();
    }

    public static final boolean A0A(MsgCdsBottomSheetFragment msgCdsBottomSheetFragment) {
        LDX ldx = msgCdsBottomSheetFragment.A01;
        if (ldx != null) {
            return ldx.A08.A0G instanceof LE0;
        }
        C24750yX.A0O("bottomSheetDelegate");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01c9  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dialog A0y(Bundle bundle) {
        List listA02;
        Fragment fragment;
        ColorData colorData;
        Iterator it;
        Fragment fragment2;
        String str;
        LDX ldx = this.A01;
        if (ldx == null) {
            str = "bottomSheetDelegate";
        } else {
            Context contextRequireContext = requireContext();
            NH1 nh1 = ldx.A08;
            ldx.A0B = new LE4(contextRequireContext, nh1.A0H);
            OYW oyw = nh1.A0G;
            if (oyw instanceof LE0) {
                throw AnonymousClass001.A0q("onFragmentCreateDialog() is not supported for CDS full screen.");
            }
            if (!(oyw instanceof InterfaceC50854OfQ)) {
                throw AnonymousClass001.A0q("onCreateDialog() is not supported for CDS full screen.");
            }
            LEK lek = new LEK(contextRequireContext, nh1.A0K, nh1.A0P);
            OYW oyw2 = nh1.A0G;
            C24750yX.A0K(oyw2, "null cannot be cast to non-null type com.meta.foa.cds.DialogLayoutConfig");
            InterfaceC50854OfQ interfaceC50854OfQ = (InterfaceC50854OfQ) oyw2;
            MJ6 mj6 = nh1.A0E;
            MaB maB = MaB.$redex_init_class;
            int iOrdinal = mj6.ordinal();
            if (iOrdinal == -1) {
                AbstractC36971HgL.A02("CDSBloksBottomSheetDialogHelper", AnonymousClass001.A0Z(mj6, "Invalid enum value for DimmedBackgroundTapToDismiss: ", AnonymousClass001.A0k()));
            } else if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    lek.setCanceledOnTouchOutside(true);
                } else {
                    if (iOrdinal != 2) {
                        throw C18N.A16();
                    }
                    lek.setCanceledOnTouchOutside(false);
                }
            }
            EnumC36980HgU enumC36980HgU = nh1.A01;
            EnumC36980HgU enumC36980HgU2 = EnumC36980HgU.A04;
            if (enumC36980HgU == enumC36980HgU2) {
                lek.A0G = true;
            }
            if (nh1.A00 == enumC36980HgU2) {
                lek.A0I = true;
            }
            N4F.A00(lek, nh1.A0C, nh1);
            N4F.A01(lek, interfaceC50854OfQ, nh1);
            if (lek.A0J) {
                lek.A0J = false;
            }
            if (!lek.A0D) {
                lek.A0D = true;
                LEK.A02(lek, lek.A00);
            }
            LEH leh = lek.A0A;
            leh.A0E = true;
            if (nh1.A03()) {
                C48948Nds c48948Nds = C48948Nds.A00;
                leh.A09 = Collections.singletonList(LEK.A0N);
                leh.A05 = c48948Nds;
            }
            LE4 le4 = new LE4(contextRequireContext, nh1.A0H);
            CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = nh1.A09;
            int iA00 = AbstractC47119Mcf.A00(contextRequireContext, SXB.A0n, le4);
            if (lek.A02 != iA00) {
                lek.A02 = iA00;
                LEK.A02(lek, lek.A00);
            }
            lek.A05(Color.alpha(iA00) / 255.0f);
            if (!C24750yX.areEqual(cdsBottomSheetDimmingBehaviour, CdsBottomSheetDimmingBehaviour.Default.A00)) {
                if (!(cdsBottomSheetDimmingBehaviour instanceof CdsBottomSheetDimmingBehaviour.FixedAlpha)) {
                    throw C18N.A16();
                }
                float f = ((CdsBottomSheetDimmingBehaviour.FixedAlpha) cdsBottomSheetDimmingBehaviour).A00;
                Float f2 = lek.A0C;
                if (f2 == null || f2.floatValue() != f) {
                    lek.A0C = Float.valueOf(f);
                    LEK.A02(lek, lek.A00);
                }
            }
            Window window = lek.getWindow();
            if (window != null) {
                window.setStatusBarColor(0);
            }
            ldx.A07 = lek;
            lek.A07 = new C48945Ndp(contextRequireContext, ldx);
            C36809Hdd c36809Hdd = lek.A0B;
            LDX.A05(ldx, c36809Hdd);
            if (((InterfaceC50854OfQ) oyw).BH5()) {
                MaaMessengerBrandingBackgroundDrawable maaMessengerBrandingBackgroundDrawable = new MaaMessengerBrandingBackgroundDrawable(contextRequireContext);
                if (ldx.A0B != null) {
                    ldx.A01 = maaMessengerBrandingBackgroundDrawable;
                    lek.setOnShowListener(new DialogInterfaceOnShowListenerC36994Hgi(maaMessengerBrandingBackgroundDrawable, 0));
                    LDX.A05(ldx, c36809Hdd);
                    LDX.A01(contextRequireContext, ldx, new C44934LDc(ldx.A08.A0K));
                    if (ldx.A08.A0G.Aq3()) {
                        leh.A0C = false;
                    }
                    listA02 = LBN.A02(LBN.A00(contextRequireContext));
                    fragment = null;
                    if (listA02 != null && !listA02.isEmpty()) {
                        it = listA02.iterator();
                        while (it.hasNext() && (fragment2 = (Fragment) it.next()) != this) {
                            fragment = fragment2;
                        }
                        break;
                    }
                    boolean z = false;
                    if (!AbstractC47550MkG.A00) {
                        if (!HY6.A00.DE9() || !(fragment instanceof InterfaceC50494OVh)) {
                            z = !ldx.A08.A0R;
                        } else if (!((InterfaceC50494OVh) fragment).AcL().A01.A08.A0G.Ads() && ldx.A08.A0G.Ads()) {
                            z = true;
                        }
                    }
                    ldx.A0I = z;
                    if ((fragment instanceof MsgCdsBottomSheetFragment) || ((fragment instanceof InterfaceC50494OVh) && ((InterfaceC50494OVh) fragment).AcL().A01.A08.A05 != null)) {
                        colorData = ldx.A08.A05;
                        if (colorData != null) {
                            InterfaceC44388Kvr interfaceC44388Kvr = ldx.A0B;
                            if (interfaceC44388Kvr != null) {
                                if (AbstractC44812L6r.A00(colorData, interfaceC44388Kvr) == 0) {
                                    lek.A05(0.0f);
                                    return lek;
                                }
                            }
                        }
                    } else {
                        MsgCdsBottomSheetFragment msgCdsBottomSheetFragment = (MsgCdsBottomSheetFragment) fragment;
                        ldx.A0A = msgCdsBottomSheetFragment;
                        ColorData colorData2 = ldx.A08.A05;
                        if (colorData2 != null) {
                            msgCdsBottomSheetFragment.A1R(colorData2);
                        }
                        lek.A05(0.0f);
                        lek.A05 = new C47642Mll(fragment);
                    }
                    return lek;
                }
                str = "isDarkModeProvider";
            } else {
                LDX.A05(ldx, c36809Hdd);
                LDX.A01(contextRequireContext, ldx, new C44934LDc(ldx.A08.A0K));
                if (ldx.A08.A0G.Aq3()) {
                }
                listA02 = LBN.A02(LBN.A00(contextRequireContext));
                fragment = null;
                if (listA02 != null) {
                    it = listA02.iterator();
                    while (it.hasNext()) {
                        fragment = fragment2;
                    }
                }
                boolean z2 = false;
                if (!AbstractC47550MkG.A00) {
                }
                ldx.A0I = z2;
                if (fragment instanceof MsgCdsBottomSheetFragment) {
                    colorData = ldx.A08.A05;
                    if (colorData != null) {
                    }
                    return lek;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    public void A14() {
        super.A14();
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        ldx.A0O.peek();
    }

    @Override // p000X.C4C1
    public void A19() {
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        ldx.A0O.peek();
    }

    public void A1R(ColorData colorData) {
        String str;
        LDX ldx = this.A01;
        if (ldx == null) {
            str = "bottomSheetDelegate";
        } else {
            requireContext();
            LDY ldy = ldx.A03;
            if (ldy == null) {
                return;
            }
            InterfaceC44388Kvr interfaceC44388Kvr = ldx.A0B;
            if (interfaceC44388Kvr != null) {
                int iA00 = AbstractC44812L6r.A00(colorData, interfaceC44388Kvr);
                ldy.A03 = iA00;
                ldy.A02 = Color.alpha(iA00);
                return;
            }
            str = "isDarkModeProvider";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String str;
        C44944LDo c44944LDo = this.A02;
        if (c44944LDo != null) {
            InterfaceC50492OVf interfaceC50492OVf = c44944LDo.A02.A04;
            if (interfaceC50492OVf == null) {
                C24750yX.A0O("behavior");
                throw C0RU.createAndThrow();
            }
            MZN mznAYr = interfaceC50492OVf.AYr();
            if (mznAYr != null && (str = mznAYr.A00) != null) {
                return str;
            }
        }
        return "";
    }

    @Override // p000X.InterfaceC50494OVh
    public C44944LDo AcL() {
        C44944LDo c44944LDo = this.A02;
        if (c44944LDo != null) {
            return c44944LDo;
        }
        C24750yX.A0O("delegatedBottomSheet");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC48512Bs
    public String B0w() {
        String str;
        C44944LDo c44944LDo = this.A02;
        if (c44944LDo != null) {
            InterfaceC50492OVf interfaceC50492OVf = c44944LDo.A02.A04;
            if (interfaceC50492OVf == null) {
                C24750yX.A0O("behavior");
                throw C0RU.createAndThrow();
            }
            MZN mznAYr = interfaceC50492OVf.AYr();
            if (mznAYr != null && (str = mznAYr.A01) != null) {
                return str;
            }
        }
        return "";
    }

    @Override // p000X.AbstractC48312Ay, p000X.C4AH
    public boolean Bqr() {
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        ldx.A08(requireContext());
        return true;
    }

    @Override // p000X.InterfaceC50499OVq
    public void C33() {
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        Deque deque = ldx.A0O;
        if (deque.isEmpty()) {
            ldx.A0J = true;
            return;
        }
        C44937LDf c44937LDf = (C44937LDf) deque.peek();
        if (c44937LDf != null) {
            c44937LDf.A03.C33();
        }
    }

    @Override // p000X.InterfaceC50499OVq
    public void C3y(Integer num) {
        C24750yX.A0G(num, 0);
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        boolean zA1W = C18O.A1W(num, C0RG.A0C);
        ldx.A0J = false;
        C44937LDf c44937LDf = (C44937LDf) ldx.A0O.peek();
        if (c44937LDf != null) {
            c44937LDf.A03.C3x(zA1W);
        }
    }

    @Override // p000X.InterfaceC50440OSt
    public void CPG(int i) {
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        if (i == 0) {
            LDY ldy = ldx.A03;
            if (ldy != null) {
                C36858HeT c36858HeT = ldx.A06;
                if (c36858HeT != null) {
                    c36858HeT.A02.post(new RunnableC36985HgZ(ldy, c36858HeT));
                }
                ldx.A0N = true;
                return;
            }
            return;
        }
        if (i != 5) {
            if (i == 6) {
                AbstractC44947LDr.A00(new RunnableC44946LDq(ldx, 0));
                ldx.A0N = false;
                C36858HeT c36858HeT2 = ldx.A06;
                if (c36858HeT2 != null) {
                    c36858HeT2.A02.post(new RunnableC44948LDs(c36858HeT2));
                    return;
                }
                return;
            }
            return;
        }
        C36859HeU c36859HeU = ldx.A05;
        LDY ldy2 = ldx.A03;
        if (c36859HeU == null || ldy2 == null) {
            return;
        }
        C36858HeT c36858HeT3 = ldx.A06;
        if (c36858HeT3 != null) {
            c36858HeT3.A02.post(new RunnableC44948LDs(c36858HeT3));
        }
        AbstractC44947LDr.A00(new RunnableC44946LDq(ldx, 8));
        c36859HeU.A00(ldy2, true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0033  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException, InvalidKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Object obj;
        int i;
        int iA02 = C0DX.A02(-258823987);
        super.onCreate(bundle);
        C36872Heh c36872Heh = new C36872Heh(this, 43);
        if (bundle != null) {
            Context contextRequireContext = requireContext();
            int i2 = bundle.getInt("bottom_sheet_id", -1);
            Activity activityA00 = LBN.A00(contextRequireContext);
            obj = (activityA00 == null || !(((i = bundle.getInt("containerArguments", -1)) == -1 || AbstractC42008Jth.A01(i) != null) && (activityA00 instanceof FragmentActivity) && i2 != -1 && bundle.getBoolean("allow_restoration", false) && C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, OOZ.A00)))) ? C46529MEb.A00 : C46530MEc.A00;
        } else {
            int i3 = requireArguments().getInt("containerArguments", -1);
            if (i3 == -1 || AbstractC42008Jth.A01(i3) != null) {
                obj = C46528MEa.A00;
            }
        }
        if (C24750yX.areEqual(obj, C46529MEb.A00)) {
            A06(bundle, this);
        } else if (C24750yX.areEqual(obj, C46528MEa.A00)) {
            c36872Heh.invoke(requireArguments());
        } else {
            if (!C24750yX.areEqual(obj, C46530MEc.A00)) {
                throw C18N.A16();
            }
            if (bundle == null) {
                throw AnonymousClass001.A0P("Attempting to restore bottom sheet with savedInstanceState null");
            }
            try {
                setArguments(bundle);
                if (!A09(bundle, this, true)) {
                    A06(bundle, this);
                }
            } catch (Exception e) {
                C18960nH.A0H("MsgCdsBottomSheetFragment", AbstractC10760Rg.A1C("Failed to restore bottom sheet: ", e), e);
                A06(bundle, this);
            }
        }
        C0DX.A08(2011195080, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ec  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        float fAIi;
        boolean z;
        Window windowA06;
        NH1 nh1;
        LDY ldy;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        Activity activityA00;
        int iA02 = C0DX.A02(656960477);
        LDX ldx = this.A01;
        if (ldx != null) {
            Context contextRequireContext = requireContext();
            Context context = getContext();
            boolean z2 = false;
            if (context != null && (AbstractC165617oR.A0A(context).screenLayout & 15) >= 3) {
                z2 = true;
            }
            ldx.A09 = this.A0B;
            NH1 nh12 = ldx.A08;
            LE4 le4 = new LE4(contextRequireContext, nh12.A0H);
            ldx.A0B = le4;
            C36857HeS c36857HeS = new C36857HeS(ldx, 0);
            C36860HeV c36860HeV = new C36860HeV(ldx, 0);
            EnumC36988Hgc enumC36988HgcBIl = HY6.A00.BIl();
            str = "isDarkModeProvider";
            ldx.A06 = new C36858HeT(contextRequireContext, c36857HeS, le4, nh12.A0O);
            InterfaceC44388Kvr interfaceC44388Kvr = ldx.A0B;
            if (interfaceC44388Kvr != null) {
                ldx.A05 = new C36859HeU(contextRequireContext, c36860HeV, c36857HeS, interfaceC44388Kvr);
                if (!z2 && (activityA00 = LBN.A00(contextRequireContext)) != null) {
                    ldx.A0F = Integer.valueOf(activityA00.getRequestedOrientation());
                    AbstractC55342df.A00(activityA00, 1);
                }
                boolean zBP5 = ldx.A08.A0G.BP5();
                LDV ldv = new LDV(contextRequireContext);
                ldv.A03 = zBP5;
                Context context2 = ldv.getContext();
                ldv.A01 = new FrameLayout(context2);
                Interpolator interpolator = C44939LDj.A08;
                if (context2 == null) {
                    C24750yX.A08();
                } else {
                    C44939LDj c44939LDj = new C44939LDj(context2);
                    ldv.A02 = c44939LDj;
                    c44939LDj.A01 = ldv.A03;
                    c44939LDj.setImportantForAccessibility(1);
                    C44939LDj c44939LDjA00 = ldv.A02;
                    if (c44939LDjA00 == null) {
                        c44939LDjA00 = ldv.A00();
                    }
                    ldv.addView(c44939LDjA00);
                    ViewGroup viewGroup2 = ldv.A01;
                    if (viewGroup2 != null) {
                        ldv.addView(viewGroup2);
                        ldx.A02 = ldv;
                        C44939LDj c44939LDjA002 = ldv.A02;
                        if (c44939LDjA002 == null) {
                            c44939LDjA002 = ldv.A00();
                        }
                        c44939LDjA002.A00 = ldx;
                        InterfaceC44388Kvr interfaceC44388Kvr2 = ldx.A0B;
                        if (interfaceC44388Kvr2 != null) {
                            NH1 nh13 = ldx.A08;
                            boolean z3 = ldx.A0I;
                            C56252Rz4 c56252Rz4 = new C56252Rz4(ldx, 41);
                            C24750yX.A0G(nh13, 3);
                            C24750yX.A0G(enumC36988HgcBIl, 4);
                            Float f = nh13.A0I;
                            if (f != null) {
                                fAIi = f.floatValue();
                            } else {
                                Integer num = C0RG.A0C;
                                C24750yX.A0G(num, 1);
                                fAIi = S27.A00(enumC36988HgcBIl).AIi(num);
                            }
                            float fA00 = AbstractC36836He5.A00(contextRequireContext, fAIi);
                            LEA lea = nh13.A0D;
                            LEB leb = LEB.$redex_init_class;
                            LDY ldy2 = new LDY(contextRequireContext, ldv, HY6.A03(S2E.A1l), HY6.A03(S2E.A2z), nh13, interfaceC44388Kvr2, c56252Rz4, lea.ordinal() != 1 ? AbstractC36863HeY.A00(fA00) : new float[]{fA00, fA00, fA00, fA00, 0.0f, 0.0f, 0.0f, 0.0f}, enumC36988HgcBIl != EnumC36988Hgc.A0E ? 0.08f : 0.15f, z3);
                            AbstractC37057Hhq abstractC37057Hhq = ldx.A01;
                            if (abstractC37057Hhq != null && (viewTreeObserver = ldy2.getViewTreeObserver()) != null) {
                                viewTreeObserver.addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC36989Hgd(0, abstractC37057Hhq, ldx, ldy2));
                            }
                            ldx.A03 = ldy2;
                            Integer num2 = ldx.A08.A0K;
                            C44937LDf c44937LDf = (C44937LDf) ldx.A0O.peek();
                            if (c44937LDf != null) {
                                InterfaceC50568OZd interfaceC50568OZd = c44937LDf.A03;
                                LDX.A04(ldx, interfaceC50568OZd);
                                if (c44937LDf.A00 != null) {
                                    throw AnonymousClass001.A0P("NavStack entry should have no view associated at Fragment's view creation");
                                }
                                View viewBO0 = interfaceC50568OZd.BO0(contextRequireContext);
                                c44937LDf.A00 = viewBO0;
                                C44939LDj c44939LDjA003 = ldv.A00();
                                EnumC36980HgU enumC36980HgU = EnumC36980HgU.A02;
                                C24750yX.A0G(viewBO0, 0);
                                C44939LDj.A01(viewBO0, enumC36980HgU, c44939LDjA003, false, true);
                                LDX.A02(interfaceC50568OZd.ArK(), ldx);
                                interfaceC50568OZd.Ce8(ldx.A0C);
                                interfaceC50568OZd.C33();
                                num2 = c44937LDf.A01.A0K;
                            }
                            Window windowA062 = ldx.A06(contextRequireContext);
                            if (windowA062 != null && (decorView = windowA062.getDecorView()) != null) {
                                boolean fitsSystemWindows = decorView.getFitsSystemWindows();
                                z = true;
                                if (!fitsSystemWindows) {
                                }
                                ldx.A0M = z;
                                windowA06 = ldx.A06(contextRequireContext);
                                if (windowA06 != null) {
                                }
                                nh1 = ldx.A08;
                                if (nh1.A0G instanceof LE0) {
                                }
                                if (this.A08) {
                                }
                                C0DX.A08(1995597418, iA02);
                                return ldy;
                            }
                            z = false;
                            ldx.A0M = z;
                            windowA06 = ldx.A06(contextRequireContext);
                            if (windowA06 != null) {
                                InterfaceC44388Kvr interfaceC44388Kvr3 = ldx.A0B;
                                if (interfaceC44388Kvr3 != null) {
                                    LED.A00.A01(windowA06, Boolean.valueOf(interfaceC44388Kvr3.BWL()), AbstractC22353AkE.A0q(ldx.A08.A0G instanceof LE0), 0, 0, true);
                                }
                            }
                            nh1 = ldx.A08;
                            if (nh1.A0G instanceof LE0) {
                                ldy = ldy2;
                            } else {
                                boolean z4 = nh1.A0P ? false : true;
                                C36809Hdd c36809Hdd = new C36809Hdd(contextRequireContext);
                                c36809Hdd.A03(num2);
                                c36809Hdd.A04(z4);
                                c36809Hdd.A05(z4);
                                c36809Hdd.A06(false);
                                c36809Hdd.addView(ldy2);
                                LDX.A05(ldx, c36809Hdd);
                                ldy = c36809Hdd;
                            }
                            if (this.A08) {
                                ViewTreeObserverOnPreDrawListenerC11420Ug.A00(ldy, new O9N(this));
                            }
                            C0DX.A08(1995597418, iA02);
                            return ldy;
                        }
                    } else {
                        str = "headerContainer";
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
        str = "bottomSheetDelegate";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-919092585);
        super.onDestroy();
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        FragmentActivity activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations() || !ldx.A0C() || !C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, OOZ.A00))) {
            Deque deque = ldx.A0O;
            Object objPeek = deque.peek();
            Iterator it = deque.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C44937LDf c44937LDf = (C44937LDf) it.next();
                if (C24750yX.areEqual(c44937LDf, objPeek)) {
                    c44937LDf.A03.C3x(true);
                }
                c44937LDf.A03.destroy();
            }
            deque.clear();
            Integer num = ldx.A0F;
            if (num != null) {
                int iIntValue = num.intValue();
                Activity activityA00 = LBN.A00(contextRequireContext);
                if (activityA00 != null) {
                    AbstractC55342df.A00(activityA00, iIntValue);
                    ldx.A0F = null;
                }
            }
            ldx.A0A = null;
            ldx.A07();
        }
        C0DX.A08(-554145626, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        Window windowA06;
        int iA02 = C0DX.A02(-1188750845);
        super.onDestroyView();
        LDX ldx = this.A01;
        if (ldx != null) {
            Context contextRequireContext = requireContext();
            Integer num = ldx.A0G;
            if (num != null) {
                int iIntValue = num.intValue();
                Window windowA062 = ldx.A06(contextRequireContext);
                if (windowA062 != null) {
                    windowA062.setSoftInputMode(iIntValue);
                }
                ldx.A0G = null;
            }
            if (ldx.A0M && (windowA06 = ldx.A06(contextRequireContext)) != null) {
                LED.A00.A01(windowA06, null, null, null, null, false);
            }
            MsgCdsBottomSheetFragment msgCdsBottomSheetFragment = ldx.A0A;
            if (msgCdsBottomSheetFragment != null) {
                LDX ldx2 = msgCdsBottomSheetFragment.A01;
                if (ldx2 != null) {
                    LDY ldy = ldx2.A03;
                    if (ldy != null) {
                        ldy.setForeground(null);
                    }
                }
                str = "bottomSheetDelegate";
            }
            LDV ldv = ldx.A02;
            if (ldv != null) {
                ViewGroup viewGroup = ldv.A01;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                } else {
                    str = "headerContainer";
                }
            }
            Deque deque = ldx.A0O;
            Iterator it = deque.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C44937LDf c44937LDf = (C44937LDf) it.next();
                if (c44937LDf.A00 != null) {
                    if (c44937LDf.equals(deque.peek())) {
                        c44937LDf.A03.stop();
                    }
                    c44937LDf.A03.Bts();
                    c44937LDf.A00 = null;
                }
            }
            C36858HeT c36858HeT = ldx.A06;
            if (c36858HeT != null) {
                c36858HeT.A00 = null;
            }
            ldx.A06 = null;
            C36859HeU c36859HeU = ldx.A05;
            if (c36859HeU != null) {
                c36859HeU.A00 = null;
            }
            ldx.A05 = null;
            C0DX.A08(-1481016299, iA02);
            return;
        }
        str = "bottomSheetDelegate";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(1486366086);
        super.onDetach();
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback = ldx.A08.A02;
        if (cdsOpenScreenDismissCallback != null) {
            cdsOpenScreenDismissCallback.C0y(ldx.A00);
        }
        Runnable runnable = ldx.A0H;
        if (runnable != null) {
            runnable.run();
        }
        ldx.A03 = null;
        ldx.A02 = null;
        ldx.A07 = null;
        ldx.A0H = null;
        ldx.A09 = null;
        C0DX.A08(2055019118, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        C44937LDf c44937LDf;
        int iA02 = C0DX.A02(-2145683871);
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isChangingConfigurations()) {
            LDX ldx = this.A01;
            if (ldx == null) {
                C24750yX.A0O("bottomSheetDelegate");
                throw C0RU.createAndThrow();
            }
            if (ldx.A0C() && C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, OOZ.A00)) && (c44937LDf = (C44937LDf) ldx.A0O.peek()) != null) {
                c44937LDf.A03.ANz();
            }
        }
        C0DX.A08(1883230385, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-929453828);
        super.onResume();
        LDX ldx = this.A01;
        if (ldx != null) {
            Context contextRequireContext = requireContext();
            if (ldx.A0L && C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, OOZ.A00))) {
                ldx.A0L = false;
                C44937LDf c44937LDf = (C44937LDf) ldx.A0O.pollFirst();
                if (c44937LDf != null) {
                    LDX.A00(contextRequireContext, ldx, C44943LDn.A01(c44937LDf.A02, c44937LDf.A01.A0K), c44937LDf.A03, new C44935LDd(EnumC36980HgU.A02));
                }
            }
            Bundle bundleRequireArguments = requireArguments();
            LDX ldx2 = this.A01;
            if (ldx2 != null) {
                if (C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, OOZ.A00))) {
                    int i = bundleRequireArguments.getInt("containerArguments", -1);
                    if (i != -1) {
                        AbstractC42008Jth.A04(Integer.valueOf(i));
                    }
                    ldx2.A07();
                }
                C0DX.A08(-1633504307, iA02);
                return;
            }
        }
        C24750yX.A0O("bottomSheetDelegate");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        EnumC46564MFr enumC46564MFrB5v;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("is_fullscreen", A0A(this));
        String string = requireArguments().getString("containerType");
        LDX ldx = this.A01;
        if (ldx == null || string == null) {
            return;
        }
        MZX mzx = this.A06;
        int i = this.A00;
        if (mzx == null || i == -1 || !C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, OOZ.A00))) {
            return;
        }
        if (!ldx.A0C()) {
            bundle.putBoolean("allow_restoration", false);
            return;
        }
        ldx.A07();
        bundle.putBoolean("allow_restoration", true);
        Deque deque = ldx.A0O;
        ldx.A0E = N4H.A00(bundle, deque, "nav_stack");
        ldx.A0D = N4H.A00(bundle, ldx.A08, "bottom_sheet_config");
        C44937LDf c44937LDf = (C44937LDf) deque.peek();
        if (c44937LDf != null && (enumC46564MFrB5v = c44937LDf.A03.B5v()) != null) {
            bundle.putString("cds_platform", enumC46564MFrB5v.name());
        }
        C44937LDf c44937LDf2 = (C44937LDf) deque.peek();
        if (c44937LDf2 != null) {
            bundle.putString("dark_mode_config", c44937LDf2.A01.A0H.name());
        }
        C44937LDf c44937LDf3 = (C44937LDf) deque.peek();
        if (c44937LDf3 != null) {
            bundle.putString("initial_keyboard_mode", AbstractC48468N6i.A01(c44937LDf3.A01.A0K));
        }
        N4H.A00(bundle, mzx, "containerArguments");
        bundle.putInt("bottom_sheet_id", i);
        bundle.putString("containerType", string);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        LDY ldy;
        C36830Hdz c36830Hdz;
        int iA02 = C0DX.A02(1323326394);
        super.onStart();
        LDX ldx = this.A01;
        if (ldx == null) {
            C24750yX.A0O("bottomSheetDelegate");
            throw C0RU.createAndThrow();
        }
        NH1 nh1 = ldx.A08;
        if (!nh1.A0N && !nh1.A0R && (ldy = ldx.A03) != null && HY6.A00.DE9() && ldy.A04 == null && (c36830Hdz = ldy.A07) != null && c36830Hdz.getAlpha() != 0.0f) {
            if (c36830Hdz.getVisibility() == 0 || c36830Hdz.getAlpha() == 0.0f) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = c36830Hdz.animate();
                viewPropertyAnimatorAnimate.setDuration(600L);
                viewPropertyAnimatorAnimate.setStartDelay(500L);
                viewPropertyAnimatorAnimate.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
                viewPropertyAnimatorAnimate.alpha(0.0f);
                viewPropertyAnimatorAnimate.withEndAction(new LE8(c36830Hdz, ldy));
                viewPropertyAnimatorAnimate.start();
                ldy.A04 = viewPropertyAnimatorAnimate;
            } else {
                c36830Hdz.setAlpha(0.0f);
            }
        }
        LEC.A00.post(new RunnableC44951LDw(this));
        C0DX.A08(685456733, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        Integer num;
        int iA02 = C0DX.A02(551673197);
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (((num = this.A05) == C0RG.A00 || num == C0RG.A0C) && A0A(this))) {
            Integer num2 = this.A04;
            if (num2 != null) {
                window.getDecorView().setVisibility(num2.intValue());
            }
            Integer num3 = this.A03;
            if (num3 != null) {
                window.setStatusBarColor(num3.intValue());
            }
        }
        C0DX.A08(477186625, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null || !A0A(this) || getContext() == null) {
            return;
        }
        View decorView = window.getDecorView();
        Context contextRequireContext = requireContext();
        EnumC39955Ixc enumC39955Ixc = this.A07;
        C24750yX.A0G(enumC39955Ixc, 1);
        decorView.setBackgroundColor(new LE4(contextRequireContext, enumC39955Ixc).BWL() ? -15851474 : -1313795);
    }
}
