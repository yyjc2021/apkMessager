package com.facebook.mig.nux;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.nux.MetaAIVoiceNuxFragment;
import com.facebook.messaging.nativepagereply.plugins.autoreply.nux.AutoReplyNuxFragment;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionDefaultOnNuxFragment;
import com.facebook.messaging.wellbeing.ondevicenudity.userconsent.view.NudityProtectionUpsellNuxFragment;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.playground.apps.migplayground.scenarios.mignux.p094ui.ExampleNuxSlidingSheet;
import com.facebook.playground.apps.migplayground.scenarios.mignux.p094ui.ExampleRestrictedNuxSlidingSheet;
import com.facebook.rtc.activities.upgradepolicy.msgr.MsgrRUPBlockFullscreen;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.List;
import java.util.NoSuchElementException;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC26571Cfu;
import p000X.AbstractC272018e;
import p000X.AbstractC27852DAf;
import p000X.AbstractC29061Hl;
import p000X.AbstractC30254EFd;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BSR;
import p000X.BT7;
import p000X.BW5;
import p000X.BW6;
import p000X.C0B9;
import p000X.C0DK;
import p000X.C0DX;
import p000X.C0Kh;
import p000X.C0X0;
import p000X.C11670Vf;
import p000X.C143036mS;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BN;
import p000X.C24556Bhh;
import p000X.C24750yX;
import p000X.C27951DFz;
import p000X.C28256DSc;
import p000X.C29T;
import p000X.C29V;
import p000X.C33151bO;
import p000X.C41681s6;
import p000X.C93774aF;
import p000X.CAW;
import p000X.CAZ;
import p000X.CLV;
import p000X.COA;
import p000X.DFG;
import p000X.DFH;
import p000X.DFI;
import p000X.EFW;
import p000X.EnumC25959CLf;
import p000X.EnumC34131dQ;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class MigNuxFullScreenSlidingSheet extends SlidingSheetFullScreenDialogFragment {
    public MigColorScheme A00;
    public LithoView A01;

    public BW5 A1S(C41681s6 c41681s6) {
        if (this instanceof MsgrRUPBlockFullscreen) {
            return AbstractC26571Cfu.A00(this);
        }
        if (this instanceof ExampleNuxSlidingSheet) {
            Context contextRequireContext = requireContext();
            MigColorScheme migColorSchemeA0V = this.A00;
            if (migColorSchemeA0V == null) {
                migColorSchemeA0V = AbstractC22361AkM.A0V(this);
            }
            for (EnumC25959CLf enumC25959CLf : EnumC25959CLf.values()) {
                if (enumC25959CLf.f1145id == requireArguments().getInt("EXAMPLE_ID_KEY")) {
                    return AbstractC27852DAf.A01(contextRequireContext, migColorSchemeA0V, null, enumC25959CLf);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        if (this instanceof NudityProtectionUpsellNuxFragment) {
            NudityProtectionUpsellNuxFragment nudityProtectionUpsellNuxFragment = (NudityProtectionUpsellNuxFragment) this;
            C24750yX.A0G(c41681s6, 0);
            String strA0P = c41681s6.A0P(2132035052);
            CAZ cazA00 = CAZ.A00(COA.A0g, null);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A31;
            String strA0P2 = c41681s6.A0P(2132021580);
            String strA0P3 = c41681s6.A0P(2132021579);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            BSR bsr = new BSR(enumC34131dQ, c29v, c29t, strA0P2, strA0P3, null);
            BSR bsr2 = new BSR(EnumC34131dQ.A5e, c29v, c29t, c41681s6.A0P(2132021584), c41681s6.A0P(2132021583), null);
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A6h;
            String strA0P4 = c41681s6.A0P(2132021582);
            View.OnClickListener onClickListener = nudityProtectionUpsellNuxFragment.A03;
            EFW efwA0p = AbstractC165627oS.A0p();
            Resources resourcesA0E = AbstractC93754aD.A0E();
            Context contextA00 = C41681s6.A00(c41681s6);
            MigColorScheme migColorSchemeA0V2 = ((MigNuxFullScreenSlidingSheet) nudityProtectionUpsellNuxFragment).A00;
            if (migColorSchemeA0V2 == null) {
                migColorSchemeA0V2 = AbstractC22361AkM.A0V(nudityProtectionUpsellNuxFragment);
            }
            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, onClickListener, migColorSchemeA0V2, efwA0p);
            C0DK c0dk = new C0DK(resourcesA0E);
            c0dk.A02(2132021581);
            return BW5.A00(BT7.A01(DFH.A01(nudityProtectionUpsellNuxFragment, 155), c41681s6.A0P(2132017750), c41681s6.A0P(2132021480), nudityProtectionUpsellNuxFragment, 153), cazA00, strA0P, AbstractC22356AkH.A10(bsr, bsr2, new BSR(enumC34131dQ2, c29v, c29t, strA0P4, AbstractC22359AkK.A0D(c0dk, abstractC30254EFdA0h, "%1$s", c41681s6.A0P(2132030978)), null)));
        }
        if (!(this instanceof NudityProtectionDefaultOnNuxFragment)) {
            return null;
        }
        NudityProtectionDefaultOnNuxFragment nudityProtectionDefaultOnNuxFragment = (NudityProtectionDefaultOnNuxFragment) this;
        C24750yX.A0G(c41681s6, 0);
        String strA0P5 = c41681s6.A0P(2132021506);
        CAZ cazA002 = CAZ.A00(COA.A0g, null);
        EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A31;
        String strA0P6 = c41681s6.A0P(2132021580);
        String strA0P7 = c41681s6.A0P(2132021579);
        C29V c29v2 = C29V.A09;
        C29T c29t2 = C29T.A0D;
        BSR bsr3 = new BSR(enumC34131dQ3, c29v2, c29t2, strA0P6, strA0P7, null);
        BSR bsr4 = new BSR(EnumC34131dQ.A5e, c29v2, c29t2, c41681s6.A0P(2132021584), c41681s6.A0P(2132021583), null);
        EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A6h;
        String strA0P8 = c41681s6.A0P(2132021582);
        View.OnClickListener onClickListener2 = nudityProtectionDefaultOnNuxFragment.A03;
        EFW efwA0p2 = AbstractC165627oS.A0p();
        Resources resourcesA0E2 = AbstractC93754aD.A0E();
        Context contextA002 = C41681s6.A00(c41681s6);
        MigColorScheme migColorSchemeA0V3 = ((MigNuxFullScreenSlidingSheet) nudityProtectionDefaultOnNuxFragment).A00;
        if (migColorSchemeA0V3 == null) {
            migColorSchemeA0V3 = AbstractC22361AkM.A0V(nudityProtectionDefaultOnNuxFragment);
        }
        AbstractC30254EFd abstractC30254EFdA0h2 = AbstractC22352AkD.A0h(contextA002, onClickListener2, migColorSchemeA0V3, efwA0p2);
        C0DK c0dk2 = new C0DK(resourcesA0E2);
        c0dk2.A02(2132021581);
        return BW5.A00(new BT7(DFH.A01(nudityProtectionDefaultOnNuxFragment, MapboxConstants.ANIMATION_DURATION_SHORT), DFI.A01(c41681s6, nudityProtectionDefaultOnNuxFragment, 68), c41681s6.A0P(2132017749), c41681s6.A0P(2132021479)), cazA002, strA0P5, AbstractC22356AkH.A10(bsr3, bsr4, new BSR(enumC34131dQ4, c29v2, c29t2, strA0P8, AbstractC22359AkK.A0D(c0dk2, abstractC30254EFdA0h2, "%1$s", c41681s6.A0P(2132030978)), null)));
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1405676489);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03cf, false);
        C0DX.A08(-1531839297, iA02);
        return viewA0F;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(813675786);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(1069006940, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        BW6 bw6;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        MigColorScheme migColorSchemeA0V = this.A00;
        if (migColorSchemeA0V == null) {
            migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        }
        C18P.A11(view, migColorSchemeA0V);
        Dialog dialog = this.mDialog;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC272018e.A05(49152);
        AbstractC93754aD.A13(requireContext());
        C93774aF.A01(window, 0, 0);
        C0Kh.A00(window, false);
        C11670Vf c11670Vf = new C11670Vf(view, window);
        MigColorScheme migColorSchemeA0V2 = this.A00;
        if (migColorSchemeA0V2 == null) {
            migColorSchemeA0V2 = AbstractC22361AkM.A0V(this);
        }
        AbstractC22352AkD.A0Z().A01 = C18N.A0g();
        c11670Vf.A02(!AbstractC22362AkN.A1Z(r3, migColorSchemeA0V2));
        MigColorScheme migColorSchemeA0V3 = this.A00;
        if (migColorSchemeA0V3 == null) {
            migColorSchemeA0V3 = AbstractC22361AkM.A0V(this);
        }
        AbstractC22352AkD.A0Z().A01 = C18N.A0g();
        c11670Vf.A01(!AbstractC22362AkN.A1Z(r3, migColorSchemeA0V3));
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        LithoView lithoView = (LithoView) view.findViewById(R.id._name_removed__res_0x7f0b0ca1);
        C0B9.A00(lithoView, C27951DFz.A00);
        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
        if (this instanceof ExampleRestrictedNuxSlidingSheet) {
            MigColorScheme migColorSchemeA0V4 = this.A00;
            if (migColorSchemeA0V4 == null) {
                migColorSchemeA0V4 = AbstractC22361AkM.A0V(this);
            }
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
            for (CLV clv : CLV.values()) {
                if (clv.f1143id == requireArguments().getInt("EXAMPLE_ID_KEY")) {
                    bw6 = AbstractC27852DAf.A03(c0x0A0C, c41681s6A0O, migColorSchemeA0V4, clv);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        if (this instanceof AutoReplyNuxFragment) {
            String strA0P = c41681s6A0O.A0P(2132018911);
            CAZ cazA00 = CAZ.A00(COA.A0h, null);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A70;
            String strA0P2 = c41681s6A0O.A0P(2132018905);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            bw6 = new BW6(null, BT7.A01(DFH.A01(this, 47), c41681s6A0O.A0P(2132018908), c41681s6A0O.A0P(2132018909), this, 48), new BT7(DFH.A01(this, 49), null, c41681s6A0O.A0P(2132018909), null), cazA00, strA0P, null, null, null, null, AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA0P2), BSR.A00(EnumC34131dQ.A37, c29v, c29t, c41681s6A0O.A0P(2132018906)), BSR.A00(EnumC34131dQ.A28, c29v, c29t, c41681s6A0O.A0P(2132018907))), false, false);
        } else if (this instanceof MetaAIVoiceNuxFragment) {
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A73;
            String string = getString(2132026819);
            String string2 = getString(2132026818);
            C29V c29v2 = C29V.A09;
            C29T c29t2 = C29T.A0D;
            List listA10 = AbstractC22356AkH.A10(new BSR(enumC34131dQ2, c29v2, c29t2, string, string2, null), new BSR(EnumC34131dQ.A42, c29v2, c29t2, getString(2132026824), getString(2132026823), null), new BSR(EnumC34131dQ.A57, c29v2, c29t2, getString(2132026822), getString(2132026821), null));
            BT7 bt7 = new BT7(DFG.A00(this, 22), null, AbstractC22354AkF.A0x(this, 2132026820), null);
            BT7 bt72 = new BT7(DFG.A00(this, 23), null, AbstractC22354AkF.A0x(this, 2132026815), null);
            FbUserSession fbUserSessionA0L = C18P.A0L(this);
            Context context = c41681s6A0O.A0C;
            C143036mS c143036mS = (C143036mS) AbstractC165607oQ.A13(context, 82658);
            C0DK c0dkA0H = AbstractC165637oT.A0H(context);
            c0dkA0H.A03(getString(2132026816));
            MigColorScheme migColorSchemeA0V5 = this.A00;
            if (migColorSchemeA0V5 == null) {
                migColorSchemeA0V5 = AbstractC22361AkM.A0V(this);
            }
            c143036mS.A0O(context, fbUserSessionA0L, c0dkA0H, migColorSchemeA0V5);
            SpannableString spannableStringA00 = c0dkA0H.A00();
            C33151bO c33151bO = (C33151bO) AbstractC29061Hl.A06(fbUserSessionA0L, 68393);
            String string3 = getString(2132026817);
            boolean zA00 = c33151bO.A00();
            int i = C01892.meta_ai_voice_meta_ai_voice_nux_pf_image_msgr_android__light;
            if (zA00) {
                i = C01892.meta_ai_voice_meta_ai_voice_nux_pf_image_msgr_android__dark;
            }
            bw6 = new BW6(null, bt7, bt72, new CAW(ImageView.ScaleType.CENTER_CROP, Integer.valueOf((int) (((C18O.A08(context).widthPixels / C18O.A08(context).density) * 240.0f) / 394.0f)), i), string3, null, spannableStringA00, 0, 0, listA10, true, true);
        } else {
            bw6 = null;
        }
        MigColorScheme migColorSchemeA0V6 = this.A00;
        if (migColorSchemeA0V6 == null) {
            migColorSchemeA0V6 = AbstractC22361AkM.A0V(this);
        }
        BW5 bw5A1S = A1S(c41681s6A0O);
        C28256DSc c28256DSc = new C28256DSc(1, view, this, bw6);
        C24750yX.A0H(fbUserSessionA06, 1, migColorSchemeA0V6);
        C24556Bhh c24556Bhh = new C24556Bhh();
        c24556Bhh.A00 = fbUserSessionA06;
        c24556Bhh.A03 = migColorSchemeA0V6;
        c24556Bhh.A01 = bw5A1S;
        c24556Bhh.A02 = bw6;
        c24556Bhh.A04 = c28256DSc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24556Bhh);
        this.A01 = lithoView;
    }
}
