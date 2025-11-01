package com.facebook.messaging.media.editing.photo.image;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.orca.R$drawable.C01892;
import p000X.AbstractC125515vV;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC42001JtZ;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass547;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2D2;
import p000X.C2FW;
import p000X.C37866HzE;
import p000X.C37902Hzs;
import p000X.C40623JLr;
import p000X.C43961wV;
import p000X.C49272Fd;
import p000X.C53G;
import p000X.GDL;
import p000X.HTF;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC44619Kzd;
import p000X.InterfaceC84623wX;
import p000X.J6F;
import p000X.J8P;
import p000X.JNJ;
import p000X.JVN;

/* loaded from: classes8.dex */
public final class MultimediaEditorPhotoImageViewer extends Layer implements InterfaceC44619Kzd, CallerContextable {
    public static final CallerContext A0C = CallerContext.A06(MultimediaEditorPhotoImageViewer.class);
    public int A00;
    public View.OnLayoutChangeListener A01;
    public C273418w A02;
    public J8P A03;
    public C40623JLr A04;
    public JNJ A05;
    public AbstractC42001JtZ A06;
    public C43961wV A07;
    public boolean A08;
    public boolean A09;
    public Uri A0A;
    public C2D2 A0B;

    private final void A00(J6F j6f) {
        View view;
        if (j6f.A01 == ImageView.ScaleType.CENTER_CROP) {
            View viewA09 = AbstractC93744aC.A09(this.A07);
            Object parent = viewA09.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null || viewA09.getHeight() == 0 || viewA09.getWidth() == 0) {
                return;
            }
            A09(Math.max(AbstractC36436HSr.A03(viewA09, AbstractC36435HSq.A04(view)), AbstractC36436HSr.A04(viewA09, AbstractC36435HSq.A05(view))));
        }
    }

    @Override // p000X.InterfaceC44619Kzd
    public void A91(int i, int i2, int i3, int i4) {
    }

    @Override // p000X.InterfaceC44619Kzd
    public void ABq() {
        AbstractC42001JtZ abstractC42001JtZ = this.A06;
        if (abstractC42001JtZ == null || abstractC42001JtZ.A02) {
            return;
        }
        abstractC42001JtZ.A0D();
    }

    @Override // p000X.InterfaceC44619Kzd
    public AbstractC42001JtZ Avn() {
        return this.A06;
    }

    @Override // p000X.InterfaceC44619Kzd
    public C2D2 B5M() {
        C2D2 c2d2 = this.A0B;
        if (c2d2 != null) {
            return c2d2.A07();
        }
        return null;
    }

    @Override // p000X.InterfaceC44619Kzd
    public Uri BME() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC44619Kzd
    public View BNo() {
        return AbstractC93744aC.A09(this.A07);
    }

    @Override // p000X.InterfaceC44619Kzd
    public void BSR() {
        C43961wV c43961wV = this.A07;
        if (c43961wV.A05()) {
            c43961wV.A03();
            ((ImageView) c43961wV.A01()).setImageBitmap(null);
            C2D2 c2d2 = this.A0B;
            if (c2d2 != null) {
                c2d2.close();
                this.A0B = null;
            }
        }
    }

    @Override // p000X.InterfaceC44619Kzd
    public boolean BVv() {
        return false;
    }

    @Override // p000X.InterfaceC44619Kzd
    public boolean BbF() {
        return this.A07.A06();
    }

    @Override // p000X.InterfaceC44619Kzd
    public void Bx8() {
        J8P j8p = this.A03;
        if (j8p != null) {
            j8p.A00();
        }
    }

    @Override // p000X.InterfaceC44619Kzd
    public void D1H(JVN jvn) {
    }

    @Override // p000X.InterfaceC44619Kzd
    public void D29(JNJ jnj) {
        this.A05 = jnj;
    }

    @Override // p000X.InterfaceC44619Kzd
    public void D2A(View.OnLayoutChangeListener onLayoutChangeListener) {
        this.A01 = onLayoutChangeListener;
    }

    @Override // p000X.InterfaceC44619Kzd
    public void D79() {
        AbstractC36439HSu.A1R(this);
    }

    @Override // p000X.InterfaceC44619Kzd
    public void DA7(Bitmap bitmap, J6F j6f) {
        C24750yX.A0G(bitmap, 0);
        ((GDL) C273418w.A0D(this.A02)).A00();
        C43961wV c43961wV = this.A07;
        c43961wV.A04();
        ((ImageView) AbstractC93744aC.A09(c43961wV)).setImageBitmap(bitmap);
        A00(j6f);
        J8P j8p = this.A03;
        if (j8p != null) {
            j8p.A01(j6f.A03);
        }
    }

    @Override // p000X.InterfaceC44619Kzd
    public void DA8(Uri uri, J6F j6f) throws Resources.NotFoundException {
        C2FW c2fw;
        boolean zA0U = C24750yX.A0U(uri, j6f);
        this.A0A = uri;
        C43961wV c43961wV = this.A07;
        c43961wV.A04();
        ImageView imageView = (ImageView) AbstractC93744aC.A09(c43961wV);
        imageView.setScaleType(j6f.A01);
        Context context = imageView.getContext();
        if (imageView instanceof MultimediaEditorDraweeView) {
            if (this.A00 != -1) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0V = AbstractC36438HSt.A0V(imageView);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(this.A00);
                marginLayoutParamsA0V.setMargins(dimensionPixelSize, zA0U ? 1 : 0, dimensionPixelSize, dimensionPixelSize * 2);
                imageView.setLayoutParams(marginLayoutParamsA0V);
            }
            MultimediaEditorDraweeView multimediaEditorDraweeView = (MultimediaEditorDraweeView) imageView;
            FbUserSession fbUserSession = j6f.A02;
            CallerContext callerContext = A0C;
            int i = j6f.A00;
            C24750yX.A0H(fbUserSession, zA0U ? 1 : 0, callerContext);
            C37866HzE c37866HzE = new C37866HzE(fbUserSession, multimediaEditorDraweeView);
            multimediaEditorDraweeView.A01 = InterfaceC84623wX.A05;
            InterfaceC162197iL interfaceC162197iLA0T = AbstractC36436HSr.A0T(uri);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A01(multimediaEditorDraweeView.A01);
            c53gA0E.A08 = multimediaEditorDraweeView.A00;
            ((HTF) c53gA0E).A08 = new C49272Fd(i, zA0U);
            AbstractC1286864n.A04(multimediaEditorDraweeView, new AnonymousClass547(c37866HzE), AbstractC22352AkD.A0G(c53gA0E), interfaceC162197iLA0T, callerContext);
            if (this.A08 && (c2fw = (C2FW) AbstractC125515vV.A01(context.getDrawable(C01892.cutout_stickers_checkerboard))) != null) {
                c2fw.A0C(new C37902Hzs(context, imageView, zA0U ? 1 : 0));
            }
        } else {
            ((GDL) C273418w.A0D(this.A02)).A00();
            imageView.setImageURI(uri);
        }
        J8P j8p = this.A03;
        if (j8p != null) {
            j8p.A01(j6f.A03);
        }
    }

    @Override // p000X.InterfaceC44619Kzd
    public void DA9(C2D2 c2d2, J6F j6f) {
        C24750yX.A0G(c2d2, 0);
        ((GDL) C273418w.A0D(this.A02)).A00();
        C2D2 c2d22 = this.A0B;
        C2D2 c2d2A07 = c2d2.A07();
        this.A0B = c2d2A07;
        C43961wV c43961wV = this.A07;
        c43961wV.A04();
        ((ImageView) AbstractC93744aC.A09(c43961wV)).setImageBitmap(AbstractC22353AkE.A0D(c2d2A07));
        C2D2.A04(c2d22);
        A00(j6f);
        J8P j8p = this.A03;
        if (j8p != null) {
            j8p.A01(j6f.A03);
        }
    }

    @Override // p000X.InterfaceC44619Kzd
    public void DGR() {
        AbstractC42001JtZ abstractC42001JtZ = this.A06;
        if (abstractC42001JtZ == null || !abstractC42001JtZ.A02) {
            return;
        }
        abstractC42001JtZ.A0G();
    }

    @Override // p000X.InterfaceC44619Kzd
    public void destroy() {
        C2D2.A04(this.A0B);
    }
}
