package com.facebook.bugreporter.imagepicker;

import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawingview.DrawingView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36436HSr;
import p000X.AbstractC48312Ay;
import p000X.C0DX;
import p000X.C186188pa;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C53F;
import p000X.C93814aK;
import p000X.EnumC41571rt;
import p000X.InterfaceC162197iL;
import p000X.JRI;
import p000X.K09;

/* loaded from: classes8.dex */
public final class BugReporterImagePickerDoodleFragment extends AbstractC48312Ay implements CallerContextable {
    public static final CallerContext A0C = CallerContext.A06(BugReporterImagePickerDoodleFragment.class);
    public FrameLayout A00;
    public JRI A01;
    public View A02;
    public ImageView A03;
    public C93814aK A04;
    public DrawingView A05;
    public final C273418w A06 = C273518x.A00(16433);
    public final C273418w A0A = AbstractC165607oQ.A0J();
    public final C273418w A08 = C273518x.A00(131280);
    public final C273418w A09 = C27791Ba.A01(this, 49494);
    public final C273418w A0B = C273318u.A00(65538);
    public final C273418w A07 = C273518x.A00(131291);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setTitle(getString(2132019454));
        dialogA0y.setCanceledOnTouchOutside(true);
        return dialogA0y;
    }

    @Override // p000X.C09Z
    public void A10() {
        super.A10();
        C93814aK c93814aK = this.A04;
        if (c93814aK != null) {
            c93814aK.A04();
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-990633191);
        super.onActivityCreated(bundle);
        ImageView imageView = (ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b13aa);
        InterfaceC162197iL interfaceC162197iLA0T = AbstractC36436HSr.A0T((Uri) requireArguments().getParcelable("arg_screenshot_bitmap_uri"));
        C53F c53fA0G = AbstractC22352AkD.A0G(AbstractC165627oS.A0Q());
        CallerContext callerContext = A0C;
        C24750yX.A0F(imageView);
        AbstractC1286864n.A05(imageView, c53fA0G, interfaceC162197iLA0T, callerContext);
        this.A03 = imageView;
        DrawingView drawingView = (DrawingView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06f7);
        int iA03 = AbstractC22353AkE.A03(getContext(), EnumC41571rt.A0z);
        drawingView.A0P.setColor(iA03);
        drawingView.A05 = iA03;
        drawingView.A0K = false;
        this.A05 = drawingView;
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0161);
        K09.A01(viewA07, this, 8);
        this.A02 = viewA07;
        this.A00 = (FrameLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0a27);
        C0DX.A08(-630759184, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1994460530);
        super.onCreate(bundle);
        this.A04 = ((C186188pa) C273418w.A0D(this.A0B)).A00(getContext());
        C0DX.A08(-1597401256, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-499087991);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e00de, viewGroup);
        C0DX.A08(1460794979, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-2045894693);
        super.onDestroy();
        C93814aK c93814aK = this.A04;
        if (c93814aK != null) {
            c93814aK.A04();
        }
        C0DX.A08(-1121259953, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(627004251);
        super.onStart();
        C93814aK c93814aKA00 = this.A04;
        if (c93814aKA00 == null) {
            c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0B)).A00(getContext());
            this.A04 = c93814aKA00;
        }
        c93814aKA00.A02();
        C0DX.A08(-1031191636, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-1406101894);
        super.onStop();
        C93814aK c93814aK = this.A04;
        if (c93814aK != null) {
            c93814aK.A04();
        }
        C0DX.A08(-1194222333, iA02);
    }
}
