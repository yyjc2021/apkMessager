package com.facebook.messenger.neue.settings.namojieditflow;

import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableList;
import p000X.AJ8;
import p000X.AJZ;
import p000X.AbstractC08260Ek;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC40721qH;
import p000X.AbstractC50172Iv;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C146636st;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C21370AJa;
import p000X.C22667ApT;
import p000X.C24750yX;
import p000X.C29V;
import p000X.C2H9;
import p000X.C2HE;
import p000X.C41681s6;
import p000X.C9MY;
import p000X.ECa;
import p000X.EnumC45451zD;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class NamojiCustomizationPickerFragment extends SlidingSheetDialogFragment {
    public NamojiCustomizationPickerParams A00;

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        NamojiCustomizationPickerParams namojiCustomizationPickerParams;
        Parcelable parcelable;
        int iA02 = C0DX.A02(1902276174);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (parcelable = bundle2.getParcelable(AbstractC22351AkC.A00(20))) == null) {
            namojiCustomizationPickerParams = null;
        } else {
            Parcelable.Creator creator = NamojiCustomizationPickerParams.CREATOR;
            C24750yX.A0D(creator);
            namojiCustomizationPickerParams = (NamojiCustomizationPickerParams) AbstractC08260Ek.A01(creator, parcelable, NamojiCustomizationPickerParams.class);
        }
        this.A00 = namojiCustomizationPickerParams;
        if (namojiCustomizationPickerParams == null) {
            A10();
            C18960nH.A0G("NamojiCustomizationPickerFragment", "Invalid args for creating NamojiCustomizationPickerFragment");
        }
        C0DX.A08(-508487173, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        C2H9 c2h9A2N;
        Window window;
        int iA02 = C0DX.A02(-1797290677);
        AbstractC272018e.A05(148081);
        AbstractC272018e.A05(148080);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        C41681s6 c41681s6 = new C41681s6(requireContext());
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        NamojiCustomizationPickerParams namojiCustomizationPickerParams = this.A00;
        if (namojiCustomizationPickerParams == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(19507619, iA02);
            throw illegalStateExceptionA0O;
        }
        C24750yX.A0G(fbUserSessionA0L, 1);
        C21370AJa c21370AJa = new C21370AJa();
        c21370AJa.A00 = fbUserSessionA0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AJ8 aj8 = new AJ8(this);
        C24750yX.A0G(migColorScheme, 2);
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        Emoji emoji = namojiCustomizationPickerParams.A00;
        LithoView lithoView = new LithoView(c41681s6);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2D(true);
        AbstractC165607oQ.A1P(c41681s6, c2heA0o, 2132028996);
        AbstractC165617oR.A1S(c2heA0o, new ECa(aj8, 44));
        c2heA0o.A2O(Layout.Alignment.ALIGN_OPPOSITE);
        c2heA0o.A2d();
        C29V c29v = C29V.A07;
        c2heA0o.A2n(c29v);
        c2heA0o.A2p(migColorScheme);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1E(c2heA0o, enumC45451zD);
        C2H9 c2h9A2N2 = c2heA0o.A2N();
        if (emoji != null) {
            C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o2.A2D(true);
            AbstractC165607oQ.A1P(c41681s6, c2heA0o2, 2132028997);
            AbstractC165617oR.A1S(c2heA0o2, new C22667ApT(38, c21370AJa, aj8, c41681s6));
            c2heA0o2.A2O(Layout.Alignment.ALIGN_NORMAL);
            c2heA0o2.A2c();
            c2heA0o2.A2n(c29v);
            c2heA0o2.A2p(migColorScheme);
            AbstractC165617oR.A1I(c2heA0o2, enumC45451zD);
            c2h9A2N = c2heA0o2.A2N();
        } else {
            c2h9A2N = null;
        }
        ImmutableList immutableList = namojiCustomizationPickerParams.A01;
        C24750yX.A0C(immutableList);
        int iBCT = migColorScheme.BCT();
        AJZ ajz = new AJZ(migColorScheme, dimensionPixelSize);
        ShapeDrawable shapeDrawableA05 = AbstractC50172Iv.A05(r4.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a), migColorScheme.AlR());
        int iBCk = migColorScheme.BCk();
        C146636st c146636st = (C146636st) AbstractC272018e.A05(68579);
        ShapeDrawable shapeDrawableA052 = AbstractC50172Iv.A05(dimensionPixelSize, migColorScheme.BCk());
        int iB7S = migColorScheme.B7S();
        C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o3.A2D(true);
        AbstractC165607oQ.A1P(c41681s6, c2heA0o3, 2132028998);
        c2heA0o3.A2Q();
        c2heA0o3.A2d();
        c2heA0o3.A2U();
        c2heA0o3.A2p(migColorScheme);
        c2heA0o3.A0K();
        C2H9 c2h9A2N3 = c2heA0o3.A2N();
        C24750yX.A0G(c146636st, 17);
        C9MY c9my = new C9MY();
        c9my.A06 = fbUserSessionA0L;
        c9my.A08 = c2h9A2N2;
        c9my.A0I = false;
        c9my.A01 = iBCk;
        c9my.A0L = true;
        c9my.A04 = shapeDrawableA05;
        c9my.A09 = c2h9A2N3;
        c9my.A0H = immutableList;
        c9my.A0F = c21370AJa;
        c9my.A03 = null;
        c9my.A0D = aj8;
        c9my.A0E = ajz;
        c9my.A0B = emoji;
        c9my.A05 = shapeDrawableA052;
        c9my.A00 = iBCT;
        c9my.A02 = iB7S;
        c9my.A0G = c146636st;
        c9my.A0A = migColorScheme;
        c9my.A07 = c2h9A2N;
        c9my.A0J = false;
        c9my.A0C = null;
        c9my.A0M = false;
        c9my.A0K = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c9my);
        C0DX.A08(-1483742339, iA02);
        return lithoView;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(205687185);
        super.onStop();
        if (AbstractC40721qH.A00(requireContext())) {
            A10();
        }
        C0DX.A08(1835416036, iA02);
    }
}
