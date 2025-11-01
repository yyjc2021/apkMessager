package com.facebook.messaging.media.mediapicker.standalone.composer.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.fragment.event.OnAttachFragmentEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryCloseLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryCollapsedLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryExpandedLoggingEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.sticker.event.AfterSoftInputClosedEvent;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;
import p000X.AbstractC069208n;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC167517se;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC43401vU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0B9;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C137236bs;
import p000X.C143526nJ;
import p000X.C146836tE;
import p000X.C149666y5;
import p000X.C18P;
import p000X.C22554AnZ;
import p000X.C24750yX;
import p000X.C26919Cli;
import p000X.C26920Clj;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28147DNx;
import p000X.C28171DOv;
import p000X.C29332Dqv;
import p000X.C29680DwZ;
import p000X.C2N6;
import p000X.C6HL;
import p000X.C74n;
import p000X.C7VF;
import p000X.DG1;
import p000X.DXI;
import p000X.DYf;
import p000X.ECE;

/* loaded from: classes6.dex */
public final class StandaloneMediaPickerFragment extends ExpandableBottomSheetDialogFragment {
    public int A00;
    public LithoView A01;
    public LithoView A02;
    public LithoView A03;
    public C137236bs A04;
    public final C273418w A05 = C273318u.A00(83236);
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C26920Clj A09;

    public StandaloneMediaPickerFragment() {
        Integer num = C0RG.A0C;
        this.A06 = AnonymousClass016.A00(num, C29332Dqv.A00);
        this.A09 = new C26920Clj();
        this.A07 = C29680DwZ.A01(num, this, 3);
        this.A08 = C29680DwZ.A01(num, this, 6);
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public float A1R() {
        return 0.7f;
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public View A1S() {
        return this.A03;
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public View A1T(Context context) {
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            return lithoView;
        }
        C24750yX.A0O("gridView");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public void A1V() {
        C137236bs c137236bs = this.A04;
        if (c137236bs == null) {
            C24750yX.A0O("composerContext");
            throw C0RU.createAndThrow();
        }
        AbstractC167517se.A02(c137236bs, GalleryCollapsedLoggingEvent.A00);
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public void A1W() {
        C137236bs c137236bs = this.A04;
        if (c137236bs != null) {
            AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
            C137236bs c137236bs2 = this.A04;
            if (c137236bs2 != null) {
                AbstractC167517se.A02(c137236bs2, AfterSoftInputClosedEvent.A03);
                C137236bs c137236bs3 = this.A04;
                if (c137236bs3 != null) {
                    AbstractC167517se.A02(c137236bs3, GalleryExpandedLoggingEvent.A00);
                    return;
                }
            }
        }
        C24750yX.A0O("composerContext");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public boolean A1X() {
        return true;
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public boolean A1Y() {
        return true;
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public boolean A1Z() {
        return true;
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public boolean A1a() {
        return ((C149666y5) this.A06.getValue()).A00();
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment
    public boolean A1b() {
        return this.A09.A00;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        super.onActivityResult(i, i2, intent);
        if (intent != null) {
            String strA00 = ECE.A00(376);
            if (intent.hasExtra(strA00) && (stringExtra = intent.getStringExtra(strA00)) != null && stringExtra.length() != 0 && this.A04 != null) {
                C74n c74n = new C74n(AbstractC165607oQ.A0A(stringExtra), null, null, null, AnonymousClass001.A0x(), System.nanoTime());
                C137236bs c137236bs = this.A04;
                if (c137236bs == null) {
                    C24750yX.A0O("composerContext");
                    throw C0RU.createAndThrow();
                }
                AbstractC167517se.A02(c137236bs, c74n);
            }
        }
        C137236bs c137236bs2 = this.A04;
        if (c137236bs2 != null) {
            AbstractC167517se.A02(c137236bs2, C7VF.A00(intent, i, i2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        C137236bs c137236bs = this.A04;
        if (c137236bs != null) {
            AbstractC167517se.A02(c137236bs, new OnAttachFragmentEvent(fragment));
        }
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1197242367);
        this.A02 = new LithoView(requireContext(), (AttributeSet) null);
        this.A03 = new LithoView(requireContext(), (AttributeSet) null);
        this.A01 = new LithoView(requireContext(), (AttributeSet) null);
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        C0DX.A08(1560937021, iA05);
        return viewOnCreateView;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-976014998);
        this.A01 = null;
        this.A03 = null;
        C137236bs c137236bs = this.A04;
        if (c137236bs == null) {
            C24750yX.A0O("composerContext");
            throw C0RU.createAndThrow();
        }
        AbstractC167517se.A02(c137236bs, GalleryCloseLoggingEvent.A00);
        super.onDestroy();
        C0DX.A08(684360837, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(290111645);
        View view = this.mView;
        if (view != null) {
            C6HL.A00(view);
        }
        super.onDestroyView();
        C0DX.A08(-1742687154, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(856408268);
        super.onPause();
        C6HL.A03((C28171DOv) this.A07.getValue());
        C0DX.A08(-2098884774, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1882685412);
        super.onResume();
        C6HL.A02((C28171DOv) this.A07.getValue());
        C0DX.A08(866523852, iA02);
    }

    @Override // com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Parcelable.Creator creator;
        String str;
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            AbstractC43401vU.A03(window, A1U().BHB());
            window.clearFlags(134217728);
        }
        Bundle bundleRequireArguments = requireArguments();
        Parcelable.Creator creatorA0F = AbstractC22360AkL.A0F(ThreadKey.class.getDeclaredField("CREATOR"));
        if (creatorA0F == null) {
            throw AbstractC10760Rg.A04("Could not access CREATOR field in class ", AbstractC069208n.A01(AbstractC93734aB.A1G(ThreadKey.class).A00));
        }
        ThreadKey threadKey = (ThreadKey) AbstractC22358AkJ.A0I(bundleRequireArguments, creatorA0F, ThreadKey.class, "thread_key");
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Bundle bundleRequireArguments2 = requireArguments();
        Object objA0r = AbstractC22355AkG.A0r(Capabilities.class);
        if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
            throw AbstractC10760Rg.A04("Could not access CREATOR field in class ", AbstractC069208n.A01(AbstractC93734aB.A1G(Capabilities.class).A00));
        }
        Capabilities capabilities = (Capabilities) AbstractC22358AkJ.A0I(bundleRequireArguments2, creator, Capabilities.class, "capabilities");
        if (capabilities == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) requireArguments().getStringArrayList("standalone_media_picker_layout_missing_permissions"));
        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) requireArguments().getStringArrayList("standalone_media_picker_layout_granted_permissions"));
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        ImmutableList.m410of();
        C2N6.A07(immutableListCopyOf, "missingPermissions");
        C2N6.A07(immutableListCopyOf2, "grantedPermissions");
        DYf dYf = new DYf(null, immutableListCopyOf2, immutableListCopyOf, null, null, hashSetA0x);
        C6HL.A02((C28171DOv) this.A07.getValue());
        C6HL.A01(view, false);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A04 = new C137236bs(requireContext());
        C143526nJ c143526nJ = new C143526nJ();
        C29680DwZ c29680DwZ = new C29680DwZ(this, 4);
        C22554AnZ c22554AnZ = new C22554AnZ(this, 29);
        C29680DwZ c29680DwZ2 = new C29680DwZ(this, 5);
        C0B9.A00(view, new DG1(this, 1));
        C26919Cli c26919Cli = (C26919Cli) C273418w.A0D(this.A05);
        Context contextRequireContext = requireContext();
        C137236bs c137236bs = this.A04;
        if (c137236bs == null) {
            str = "composerContext";
        } else {
            LithoView lithoView = this.A02;
            if (lithoView != null) {
                LithoView lithoView2 = this.A03;
                LithoView lithoView3 = this.A01;
                C149666y5 c149666y5 = (C149666y5) this.A06.getValue();
                C26920Clj c26920Clj = this.A09;
                C28147DNx c28147DNx = (C28147DNx) this.A08.getValue();
                C24750yX.A0G(fbUserSessionA0L, 4);
                AbstractC93764aE.A0l(15, c149666y5, c26920Clj, c28147DNx);
                AbstractC272018e.A05(164024);
                C146836tE c146836tEA0p = AbstractC22354AkF.A0p(c137236bs);
                c146836tEA0p.A02 = new DXI(contextRequireContext, bundle, this, fbUserSessionA0L, lithoView, lithoView2, lithoView3, c28147DNx, c26920Clj, threadKey, capabilities, c143526nJ, c149666y5, dYf, c29680DwZ, c29680DwZ2, c22554AnZ);
                c26919Cli.A00 = c146836tEA0p.A00(contextRequireContext);
                LithoView lithoView4 = this.A01;
                if (lithoView4 == null) {
                    return;
                }
                LithoView lithoView5 = this.A02;
                if (lithoView5 != null) {
                    ViewGroup viewGroup = (ViewGroup) lithoView5.getRootView().findViewById(R.id._name_removed__res_0x7f0b07e5);
                    if (viewGroup != null) {
                        viewGroup.addView(lithoView4);
                    }
                    lithoView4.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                    LithoView lithoView6 = this.A01;
                    if (lithoView6 != null) {
                        lithoView6.setVisibility(4);
                        return;
                    }
                    return;
                }
            }
            str = "gridView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
