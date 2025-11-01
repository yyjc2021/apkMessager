package com.facebook.messaging.msys.thread.customization.emoji.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.composer.hotlike.model.LikeIconCustomizationPickerParams;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import p000X.AJ9;
import p000X.AJY;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC40721qH;
import p000X.AbstractC50172Iv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C146636st;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C195349Jh;
import p000X.C196989Pr;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C207399sq;
import p000X.C21371AJb;
import p000X.C23881BPi;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29931Lm;
import p000X.C29973E3o;
import p000X.C2HE;
import p000X.C41681s6;
import p000X.C45801zo;
import p000X.C479929i;
import p000X.C64X;
import p000X.C9MY;
import p000X.D4G;
import p000X.EnumC45451zD;
import p000X.RunnableC21501APd;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class EmojiCustomizationPickerFragment extends SlidingSheetDialogFragment {
    public final C273418w A00 = C273518x.A00(69525);

    @NeverInline
    public EmojiCustomizationPickerFragment() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        int i;
        LikeIconCustomizationPickerParams likeIconCustomizationPickerParams;
        C1GB c1gbA2N;
        ShapeDrawable shapeDrawableA05;
        C1GB c479929i;
        Window window;
        int iA02 = C0DX.A02(951915557);
        C24750yX.A0G(layoutInflater, 0);
        C271918d c271918dA00 = C271918d.A00(69524);
        C271918d c271918dA002 = C271918d.A00(164134);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSessionA0L, 67754);
        C271918d c271918dA003 = C271918d.A00(82486);
        C273418w c273418wA00 = C273318u.A00(69526);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        C41681s6 c41681s6 = new C41681s6(requireContext());
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Bundle bundle2 = this.mArguments;
        FrameLayout frameLayout = null;
        C23881BPi c23881BPi = null;
        if (bundle2 == null || (likeIconCustomizationPickerParams = (LikeIconCustomizationPickerParams) bundle2.getParcelable(AbstractC22351AkC.A00(20))) == null) {
            A10();
            C18960nH.A0G("EmojiCustomizationPickerFragment", "Invalid args for creating EmojiCustomizationPickerFragment");
            i = 1800240704;
        } else {
            C207399sq c207399sq = (C207399sq) c271918dA00.get();
            ThreadKey threadKey = likeIconCustomizationPickerParams.A01;
            if (!threadKey.A1S()) {
                c29931LmA0L.get();
                if (C18N.A1X(C1CO.A08(), 36317113879310373L)) {
                    migColorScheme.B7S();
                    migColorScheme.BCT();
                    migColorScheme.BCk();
                    boolean z = likeIconCustomizationPickerParams.A05;
                    D4G d4g = (D4G) c271918dA003.get();
                    RunnableC21501APd runnableC21501APd = new RunnableC21501APd(c273418wA00);
                    C24750yX.A0G(d4g, 5);
                    c23881BPi = new C23881BPi();
                    c23881BPi.A02 = z;
                    c23881BPi.A00 = d4g;
                    c23881BPi.A01 = runnableC21501APd;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                c271918dA002.get();
                C21371AJb c21371AJb = new C21371AJb();
                c21371AJb.A00 = fbUserSessionA0L;
                c21371AJb.A02 = threadKey;
                c21371AJb.A01 = C273518x.A00(68564);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                boolean z2 = likeIconCustomizationPickerParams.A04;
                AJ9 aj9 = new AJ9(this, likeIconCustomizationPickerParams);
                C24750yX.A0G(migColorScheme, 2);
                Context context = c41681s6.A0C;
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
                Emoji emoji = likeIconCustomizationPickerParams.A02;
                LithoView lithoView = new LithoView(c41681s6);
                C0K4 c0k4 = c207399sq.A02;
                if (C18P.A1Z(c0k4)) {
                    c1gbA2N = new C479929i();
                } else {
                    C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
                    c195349JhA05.A0Z(0.0f);
                    c195349JhA05.A2P(migColorScheme);
                    AbstractC165617oR.A1L(c195349JhA05, new C29973E3o(aj9, 46));
                    c195349JhA05.A17(2132021276);
                    c1gbA2N = c195349JhA05.A2N();
                    C24750yX.A0C(c1gbA2N);
                }
                Drawable drawableA01 = ((C45801zo) C273418w.A0D(c207399sq.A00)).A01(C01892.sticker_m4_hot_like_large, likeIconCustomizationPickerParams.A00);
                if (drawableA01 == null) {
                    throw AnonymousClass001.A0O();
                }
                ImmutableList immutableList = likeIconCustomizationPickerParams.A03;
                C24750yX.A0C(immutableList);
                boolean zA1Z = C18P.A1Z(c207399sq.A01);
                int iBCT = migColorScheme.BCT();
                boolean zA1Z2 = C18P.A1Z(c0k4);
                AJY ajy = new AJY(migColorScheme, dimensionPixelSize);
                ShapeDrawable shapeDrawableA052 = AbstractC50172Iv.A05(r16.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a), migColorScheme.AlR());
                int iBCk = migColorScheme.BCk();
                C146636st c146636st = (C146636st) AbstractC272018e.A05(68579);
                boolean z3 = likeIconCustomizationPickerParams.A07;
                if (!C18P.A1Z(c0k4) || (c23881BPi != null && c23881BPi.A02)) {
                    shapeDrawableA05 = AbstractC50172Iv.A05(dimensionPixelSize, migColorScheme.BCk());
                } else {
                    C64X c64x = new C64X(0.0f, migColorScheme.AlR());
                    C64X c64x2 = new C64X(30.0f, migColorScheme.BCk());
                    int iA00 = C0CS.A00(context, AbstractC165607oQ.A00());
                    LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c64x, c64x2});
                    layerDrawable.setLayerInset(1, iA00, iA00, iA00, iA00);
                    shapeDrawableA05 = layerDrawable;
                }
                int iB7S = migColorScheme.B7S();
                if (z2) {
                    c479929i = new C479929i();
                } else {
                    C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                    c2heA0o.A2D(true);
                    AbstractC165607oQ.A1P(c41681s6, c2heA0o, C18P.A1Z(c0k4) ? 2132021279 : 2132021278);
                    c2heA0o.A2O(C18P.A1Z(c0k4) ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL);
                    c2heA0o.A2d();
                    c2heA0o.A2U();
                    c2heA0o.A2p(migColorScheme);
                    c2heA0o.A0t(C18P.A1Z(c0k4) ? 0.0f : AbstractC165607oQ.A02(EnumC45451zD.A03));
                    c2heA0o.A0K();
                    c479929i = c2heA0o.A2N();
                    C24750yX.A0F(c479929i);
                }
                boolean z4 = likeIconCustomizationPickerParams.A08;
                C24750yX.A0G(c146636st, 17);
                C9MY c9my = new C9MY();
                c9my.A06 = fbUserSessionA0L;
                c9my.A08 = c1gbA2N;
                c9my.A0I = zA1Z;
                c9my.A01 = iBCk;
                c9my.A0L = zA1Z2;
                c9my.A04 = shapeDrawableA052;
                c9my.A09 = c479929i;
                c9my.A0H = immutableList;
                c9my.A0F = c21371AJb;
                c9my.A03 = drawableA01;
                c9my.A0D = aj9;
                c9my.A0E = ajy;
                c9my.A0B = emoji;
                c9my.A05 = shapeDrawableA05;
                c9my.A00 = iBCT;
                c9my.A02 = iB7S;
                c9my.A0G = c146636st;
                c9my.A0A = migColorScheme;
                c9my.A07 = null;
                c9my.A0J = z2;
                c9my.A0C = c23881BPi;
                c9my.A0M = z4;
                c9my.A0K = z3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A10(c9my);
                FrameLayout frameLayout2 = new FrameLayout(requireContext());
                frameLayout2.addView(lithoView);
                i = -1378258044;
                frameLayout = frameLayout2;
            }
        }
        C0DX.A08(i, iA02);
        return frameLayout;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1500563118);
        super.onStop();
        if (AbstractC40721qH.A00(requireContext())) {
            A10();
        }
        C0DX.A08(1033401558, iA02);
    }
}
