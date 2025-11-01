package com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.io.Serializable;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22362AkN;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BSR;
import p000X.BT7;
import p000X.BW5;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C25014Bp5;
import p000X.C26D;
import p000X.C26u;
import p000X.C27486Cvv;
import p000X.C28261DSh;
import p000X.C29102DnB;
import p000X.C29T;
import p000X.C29V;
import p000X.C2w4;
import p000X.C35791gc;
import p000X.C36571hz;
import p000X.C41681s6;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.CAU;
import p000X.CJ9;
import p000X.DFH;
import p000X.EnumC34131dQ;
import p000X.InterfaceC30068E7f;
import p000X.InterfaceC78183kB;
import p000X.N15;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class HideContactNuxFragment extends SlidingSheetFullScreenDialogFragment {
    public C2w4 A00;
    public FbUserSession A01;
    public C27486Cvv A02;
    public InterfaceC30068E7f A03;
    public N15 A04;
    public MigColorScheme A05;
    public Integer A06;
    public String A07;
    public LithoView A08;
    public final C0K4 A09 = AnonymousClass016.A01(new C29102DnB(this, 23));

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        String str;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1414922518);
        this.A05 = AbstractC22362AkN.A0k(this);
        this.A02 = (C27486Cvv) AbstractC22356AkH.A0l(this, 83309);
        this.A01 = C18P.A0L(this);
        Serializable serializable = requireArguments().getSerializable("args_entry_point");
        if (serializable != null) {
            String str2 = (String) serializable;
            switch (str2.hashCode()) {
                case -929969636:
                    str = "universal_search";
                    break;
                case -44063026:
                    str = "note_consumption";
                    break;
                case 1052233881:
                    str = "privacy_setting";
                    break;
                case 1283801573:
                    str = "people_tab";
                    break;
                case 1841605967:
                    str = "inbox_tray";
                    break;
                default:
                    throw AbstractC10760Rg.A04("Invalid entry point: ", str2);
            }
            if (str2.equals(str)) {
                this.A07 = str;
                Serializable serializable2 = requireArguments().getSerializable("args_presence_type");
                if (serializable2 != null) {
                    this.A00 = (C2w4) serializable2;
                    this.A06 = AbstractC22356AkH.A0h(requireArguments(), "args_active_now_position");
                    this.A08 = AbstractC22356AkH.A0N(layoutInflater.getContext());
                    FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
                    LithoView lithoView = this.A08;
                    if (lithoView == null) {
                        AbstractC22352AkD.A12();
                        throw C0RU.createAndThrow();
                    }
                    frameLayoutA0K.addView(lithoView);
                    C0DX.A08(-2027297400, iA05);
                    return frameLayoutA0K;
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -412316365;
            }
            throw AbstractC10760Rg.A04("Invalid entry point: ", str2);
        }
        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
        i = -799266306;
        C0DX.A08(i, iA05);
        throw illegalStateExceptionA0P;
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A08;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            MigColorScheme migColorScheme = this.A05;
            String str = "colorScheme";
            if (migColorScheme != null) {
                C18P.A11(lithoView, migColorScheme);
                C24750yX.A0F(c41681s6);
                C28261DSh c28261DShA00 = C28261DSh.A00(this, 153);
                C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
                MigColorScheme migColorScheme2 = this.A05;
                if (migColorScheme2 != null) {
                    c93934aXA0X.A2T(migColorScheme2);
                    c93934aXA0X.A2V(c28261DShA00);
                    c93934aXA0X.A2a(false);
                    C93914aV c93914aVA2N = c93934aXA0X.A2N();
                    LithoView lithoView2 = this.A08;
                    if (lithoView2 != null) {
                        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                        c26uA01.A2P(c93914aVA2N);
                        MigColorScheme migColorScheme3 = this.A05;
                        if (migColorScheme3 != null) {
                            String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(this), 2132026101);
                            AbstractC272018e.A05(68418);
                            FbUserSession fbUserSession = this.A01;
                            if (fbUserSession != null) {
                                int i = C35791gc.A04(fbUserSession) ? 2132023524 : 2132023513;
                                C0K4 c0k4 = this.A09;
                                String strA0q = AbstractC22356AkH.A0q(this, ((User) c0k4.getValue()).A0a.A03(), i);
                                C24750yX.A0F(strA0q);
                                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A31;
                                String strA0q2 = AbstractC22356AkH.A0q(this, ((User) c0k4.getValue()).A0a.A03(), 2132023514);
                                C29V c29v = C29V.A09;
                                C29T c29t = C29T.A0D;
                                List listA10 = AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, strA0q2, strA0q, null), new BSR(EnumC34131dQ.A15, c29v, c29t, getString(2132023519), AbstractC22356AkH.A0q(this, ((User) c0k4.getValue()).A0a.A03(), 2132023518), null), new BSR(EnumC34131dQ.A7m, c29v, c29t, getString(2132023517), getString(2132023516), null));
                                BT7 bt7 = new BT7(DFH.A01(this, 19), DFH.A01(this, 20), AbstractC22354AkF.A0x(this, 2132023511), getString(2132023512), true);
                                FbUserSession fbUserSession2 = this.A01;
                                if (fbUserSession2 != null) {
                                    InterfaceC78183kB interfaceC78183kBA0Q = ((C36571hz) C1C7.A02(null, fbUserSession2, 16670)).A0Q((User) c0k4.getValue());
                                    C24750yX.A0C(interfaceC78183kBA0Q);
                                    CAU cau = new CAU();
                                    cau.A00 = interfaceC78183kBA0Q;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView2.A11(AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A02, new BW5(bt7, cau, null, null, getString(2132023515, ((User) c0k4.getValue()).A0a.A03(), strA0k), listA10, true, true), null, migColorScheme3, false)));
                                    return;
                                }
                            }
                            str = "fbUserSession";
                        }
                    }
                    C24750yX.A0O("lithoView");
                }
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("lithoView");
        }
        throw C0RU.createAndThrow();
    }
}
