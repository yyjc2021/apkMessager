package com.facebook.messaging.expandablecomponent.dialogfragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediatraydialogfragment.MediaTrayDialogFragment;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22362AkN;
import p000X.AbstractC36435HSq;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0LR;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C22888AtK;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C273418w;
import p000X.C28u;
import p000X.C29X;
import p000X.C29Y;
import p000X.C33291be;
import p000X.C40615JLg;
import p000X.C61692qy;
import p000X.D26;
import p000X.DialogC39089Ig0;
import p000X.EnumC45451zD;
import p000X.K09;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class ExpandableBottomSheetDialogFragment extends AbstractC48312Ay implements C0LR {
    public ExpandableBottomSheetDialogFragmentContainer A00;
    public MigColorScheme A01;
    public final C273418w A02 = AbstractC22354AkF.A0V(this);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        return new DialogC39089Ig0(getContext(), this, A0w());
    }

    public float A1R() {
        return 0.9f;
    }

    public View A1S() {
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = ((MediaTrayDialogFragment) this).A01;
        if (swipeableMediaTrayContainerView != null) {
            return AbstractC07540Bh.A02(swipeableMediaTrayContainerView, R.id._name_removed__res_0x7f0b160c);
        }
        return null;
    }

    public View A1T(Context context) {
        MediaTrayDialogFragment mediaTrayDialogFragment = (MediaTrayDialogFragment) this;
        mediaTrayDialogFragment.A01 = (SwipeableMediaTrayContainerView) AbstractC07540Bh.A02(LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0776, (ViewGroup) null, false), R.id._name_removed__res_0x7f0b15ff);
        mediaTrayDialogFragment.A1c();
        return mediaTrayDialogFragment.A01;
    }

    public final MigColorScheme A1U() {
        MigColorScheme migColorScheme = this.A01;
        return migColorScheme == null ? AbstractC165627oS.A0o(this.A02) : migColorScheme;
    }

    public void A1V() {
    }

    public void A1W() {
    }

    public boolean A1X() {
        return false;
    }

    public boolean A1Y() {
        return false;
    }

    public boolean A1Z() {
        return false;
    }

    public boolean A1a() {
        MediaTrayDialogFragment mediaTrayDialogFragment = (MediaTrayDialogFragment) this;
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = mediaTrayDialogFragment.A01;
        if (swipeableMediaTrayContainerView == null) {
            return false;
        }
        FbUserSession fbUserSession = mediaTrayDialogFragment.A00;
        if (fbUserSession != null) {
            return swipeableMediaTrayContainerView.A0Z(fbUserSession);
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    public boolean A1b() {
        SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = ((MediaTrayDialogFragment) this).A01;
        if (swipeableMediaTrayContainerView == null) {
            return false;
        }
        if (swipeableMediaTrayContainerView.A0U().A03 != null) {
            return !AbstractC22354AkF.A1Z(r0);
        }
        C24750yX.A0O("recyclerView");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(827274913);
        super.onCreate(bundle);
        this.A01 = bundle != null ? (MigColorScheme) bundle.getParcelable(AbstractC22351AkC.A00(112)) : null;
        A0q(1, C01942._name_removed__res_0x7f1f04df);
        C0DX.A08(1552974159, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1953099754);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01de, viewGroup, false);
        C0DX.A08(432595298, iA02);
        return viewInflate;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(AbstractC22351AkC.A00(112), this.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer;
        int i;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer2 = (ExpandableBottomSheetDialogFragmentContainer) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b07e5);
        this.A00 = expandableBottomSheetDialogFragmentContainer2;
        if (expandableBottomSheetDialogFragmentContainer2 != null) {
            Context contextA0B = AbstractC93734aB.A0B(view);
            expandableBottomSheetDialogFragmentContainer2.A0M.addView(A1T(contextA0B));
            ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer3 = this.A00;
            if (expandableBottomSheetDialogFragmentContainer3 != null) {
                View viewA1S = A1S();
                if (viewA1S != null) {
                    ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(viewA1S);
                    if (viewGroupA0j != null) {
                        viewGroupA0j.removeView(viewA1S);
                    }
                    expandableBottomSheetDialogFragmentContainer3.A0N.addView(viewA1S);
                }
                ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer4 = this.A00;
                if (expandableBottomSheetDialogFragmentContainer4 != null) {
                    C26u c26uA01 = C26D.A01(AbstractC22352AkD.A0L(contextA0B), null, 0);
                    MigColorScheme migColorSchemeA1U = A1U();
                    C29Y c29y = C29X.A02;
                    C29X c29xA0G = AbstractC22362AkN.A0G(C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), EnumC45451zD.A07.A00(), 0);
                    C24750yX.A0G(migColorSchemeA1U, 2);
                    C22888AtK c22888AtK = new C22888AtK();
                    c22888AtK.A00 = c29xA0G;
                    c22888AtK.A01 = migColorSchemeA1U;
                    c22888AtK.A02 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26uA01.A2P(c22888AtK);
                    c26uA01.A0y(AbstractC165607oQ.A02(EnumC45451zD.A05));
                    expandableBottomSheetDialogFragmentContainer4.A0O.A11(c26uA01.A00);
                    ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer5 = this.A00;
                    if (expandableBottomSheetDialogFragmentContainer5 != null) {
                        float fA1R = A1R();
                        expandableBottomSheetDialogFragmentContainer5.A00 = fA1R;
                        expandableBottomSheetDialogFragmentContainer5.A06 = !(this instanceof MediaTrayDialogFragment);
                        expandableBottomSheetDialogFragmentContainer5.A09 = A1Y();
                        int i2 = expandableBottomSheetDialogFragmentContainer5.A01;
                        if (i2 > 0) {
                            expandableBottomSheetDialogFragmentContainer5.A02 = (int) (i2 * fA1R);
                            expandableBottomSheetDialogFragmentContainer5.getLayoutParams().height = expandableBottomSheetDialogFragmentContainer5.A02;
                        } else {
                            expandableBottomSheetDialogFragmentContainer5.A08 = true;
                        }
                        if (A1Z()) {
                            MigColorScheme migColorSchemeA1U2 = A1U();
                            C33291be c33291be = new C33291be();
                            c33291be.A01 = false;
                            boolean zA1Z = AbstractC22362AkN.A1Z(c33291be, migColorSchemeA1U2);
                            ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer6 = this.A00;
                            if (zA1Z) {
                                if (expandableBottomSheetDialogFragmentContainer6 != null) {
                                    i = C01903.mig_bottom_sheet_dark_background;
                                    expandableBottomSheetDialogFragmentContainer6.setBackgroundResource(i);
                                }
                            } else if (expandableBottomSheetDialogFragmentContainer6 != null) {
                                i = C01903.mig_bottom_sheet_light_background;
                                expandableBottomSheetDialogFragmentContainer6.setBackgroundResource(i);
                            }
                            expandableBottomSheetDialogFragmentContainer = this.A00;
                            if (expandableBottomSheetDialogFragmentContainer != null) {
                                expandableBottomSheetDialogFragmentContainer.A05 = new C40615JLg(this);
                                Dialog dialogA0o = A0o();
                                MigColorScheme migColorSchemeA1U3 = A1U();
                                C24750yX.A0G(migColorSchemeA1U3, 1);
                                Window window = dialogA0o.getWindow();
                                if (window == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                D26.A00(window, migColorSchemeA1U3);
                                K09.A01(AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b07e4), this, 56);
                                return;
                            }
                        } else {
                            ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer7 = this.A00;
                            if (expandableBottomSheetDialogFragmentContainer7 != null) {
                                expandableBottomSheetDialogFragmentContainer7.setBackgroundTintList(ColorStateList.valueOf(A1U().BHB()));
                                expandableBottomSheetDialogFragmentContainer = this.A00;
                                if (expandableBottomSheetDialogFragmentContainer != null) {
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O("container");
        throw C0RU.createAndThrow();
    }
}
