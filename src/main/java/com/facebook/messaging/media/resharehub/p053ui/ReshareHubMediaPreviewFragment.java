package com.facebook.messaging.media.resharehub.p053ui;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC43401vU;
import p000X.AbstractC474926y;
import p000X.AbstractC48312Ay;
import p000X.AbstractC55342df;
import p000X.AnonymousClass001;
import p000X.AnonymousClass271;
import p000X.AnonymousClass273;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1c5;
import p000X.C24243Bce;
import p000X.C24664BjR;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28261DSh;
import p000X.C29T;
import p000X.C29V;
import p000X.C41681s6;
import p000X.C43411vV;
import p000X.C93974ab;
import p000X.C93994ad;
import p000X.DBA;
import p000X.EnumC34121dP;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ReshareHubMediaPreviewFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public LithoView A01;
    public LithoView A02;
    public ReshareHubPreviewModel A03;
    public ThreadKey A04;
    public MigColorScheme A05;
    public final C29T A0B = C29T.A0C;
    public final C273418w A0A = C27791Ba.A01(this, 69572);
    public final C273418w A09 = C273518x.A00(68224);
    public final C273418w A08 = C273518x.A00(16587);
    public final C273418w A06 = C273518x.A00(66025);
    public final C273418w A07 = C273318u.A00(147834);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-814662366);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        A0q(2, R.style.Theme.NoTitleBar);
        C0DX.A08(-1091070859, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1099483279);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06d3, viewGroup, false);
        C0DX.A08(-1717889697, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-251218753);
        super.onDestroy();
        AbstractC55342df.A00(A1J(), 4);
        C0DX.A08(-372078540, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ReshareHubPreviewModel reshareHubPreviewModel;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        MigColorScheme migColorScheme = bundle2 != null ? (MigColorScheme) bundle2.getParcelable("color_scheme") : null;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A05 = migColorScheme;
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || (reshareHubPreviewModel = (ReshareHubPreviewModel) bundle3.getParcelable("media_preview_model")) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = reshareHubPreviewModel;
        Bundle bundle4 = this.mArguments;
        this.A04 = bundle4 != null ? AbstractC22355AkG.A0T(bundle4) : null;
        Dialog dialog = this.mDialog;
        Window window = dialog != null ? dialog.getWindow() : null;
        MigColorScheme migColorScheme2 = this.A05;
        if (migColorScheme2 != null) {
            int iBHB = migColorScheme2.BHB();
            if (window != null) {
                window.setBackgroundDrawable(AbstractC22352AkD.A06(iBHB));
                AbstractC43401vU.A03(window, iBHB);
                C43411vV.A03(window, false);
                C43411vV.A02(window, iBHB);
            }
            this.A02 = (LithoView) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b1303);
            this.A01 = (LithoView) view.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b1302);
            LithoView lithoView = this.A02;
            String str2 = "toolbar";
            if (lithoView != null) {
                C41681s6 c41681s6 = lithoView.A0A;
                ReshareHubPreviewModel reshareHubPreviewModel2 = this.A03;
                if (reshareHubPreviewModel2 == null) {
                    str2 = "reshareHubPreviewModel";
                } else {
                    String strA0w = AbstractC22353AkE.A0w(c41681s6, C24750yX.areEqual(reshareHubPreviewModel2.A09, "REEL") ? 2132031719 : 2132031718);
                    AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                    anonymousClass273A00.A2U();
                    MigColorScheme migColorScheme3 = this.A05;
                    if (migColorScheme3 != null) {
                        C29T c29t = this.A0B;
                        C29V c29v = C29V.A09;
                        FbUserSession fbUserSession = this.A00;
                        if (fbUserSession != null) {
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            C24750yX.A0G(c29t, 3);
                            C24664BjR c24664BjR = new C24664BjR();
                            c24664BjR.A05 = migColorScheme3;
                            c24664BjR.A06 = strA0w;
                            c24664BjR.A04 = c29t;
                            c24664BjR.A03 = c29v;
                            c24664BjR.A02 = fbUserSession;
                            c24664BjR.A01 = truncateAt;
                            c24664BjR.A00 = Integer.MAX_VALUE;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AnonymousClass271 anonymousClass271A0S = AbstractC22352AkD.A0S(c24664BjR, anonymousClass273A00);
                            C93994ad c93994adA05 = C93974ab.A05(c41681s6);
                            FbUserSession fbUserSession2 = this.A00;
                            if (fbUserSession2 != null) {
                                c93994adA05.A2P(fbUserSession2);
                                MigColorScheme migColorScheme4 = this.A05;
                                if (migColorScheme4 != null) {
                                    c93994adA05.A2R(migColorScheme4);
                                    c93994adA05.A2S(EnumC34121dP.A02);
                                    c93994adA05.A01.A01 = migColorScheme4.AWt();
                                    c93994adA05.A2T(C28261DSh.A00(this, 162));
                                    c93994adA05.A2W(false);
                                    c93994adA05.A2Q(anonymousClass271A0S);
                                    DBA dbaA00 = DBA.A00();
                                    MigColorScheme migColorScheme5 = this.A05;
                                    if (migColorScheme5 != null) {
                                        dbaA00.A02 = migColorScheme5;
                                        dbaA00.A03 = c41681s6.A0P(2132031717);
                                        c93994adA05.A2U(DBA.A03(dbaA00, this, 71));
                                        C93974ab c93974abA2N = c93994adA05.A2N();
                                        LithoView lithoView2 = this.A02;
                                        if (lithoView2 != null) {
                                            lithoView2.A11(c93974abA2N);
                                            ReshareHubPreviewModel reshareHubPreviewModel3 = this.A03;
                                            str = "reshareHubPreviewModel";
                                            if (reshareHubPreviewModel3 != null) {
                                                if ("PHOTO".equals(reshareHubPreviewModel3.A09)) {
                                                    ((C1c5) C273418w.A0D(this.A06)).A00();
                                                }
                                                LithoView lithoView3 = this.A01;
                                                if (lithoView3 == null) {
                                                    str = "content";
                                                } else {
                                                    FbUserSession fbUserSession3 = this.A00;
                                                    if (fbUserSession3 == null) {
                                                        str = "fbUserSession";
                                                    } else {
                                                        ReshareHubPreviewModel reshareHubPreviewModel4 = this.A03;
                                                        if (reshareHubPreviewModel4 != null) {
                                                            MigColorScheme migColorScheme6 = this.A05;
                                                            if (migColorScheme6 != null) {
                                                                C24243Bce c24243Bce = new C24243Bce();
                                                                c24243Bce.A00 = fbUserSession3;
                                                                c24243Bce.A01 = reshareHubPreviewModel4;
                                                                c24243Bce.A02 = migColorScheme6;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                lithoView3.A11(c24243Bce);
                                                                AbstractC55342df.A00(A1J(), 1);
                                                                return;
                                                            }
                                                            str = "colorScheme";
                                                        }
                                                    }
                                                }
                                            }
                                            C24750yX.A0O(str);
                                        }
                                    }
                                }
                                C24750yX.A0O("colorScheme");
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    } else {
                        C24750yX.A0O("colorScheme");
                    }
                }
                C24750yX.A0O(str2);
            } else {
                C24750yX.A0O(str2);
            }
        } else {
            str = "colorScheme";
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }
}
