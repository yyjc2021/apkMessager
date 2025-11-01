package com.facebook.messaging.montage.composer;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropDraweeView;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropOverlayView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.proxygen.TraceFieldType;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43371vR;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C2KC;
import p000X.C40758JRd;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC34131dQ;
import p000X.InterfaceC44443Kwl;
import p000X.JMX;
import p000X.JVQ;
import p000X.K09;

/* loaded from: classes8.dex */
public class CanvasOverlayCropViewFragment extends AbstractC48312Ay implements CallerContextable {
    public static final CallerContext A0J = CallerContext.A06(CanvasOverlayCropViewFragment.class);
    public Bitmap A02;
    public Rect A03;
    public Uri A04;
    public View A05;
    public View A06;
    public View A07;
    public View A08;
    public FbUserSession A09;
    public InterfaceC44443Kwl A0A;
    public CanvasOverlayCropDraweeView A0B;
    public CanvasOverlayCropOverlayView A0C;
    public final C0M4 A0F = C271918d.A00(82889);
    public final C0M4 A0G = AbstractC93744aC.A0G();
    public final C0M4 A0I = AbstractC36436HSr.A0a();
    public final C0M4 A0H = C271818c.A00(32821);
    public final Rect A0E = new Rect(0, 0, 0, 0);
    public int A01 = 0;
    public int A00 = 0;
    public C40758JRd A0D = null;

    public static CanvasOverlayCropViewFragment A06(Rect rect, Uri uri, Integer num, Integer num2) {
        AnonymousClass066.A00(uri);
        CanvasOverlayCropViewFragment canvasOverlayCropViewFragment = new CanvasOverlayCropViewFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(TraceFieldType.Uri, uri);
        canvasOverlayCropViewFragment.setArguments(bundleA0G);
        if (rect != null) {
            bundleA0G.putParcelable("rect", rect);
        }
        if (num != null) {
            bundleA0G.putInt("rotation", num.intValue());
        }
        if (num2 != null) {
            bundleA0G.putInt("aspect", num2.intValue());
        }
        return canvasOverlayCropViewFragment;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        int i;
        this.A09 = ECJ.A09(this);
        A0q(1, C01942._name_removed__res_0x7f1f04fe);
        Dialog dialogA0y = super.A0y(bundle);
        Bundle bundle2 = this.mArguments;
        this.A04 = bundle2 == null ? null : (Uri) bundle2.getParcelable(TraceFieldType.Uri);
        Bundle bundle3 = this.mArguments;
        this.A03 = bundle3 != null ? (Rect) bundle3.getParcelable("rect") : null;
        Bundle bundle4 = this.mArguments;
        int i2 = bundle4 != null ? bundle4.getInt("rotation", 0) : 0;
        this.A01 = i2;
        this.A00 = i2;
        Bundle bundle5 = this.mArguments;
        if (bundle5 != null && bundle5.containsKey("aspect") && (i = this.mArguments.getInt("aspect")) >= 0 && i < C0RG.A00(5).length) {
            this.A0D = new C40758JRd(C0RG.A00(5)[i]);
        }
        return dialogA0y;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(532503056);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03b1);
        C0DX.A08(1549477940, iA02);
        return viewA0C;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        InterfaceC44443Kwl interfaceC44443Kwl = this.A0A;
        if (interfaceC44443Kwl != null) {
            interfaceC44443Kwl.onDismiss();
        }
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        super.onViewCreated(view, bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            AbstractC43371vR.A00(window, 5381);
        }
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b128c);
        this.A06 = viewA07;
        K09.A01(viewA07, this, 98);
        ImageView imageView = (ImageView) this.A06;
        C0M4 c0m4 = this.A0I;
        AbstractC36436HSr.A1F(imageView, EnumC34131dQ.A0m, AbstractC36435HSq.A0q(c0m4));
        View viewA072 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b134e);
        this.A08 = viewA072;
        K09.A01(viewA072, this, 99);
        AbstractC36436HSr.A1F((ImageView) this.A08, EnumC34131dQ.A6T, AbstractC36435HSq.A0q(c0m4));
        View viewA073 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b12fb);
        this.A07 = viewA073;
        K09.A01(viewA073, this, 100);
        View view2 = this.A07;
        Integer num = C0RG.A01;
        C2KC.A01(view2, num);
        CanvasOverlayCropOverlayView canvasOverlayCropOverlayView = (CanvasOverlayCropOverlayView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1664);
        this.A0C = canvasOverlayCropOverlayView;
        canvasOverlayCropOverlayView.A08 = new JVQ(this);
        CanvasOverlayCropDraweeView canvasOverlayCropDraweeView = (CanvasOverlayCropDraweeView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1663);
        this.A0B = canvasOverlayCropDraweeView;
        canvasOverlayCropDraweeView.A05 = new JMX(this);
        AnonymousClass066.A00(this.A09);
        canvasOverlayCropDraweeView.A01(this.A04, A0J, this.A00);
        View viewA074 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b06f0);
        this.A05 = viewA074;
        K09.A01(viewA074, this, 101);
        C2KC.A01(this.A05, num);
        if (this.A0D != null) {
            this.A06.setVisibility(8);
            C40758JRd c40758JRd = this.A0D;
            if (c40758JRd != null) {
                this.A0C.A07(c40758JRd);
            }
        }
    }
}
