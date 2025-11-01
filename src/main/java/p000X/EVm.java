package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.search.edithistory.SearchClearAllHistoryDialogFragment;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVm extends C62082rd {
    public static final EL0 A0J = EL0.A0F;
    public static final String __redex_internal_original_name = "MessagingSearchEditHistoryFragment";
    public C3JA A00;
    public C32751Fas A01;
    public C35347GqU A02;
    public LithoView A05;
    public LithoView A06;
    public CustomLinearLayout A07;
    public final InterfaceC36401HRb A0F = GwU.A00(this, 25);
    public final HRI A0I = new Gr5();
    public final View.OnClickListener A08 = ViewOnClickListenerC34509Gah.A00(this, 0);
    public final C33889Fxe A0G = new C33889Fxe(this);
    public final C33888Fxd A0E = new C33888Fxd(this);
    public final C273418w A0B = C273318u.A00(49374);
    public final C273418w A0D = AbstractC165607oQ.A0J();
    public final FbUserSession A09 = ((C19p) ECI.A0u(66011)).A05(this);
    public final C273418w A0C = C27791Ba.A01(this, 49494);
    public final C273418w A0A = C273318u.A00(98586);
    public final C33890Fxf A0H = new C33890Fxf(this);
    public ImmutableList A03 = C18N.A0c();
    public ImmutableList A04 = C18N.A0c();

    public static final void A01(EVm eVm) {
        LithoView lithoView = eVm.A06;
        if (lithoView != null) {
            C93934aX c93934aXA0X = AbstractC22355AkG.A0X(lithoView.A0A, false);
            c93934aXA0X.A2T(AbstractC22362AkN.A0k(eVm));
            c93934aXA0X.A2S(2132026043);
            c93934aXA0X.A2P();
            c93934aXA0X.A2V(eVm.A0F);
            AbstractC22355AkG.A1M(lithoView, c93934aXA0X);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(EVm eVm) {
        ImmutableList immutableListM410of;
        if (eVm.A05 != null) {
            C0M4 c0m4 = eVm.A0B.A00;
            ((C145286qN) c0m4.get()).A0A(eVm.getContext());
            ImmutableList immutableList = eVm.A03;
            if (immutableList == null || immutableList.isEmpty()) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                ImmutableList immutableListA0d = C18N.A0d(eVm.A03);
                if (!immutableListA0d.isEmpty()) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator<E> it = immutableListA0d.iterator();
                    while (it.hasNext()) {
                        C30246EEu c30246EEu = (C30246EEu) it.next();
                        EL0 el0 = A0J;
                        if (c30246EEu == null) {
                            throw AnonymousClass001.A0O();
                        }
                        builder.add((Object) EEv.A01(el0, c30246EEu));
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builder);
                    C35347GqU c35347GqU = eVm.A02;
                    immutableListM410of = null;
                    if (c35347GqU != null) {
                        immutableListM410of = c35347GqU.DFf(null, immutableListA01);
                    }
                }
            }
            C145286qN c145286qN = (C145286qN) c0m4.get();
            C2Sd c2SdA01 = C145286qN.A01(null, c145286qN.A01, new C34958GiB(eVm, immutableListM410of), c145286qN);
            c2SdA01.A2a(true);
            c2SdA01.A2U(new C479929i());
            C2SV c2svA2N = c2SdA01.A2N();
            LithoView lithoView = eVm.A05;
            if (lithoView != null) {
                lithoView.A10(c2svA2N);
            }
        }
    }

    public static final void A03(EVm eVm, ImmutableList immutableList) {
        ImmutableSet immutableSetBuild;
        C32751Fas c32751Fas = eVm.A01;
        if (c32751Fas == null) {
            C24750yX.A0O("editHistoryDBHelper");
            throw C0RU.createAndThrow();
        }
        if (c32751Fas.A03 == null) {
            c32751Fas.A03 = eVm.A0E;
        }
        C24750yX.A0G(immutableList, 0);
        if (immutableList.isEmpty()) {
            immutableSetBuild = RegularImmutableSet.A05;
        } else {
            C1F6 c1f6A17 = ECF.A17();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                c1f6A17.A08(((C30246EEu) c4ggA0e.next()).A08(C35410Gra.A00));
            }
            immutableSetBuild = c1f6A17.build();
        }
        C24750yX.A0C(immutableSetBuild);
        c32751Fas.A04.execute(new HEB(c32751Fas, immutableList, immutableSetBuild));
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Context contextA02 = AbstractC22354AkF.A02(this, 98582);
        FbUserSession fbUserSession = this.A09;
        this.A02 = new C35347GqU(contextA02, null, fbUserSession, null, FN5.A0E, null, this.A0H, this.A0I, null, null, null);
        C0M4 c0m4 = this.A0B.A00;
        ((C145286qN) c0m4.get()).A0A(getContext());
        ((C145286qN) c0m4.get()).A0D(LoggingConfiguration.A00(__redex_internal_original_name).A00());
        A1T(((C145286qN) c0m4.get()).A0A);
        Context contextA022 = AbstractC22354AkF.A02(this, 148009);
        C24750yX.A0G(fbUserSession, 2);
        C32751Fas c32751Fas = new C32751Fas();
        c32751Fas.A00 = fbUserSession;
        c32751Fas.A01 = C273318u.A01(contextA022, 99425);
        AbstractC272018e.A0F((C4MP) C273418w.A0D(C273318u.A01(contextA022, 717)));
        try {
            FVW fvw = new FVW();
            Integer num = C1C7.A00;
            fvw.A00 = contextA022;
            fvw.A01 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c32751Fas.A02 = fvw;
            AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16397);
            c32751Fas.A04 = anonymousClass469;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = c32751Fas;
            if (c32751Fas.A03 == null) {
                c32751Fas.A03 = this.A0E;
            }
            anonymousClass469.execute(new RunnableC35998HAs(c32751Fas));
            setRetainInstance(true);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (fragment instanceof SearchClearAllHistoryDialogFragment) {
            ((SearchClearAllHistoryDialogFragment) fragment).A00 = this.A0G;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-220400019);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(requireContext());
        customLinearLayout.setOrientation(1);
        AbstractC22355AkG.A15(customLinearLayout, -1);
        this.A07 = customLinearLayout;
        LithoView lithoView = new LithoView(customLinearLayout.getContext(), (AttributeSet) null);
        this.A06 = lithoView;
        CustomLinearLayout customLinearLayout2 = this.A07;
        if (customLinearLayout2 != null) {
            ECI.A1C(lithoView, customLinearLayout2);
            CustomLinearLayout customLinearLayout3 = this.A07;
            if (customLinearLayout3 != null) {
                LithoView lithoView2 = new LithoView(customLinearLayout3.getContext(), (AttributeSet) null);
                this.A05 = lithoView2;
                CustomLinearLayout customLinearLayout4 = this.A07;
                if (customLinearLayout4 != null) {
                    customLinearLayout4.addView(lithoView2, new LinearLayout.LayoutParams(-1, -1));
                    CustomLinearLayout customLinearLayout5 = this.A07;
                    if (customLinearLayout5 != null) {
                        customLinearLayout5.setOnTouchListener(ViewOnTouchListenerC34517Gap.A00);
                        CustomLinearLayout customLinearLayout6 = this.A07;
                        if (customLinearLayout6 != null) {
                            customLinearLayout6.setFocusableInTouchMode(true);
                            customLinearLayout6.requestFocus();
                            customLinearLayout6.setOnKeyListener(new ViewOnKeyListenerC34512Gak(this, 2));
                            CustomLinearLayout customLinearLayout7 = this.A07;
                            if (customLinearLayout7 != null) {
                                C0DX.A08(1131455461, iA02);
                                return customLinearLayout7;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O("rootView");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(712142342);
        super.onDestroy();
        ((C145286qN) C273418w.A0D(this.A0B)).A06();
        C0DX.A08(816707459, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1682108152);
        super.onDestroyView();
        ((C145286qN) C273418w.A0D(this.A0B)).A07();
        this.A06 = null;
        this.A05 = null;
        CustomLinearLayout customLinearLayout = this.A07;
        if (customLinearLayout != null) {
            customLinearLayout.setOnKeyListener(null);
        }
        C0DX.A08(-1030752346, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A01(this);
        A02(this);
        C18P.A11(requireView(), AbstractC22362AkN.A0k(this));
        GwR.A00(this, ECI.A0a(), 10);
    }
}
