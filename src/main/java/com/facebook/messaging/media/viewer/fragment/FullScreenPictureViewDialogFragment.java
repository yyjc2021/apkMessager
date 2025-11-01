package com.facebook.messaging.media.viewer.fragment;

import android.content.Context;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.C0C4;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1SJ;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C37098HiV;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.ECE;
import p000X.EnumC41571rt;
import p000X.InterfaceC84623wX;
import p000X.K09;

/* loaded from: classes8.dex */
public final class FullScreenPictureViewDialogFragment extends FullScreenDialogFragment implements CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(FullScreenPictureViewDialogFragment.class);
    public Toolbar A00;
    public FbDraweeView A01;
    public Context A02;
    public FbUserSession A03;
    public final C1SJ A04 = (C1SJ) C272118f.A01(16618);

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1339086647);
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        this.A03 = C18P.A0L(this);
        int iA03 = C0DE.A03(contextRequireContext, R.attr._name_removed__res_0x7f040592, C01942._name_removed__res_0x7f1f04f1);
        A0q(2, iA03);
        this.A02 = new ContextThemeWrapper(contextRequireContext, iA03);
        C0DX.A08(-1505032791, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1961084673);
        C24750yX.A0G(layoutInflater, 0);
        Context context = this.A02;
        if (context == null) {
            C24750yX.A0O("themedContext");
            throw C0RU.createAndThrow();
        }
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater.cloneInContext(context), viewGroup, C01932._name_removed__res_0x7f1e046e, false);
        C0DX.A08(1317190747, iA02);
        return viewA0F;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundleRequireArguments = requireArguments();
        String string = bundleRequireArguments.getString(AbstractC22351AkC.A00(176), "");
        FbDraweeView fbDraweeView = (FbDraweeView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b114a);
        this.A01 = fbDraweeView;
        if (fbDraweeView != null) {
            fbDraweeView.A0B(InterfaceC84623wX.A05);
            FbDraweeView fbDraweeView2 = this.A01;
            if (fbDraweeView2 != null) {
                fbDraweeView2.A00.A00().A0C = new C37098HiV();
                FbDraweeView fbDraweeView3 = this.A01;
                if (fbDraweeView3 != null) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(string);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    fbDraweeView3.A08(uriA04, A05);
                    Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0918);
                    this.A00 = toolbar;
                    String str = "toolbar";
                    if (toolbar != null) {
                        toolbar.A0S(bundleRequireArguments.getString(ECE.A00(643), ""));
                        Toolbar toolbar2 = this.A00;
                        if (toolbar2 != null) {
                            Context context = getContext();
                            EnumC41571rt enumC41571rt = EnumC41571rt.A1Y;
                            C41611rx c41611rx = C41601rw.A02;
                            toolbar2.A0M(c41611rx.A03(context, enumC41571rt));
                            Toolbar toolbar3 = this.A00;
                            if (toolbar3 != null) {
                                ColorStateList colorStateListValueOf = ColorStateList.valueOf(c41611rx.A03(getContext(), enumC41571rt));
                                toolbar3.A06 = colorStateListValueOf;
                                TextView textView = toolbar3.A0C;
                                if (textView != null) {
                                    textView.setTextColor(colorStateListValueOf);
                                }
                                Toolbar toolbar4 = this.A00;
                                if (toolbar4 != null) {
                                    toolbar4.A0R(bundleRequireArguments.getString("picture_sub_title", ""));
                                    Toolbar toolbar5 = this.A00;
                                    if (toolbar5 != null) {
                                        toolbar5.A0K(2132025360);
                                        Toolbar toolbar6 = this.A00;
                                        if (toolbar6 != null) {
                                            toolbar6.A0P(K09.A00(this, 88));
                                            C1SJ c1sj = this.A04;
                                            FbUserSession fbUserSession = this.A03;
                                            if (fbUserSession == null) {
                                                str = "fbUserSession";
                                            } else {
                                                Context context2 = this.A02;
                                                if (context2 != null) {
                                                    c1sj.A09(context2, this, fbUserSession);
                                                    return;
                                                }
                                                str = "themedContext";
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                } else {
                    C24750yX.A0O("pictureView");
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
