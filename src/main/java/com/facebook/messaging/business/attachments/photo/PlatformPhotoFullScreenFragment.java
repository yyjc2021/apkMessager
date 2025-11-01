package com.facebook.messaging.business.attachments.photo;

import android.R;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC1286864n;
import p000X.AbstractC22353AkE;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.AnonymousClass547;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C37098HiV;
import p000X.HWP;
import p000X.Hz9;
import p000X.InterfaceC84623wX;

/* loaded from: classes8.dex */
public final class PlatformPhotoFullScreenFragment extends AbstractC48312Ay implements CallerContextable {
    public static final CallerContext A03 = CallerContext.A06(PlatformPhotoFullScreenFragment.class);
    public float A00;
    public FbDraweeView A01;
    public String A02;

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        float f;
        int iA02 = C0DX.A02(304766162);
        super.onCreate(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle == null) {
            if (bundle2 != null) {
                this.A02 = bundle2.getString("image_uri");
                f = bundle2.getFloat("aspect_ratio");
            }
            A0q(2, R.style.Theme.NoTitleBar.Fullscreen);
            C0DX.A08(-10756934, iA02);
        }
        this.A02 = bundle.getString("image_uri");
        f = bundle.getFloat("aspect_ratio");
        this.A00 = f;
        A0q(2, R.style.Theme.NoTitleBar.Fullscreen);
        C0DX.A08(-10756934, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1980424359);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e05b0, false);
        C0DX.A08(-1060095535, iA02);
        return viewA0F;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("image_uri", this.A02);
        bundle.putFloat("aspect_ratio", this.A00);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b11be);
        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type com.facebook.drawee.fbpipeline.FbDraweeView");
        FbDraweeView fbDraweeView = (FbDraweeView) viewFindViewById;
        this.A01 = fbDraweeView;
        if (fbDraweeView == null) {
            throw AnonymousClass001.A0O();
        }
        fbDraweeView.setVisibility(0);
        fbDraweeView.A0B(InterfaceC84623wX.A05);
        C37098HiV c37098HiV = new C37098HiV();
        HWP hwp = fbDraweeView.A00;
        hwp.A00().A0C = c37098HiV;
        fbDraweeView.A03(this.A00);
        Object obj = this.A02;
        Uri uri = obj instanceof Uri ? (Uri) obj : null;
        AbstractC1286864n.A00(uri, fbDraweeView, new AnonymousClass547(new Hz9(1)), hwp.A01(), A03);
    }
}
