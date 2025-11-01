package com.facebook.xapp.messaging.generatedsticker.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36434HSp;
import p000X.AbstractC43401vU;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.BSS;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C120855mo;
import p000X.C146606sq;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C195009Hp;
import p000X.C22461Am1;
import p000X.C24750yX;
import p000X.C27070CoN;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27556CxS;
import p000X.C27615Cyf;
import p000X.C27791Ba;
import p000X.C2O6;
import p000X.C33291be;
import p000X.C33331bj;
import p000X.C43411vV;
import p000X.C5NW;
import p000X.C71L;
import p000X.CWQ;
import p000X.DJJ;
import p000X.InterfaceC22548AnS;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class GeneratedStickersSearchFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public LithoView A01;
    public C2O6 A02;
    public ThreadKey A03;
    public InterfaceC22548AnS A04;
    public C27615Cyf A05;
    public C71L A06;
    public String A07;
    public String A08;
    public ScheduledFuture A09;
    public boolean A0A;
    public String A0B;
    public boolean A0C;
    public final C273418w A0D = AbstractC22354AkF.A0V(this);
    public final C273418w A0H = C273518x.A00(68452);
    public final C273418w A0J = C273518x.A00(16426);
    public final C273418w A0I = C273318u.A00(83280);
    public final C273418w A0F = AbstractC22354AkF.A0C();
    public final C273418w A0E = C273318u.A00(151);
    public final C273418w A0G = C273318u.A00(69267);
    public final Function2 A0L = new C22461Am1(this, 41);
    public final C27070CoN A0K = new C27070CoN(this);

    public static final void A06(Context context, GeneratedStickersSearchFragment generatedStickersSearchFragment, ImmutableList immutableList) {
        Object value;
        BSS bss;
        C273418w c273418wA00 = C27791Ba.A00(context, 82987);
        generatedStickersSearchFragment.A0A = false;
        C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
        String str = "viewData";
        if (c27615Cyf != null) {
            if (c27615Cyf.A07.length() <= 0) {
                return;
            }
            if (((C146606sq) C273418w.A0D(generatedStickersSearchFragment.A0H)).A02()) {
                C27615Cyf c27615Cyf2 = generatedStickersSearchFragment.A05;
                if (c27615Cyf2 != null) {
                    C0WC c0wc = c27615Cyf2.A08;
                    do {
                        value = c0wc.getValue();
                        bss = (BSS) value;
                    } while (!c0wc.AH4(value, BSS.A00(immutableList, bss.A01, bss.A03, bss.A04, bss.A05, bss.A02)));
                    C27615Cyf.A00(c27615Cyf2, immutableList, c27615Cyf2.A07, 0L, false);
                    return;
                }
            } else {
                C27556CxS c27556CxSA00 = ((CWQ) C273418w.A0D(c273418wA00)).A00("generated_suggested_sticker_search_fragment_loader_key");
                if (c27556CxSA00 == null) {
                    return;
                }
                if (generatedStickersSearchFragment.A00 == null) {
                    str = "fbUserSession";
                } else {
                    C27615Cyf c27615Cyf3 = generatedStickersSearchFragment.A05;
                    if (c27615Cyf3 != null) {
                        c27556CxSA00.A01(new C195009Hp(generatedStickersSearchFragment.A03, immutableList, (Boolean) false, c27615Cyf3.A07));
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        boolean z;
        int iA02 = C0DX.A02(-1060776021);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            z = bundle2.getBoolean("show_animated_hints");
        }
        this.A0C = z;
        Bundle bundle3 = this.mArguments;
        this.A03 = (ThreadKey) AbstractC22359AkK.A0x(bundle3 != null ? bundle3.getParcelable("thread_key") : null);
        Bundle bundle4 = this.mArguments;
        this.A08 = bundle4 != null ? bundle4.getString("prompt_session_id") : null;
        Bundle bundle5 = this.mArguments;
        this.A0B = bundle5 != null ? bundle5.getString("thread_session_id") : null;
        Bundle bundle6 = this.mArguments;
        if (bundle6 != null && bundle6.containsKey("initial_prompt")) {
            this.A07 = bundle6.getString("initial_prompt");
        }
        this.A00 = AbstractC22361AkM.A0C(this, this.A0F);
        Context context = getContext();
        C24750yX.A0K(context, AbstractC36434HSp.A00(6));
        ThreadKey threadKey = this.A03;
        boolean zA15 = threadKey != null ? threadKey.A15() : false;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C71L c71l = new C71L(context, fbUserSession, null, "image/png", "msgr_expression_ai_stickers", this.A08, this.A0B, 4, 16L, true, zA15, true);
        boolean z2 = this.A0C;
        ThreadKey threadKey2 = this.A03;
        C27615Cyf c27615Cyf = new C27615Cyf();
        c27615Cyf.A0A = z2;
        c27615Cyf.A06 = c71l;
        c27615Cyf.A00 = this;
        c27615Cyf.A05 = threadKey2;
        c27615Cyf.A02 = C273318u.A00(69266);
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 3);
        BSS bss = new BSS();
        bss.A03 = true;
        bss.A04 = false;
        bss.A01 = c17700kr;
        bss.A00 = null;
        bss.A05 = false;
        bss.A02 = false;
        C0VW c0vwA11 = AbstractC22355AkG.A11(bss);
        c27615Cyf.A08 = c0vwA11;
        c27615Cyf.A01 = C273518x.A00(68452);
        c27615Cyf.A09 = AbstractC22352AkD.A0z(c0vwA11);
        c27615Cyf.A07 = "";
        c27615Cyf.A04 = new C120855mo();
        c27615Cyf.A03 = new DJJ(c27615Cyf);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c27615Cyf;
        this.A06 = c71l;
        A0q(2, C01942._name_removed__res_0x7f1f04e0);
        C0DX.A08(-1345721734, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2110879333);
        this.A01 = AbstractC22356AkH.A0N(getContext());
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.addView(this.A01);
        C0DX.A08(1548931028, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-936636912);
        super.onDestroy();
        ((CWQ) AbstractC22356AkH.A0l(this, 82987)).A00.remove("generated_suggested_sticker_search_fragment_loader_key");
        this.A01 = null;
        C0DX.A08(1726744869, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(621329767);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(707517780, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iBHB;
        Drawable drawableA06;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C33331bj c33331bj = C5NW.A01;
        C0M4 c0m4 = this.A0D.A00;
        this.A04 = AbstractC22355AkG.A0j(AbstractC22354AkF.A0i(c0m4));
        Dialog dialog = this.mDialog;
        Window window = dialog != null ? dialog.getWindow() : null;
        if (!C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(this.A0H)), 36325175532214462L)) {
            this.A02 = AbstractC22364AkP.A0R(this);
        }
        if (!((C146606sq) C273418w.A0D(this.A0H)).A03() || C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(this.A0H)), 36325175532214462L)) {
            iBHB = AbstractC22354AkF.A0i(c0m4).BHB();
        } else {
            MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
            C2O6 c2o6 = this.A02;
            if (c2o6 == null) {
                throw AnonymousClass001.A0O();
            }
            iBHB = migColorSchemeA0i.CsG(c2o6);
        }
        if (!((C146606sq) C273418w.A0D(this.A0H)).A03() || C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(this.A0H)), 36325175532214462L)) {
            drawableA06 = AbstractC22352AkD.A06(iBHB);
        } else {
            Context contextRequireContext = requireContext();
            MigColorScheme migColorSchemeA0i2 = AbstractC22354AkF.A0i(c0m4);
            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
            AbstractC22353AkE.A1O(c33291beA0Z, C01914.msgr__meta_ai_branding_msgr_meta_ai_bg_seamless__light);
            drawableA06 = contextRequireContext.getDrawable(AbstractC22362AkN.A03(c33291beA0Z, migColorSchemeA0i2, C01914.msgr__meta_ai_branding_msgr_meta_ai_bg_seamless__dark));
        }
        if (window != null) {
            window.setBackgroundDrawable(drawableA06);
            AbstractC43401vU.A03(window, iBHB);
            C43411vV.A03(window, false);
            C43411vV.A02(window, iBHB);
        }
        AbstractC22363AkO.A1Z(this, AbstractC22355AkG.A0E(this), 19);
        String str = this.A07;
        if (str != null) {
            C27615Cyf c27615Cyf = this.A05;
            if (c27615Cyf == null) {
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            }
            c27615Cyf.A01(str);
        }
    }
}
