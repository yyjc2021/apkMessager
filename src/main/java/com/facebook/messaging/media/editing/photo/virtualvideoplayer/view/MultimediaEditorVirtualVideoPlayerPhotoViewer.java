package com.facebook.messaging.media.editing.photo.virtualvideoplayer.view;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.orca.R;
import com.facebook.widget.text.BetterTextView;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC40372JBp;
import p000X.AbstractC40548JIp;
import p000X.AbstractC41810Jo3;
import p000X.AbstractC42001JtZ;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C21742AZd;
import p000X.C24750yX;
import p000X.C2CG;
import p000X.C2D2;
import p000X.C38285IEu;
import p000X.C39179Ii0;
import p000X.C39180Ii1;
import p000X.C40624JLs;
import p000X.C40782JSb;
import p000X.C41890JrB;
import p000X.C43961wV;
import p000X.C51764P1g;
import p000X.C52891PvD;
import p000X.C53763Qaa;
import p000X.C53778Qax;
import p000X.C53897QiD;
import p000X.C53906QiN;
import p000X.C53936QjG;
import p000X.C54044Qmv;
import p000X.C54098Qox;
import p000X.C6HV;
import p000X.C6HW;
import p000X.InterfaceC44439Kwh;
import p000X.InterfaceC44619Kzd;
import p000X.InterfaceC44622Kzg;
import p000X.J6F;
import p000X.JJY;
import p000X.JNJ;
import p000X.JVN;
import p000X.JXQ;
import p000X.KHU;
import p000X.P6Q;
import p000X.P6R;
import p000X.P6X;
import p000X.PfR;
import p000X.QSg;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MultimediaEditorVirtualVideoPlayerPhotoViewer extends Layer implements InterfaceC44619Kzd, InterfaceC44439Kwh, CallerContextable {
    public Uri A00;
    public C41890JrB A01;
    public AbstractC42001JtZ A02;
    public C43961wV A03;
    public String A04;
    public int[] A05;
    public JVN A06;
    public J6F A07;

    private final void A00() {
        this.A00 = null;
        this.A07 = null;
        this.A05 = null;
        this.A01 = new C41890JrB(0, 0, 0, 0);
        C43961wV c43961wV = this.A03;
        if (c43961wV.A05()) {
            c43961wV.A03();
            ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03)).A0V();
        }
    }

    public static final void A01(MultimediaEditorVirtualVideoPlayerPhotoViewer multimediaEditorVirtualVideoPlayerPhotoViewer) {
        float f;
        int i;
        J6F j6f = multimediaEditorVirtualVideoPlayerPhotoViewer.A07;
        if (j6f == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImageView.ScaleType scaleType = j6f.A01;
        int i2 = AbstractC40548JIp.A00[scaleType.ordinal()];
        if (i2 == 1) {
            f = multimediaEditorVirtualVideoPlayerPhotoViewer.A01.A00;
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(scaleType, "Unsupported scale type: ", AnonymousClass001.A0k()));
            }
            f = multimediaEditorVirtualVideoPlayerPhotoViewer.A01.A04;
        }
        multimediaEditorVirtualVideoPlayerPhotoViewer.A09(f);
        Uri uri = multimediaEditorVirtualVideoPlayerPhotoViewer.A00;
        if (uri == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int[] iArr = j6f.A07;
        String path = uri.getPath();
        if (path == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C53897QiD c53897QiD = new C53897QiD(AnonymousClass001.A0G(path));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c53897QiD.A02 = timeUnit.toMicros(500000L);
        C52891PvD c52891PvDA00 = c53897QiD.A00();
        PfR pfR = PfR.A05;
        C53936QjG c53936QjG = new C53936QjG(pfR, 0L);
        c53936QjG.A03(c52891PvDA00);
        C51764P1g c51764P1g = new C51764P1g(timeUnit, -1L, -1L);
        P6R p6r = new P6R();
        p6r.A01 = 0.0f;
        p6r.A02 = 0.0f;
        p6r.A04 = 1.0f;
        p6r.A03 = 0.0f;
        p6r.A00 = 0.0f;
        p6r.A05 = false;
        C53936QjG.A00(c53936QjG, new C53906QiN(c51764P1g, p6r), "crop_media_effect");
        C53936QjG.A00(c53936QjG, new C53906QiN(new C51764P1g(timeUnit, -1L, -1L), new P6X(0.0f, 0.0f, f, 0.0f, 1.0f, false, true)), "layout_media_effect");
        C51764P1g c51764P1g2 = new C51764P1g(timeUnit, -1L, -1L);
        Integer num = C0RG.A01;
        ValueMapFilterModel valueMapFilterModelA01 = QSg.A01(new TransformMatrixParams(num, num, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false), "basic_adjust", null, null, 110, false);
        valueMapFilterModelA01.A04("strength", Float.valueOf(1.0f));
        Float fValueOf = Float.valueOf(0.0f);
        valueMapFilterModelA01.A04("brightness", fValueOf);
        valueMapFilterModelA01.A04("contrast", fValueOf);
        valueMapFilterModelA01.A04("saturation", fValueOf);
        valueMapFilterModelA01.A04("temperature", fValueOf);
        valueMapFilterModelA01.A04("fade", fValueOf);
        valueMapFilterModelA01.A04("vignette", fValueOf);
        valueMapFilterModelA01.A04(C18M.A00(196), fValueOf);
        valueMapFilterModelA01.A04("shadows", fValueOf);
        valueMapFilterModelA01.A04("sharpen", fValueOf);
        valueMapFilterModelA01.A04("tint_shadows_intensity", fValueOf);
        valueMapFilterModelA01.A07("tint_shadows_color", JJY.A01);
        valueMapFilterModelA01.A04("tint_shadows_intensity", fValueOf);
        valueMapFilterModelA01.A04("tint_highlights_color", fValueOf);
        valueMapFilterModelA01.A07("tint_highlights_color", JJY.A00);
        valueMapFilterModelA01.A04("tint_highlights_intensity", fValueOf);
        valueMapFilterModelA01.A04("tint", fValueOf);
        valueMapFilterModelA01.A04("exposure", fValueOf);
        valueMapFilterModelA01.A04("black_point", fValueOf);
        valueMapFilterModelA01.A04("white_point", fValueOf);
        valueMapFilterModelA01.A04("clarity", fValueOf);
        valueMapFilterModelA01.A04("vibrance", fValueOf);
        valueMapFilterModelA01.A04("noise_reduction", fValueOf);
        valueMapFilterModelA01.A03("is_blend_enabled", true);
        C53936QjG.A00(c53936QjG, new C53906QiN(c51764P1g2, new P6Q(valueMapFilterModelA01)), "color_adjustment_filter_id");
        C53763Qaa c53763Qaa = new C53763Qaa();
        c53763Qaa.A04(new C53778Qax(c53936QjG));
        int i3 = -16777216;
        if (iArr != null) {
            i = iArr[0];
            i3 = iArr[1];
        } else {
            i = -16777216;
        }
        P6Q p6q = new P6Q(AbstractC41810Jo3.A00(i, i3));
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 0);
        p6q.A02 = num2;
        c53763Qaa.A03(pfR, p6q, "gradient_filter_id");
        C54044Qmv c54044QmvA00 = AbstractC40372JBp.A00(pfR, c53763Qaa);
        MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A03);
        FbUserSession fbUserSession = j6f.A02;
        String str = multimediaEditorVirtualVideoPlayerPhotoViewer.A04;
        C6HV c6hv = j6f.A04;
        String str2 = C6HW.A03(c6hv) ? "vvp_photo_story" : C6HV.A00.A09(c6hv) ? "vvp_photo_message" : "vvp_photo_other";
        C24750yX.A0G(fbUserSession, 1);
        C39180Ii1 c39180Ii1 = new C39180Ii1();
        c39180Ii1.A00 = fbUserSession;
        Integer num3 = C0RG.A0C;
        c39180Ii1.A01 = C21742AZd.A00(num3, c39180Ii1, 38);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C39179Ii0 c39179Ii0 = new C39179Ii0();
        c39179Ii0.A00 = fbUserSession;
        c39179Ii0.A01 = C21742AZd.A00(num3, c39179Ii0, 37);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        multimediaEditorVirtualVideoPlayerView.A0Y(fbUserSession, c39179Ii0, c54044QmvA00, c39180Ii1, str, str2);
        JXQ jxq = ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A03)).A02;
        if (jxq != null) {
            jxq.A0G = false;
            InterfaceC44622Kzg interfaceC44622Kzg = jxq.A09;
            if (interfaceC44622Kzg != null) {
                interfaceC44622Kzg.D4e(false);
            }
        }
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A03)).A01 = new C40624JLs(multimediaEditorVirtualVideoPlayerPhotoViewer);
        MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView2 = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(multimediaEditorVirtualVideoPlayerPhotoViewer.A03);
        KHU khu = new KHU(multimediaEditorVirtualVideoPlayerPhotoViewer, 0);
        JXQ jxq2 = multimediaEditorVirtualVideoPlayerView2.A02;
        if (jxq2 != null) {
            jxq2.A0D.add(khu);
        }
        C41890JrB c41890JrB = multimediaEditorVirtualVideoPlayerPhotoViewer.A01;
        A02(multimediaEditorVirtualVideoPlayerPhotoViewer, c41890JrB.A07, c41890JrB.A06, c41890JrB.A09, c41890JrB.A08, 0);
    }

    public static final void A02(MultimediaEditorVirtualVideoPlayerPhotoViewer multimediaEditorVirtualVideoPlayerPhotoViewer, int i, int i2, int i3, int i4, int i5) {
        JVN jvn = multimediaEditorVirtualVideoPlayerPhotoViewer.A06;
        if (jvn != null) {
            int iMin = Math.min(i3, (int) (i3 * ((Layer) multimediaEditorVirtualVideoPlayerPhotoViewer).A00));
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 1);
            C38285IEu c38285IEu = new C38285IEu();
            c38285IEu.A05 = num;
            c38285IEu.A02 = iMin;
            c38285IEu.A00 = (int) (iMin / (i / i2));
            c38285IEu.A01 = i5;
            c38285IEu.A04 = i3;
            c38285IEu.A03 = i4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jvn.A00(c38285IEu);
        }
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public void A08(float f) {
        super.A08(f);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03)).A0W(super.A03, super.A04, super.A00, super.A02);
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public void A09(float f) {
        super.A09(f);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03)).A0W(super.A03, super.A04, f, super.A02);
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public void A0A(float f, float f2) {
        super.A0A(f, f2);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03)).A0W(f, f2, super.A00, super.A02);
    }

    @Override // p000X.InterfaceC44619Kzd
    public void A91(int i, int i2, int i3, int i4) {
        InterfaceC44622Kzg interfaceC44622Kzg;
        MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("brightness", Float.valueOf(i / 100.0f));
        linkedHashMapA10.put("contrast", Float.valueOf(i2 / 100.0f));
        linkedHashMapA10.put("saturation", Float.valueOf(i3 / 100.0f));
        linkedHashMapA10.put("temperature", Float.valueOf(i4 / 100.0f));
        AbstractC36439HSu.A19(multimediaEditorVirtualVideoPlayerView);
        JXQ jxq = multimediaEditorVirtualVideoPlayerView.A02;
        if (jxq == null || (interfaceC44622Kzg = jxq.A09) == null) {
            return;
        }
        interfaceC44622Kzg.DIE("color_adjustment_filter_id", linkedHashMapA10);
    }

    @Override // p000X.InterfaceC44619Kzd
    public void ABq() {
        AbstractC42001JtZ abstractC42001JtZ = this.A02;
        if (abstractC42001JtZ == null || abstractC42001JtZ.A02) {
            return;
        }
        abstractC42001JtZ.A0D();
    }

    @Override // p000X.InterfaceC44439Kwh
    public C40782JSb AlD() {
        return new C40782JSb((BetterTextView) AbstractC22353AkE.A0G((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03), R.id._name_removed__res_0x7f0b15f9));
    }

    @Override // p000X.InterfaceC44619Kzd
    public AbstractC42001JtZ Avn() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44619Kzd
    public C2D2 B5M() {
        return null;
    }

    @Override // p000X.InterfaceC44619Kzd
    public Uri BME() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44619Kzd
    public /* bridge */ /* synthetic */ View BNo() {
        return (MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03);
    }

    @Override // p000X.InterfaceC44619Kzd
    public void BSR() {
        A00();
    }

    @Override // p000X.InterfaceC44619Kzd
    public boolean BVv() {
        return true;
    }

    @Override // p000X.InterfaceC44619Kzd
    public boolean BbF() {
        return this.A03.A06();
    }

    @Override // p000X.InterfaceC44619Kzd
    public void Bx8() {
    }

    @Override // p000X.InterfaceC44439Kwh
    public void CVT(MessengerIgluFilter messengerIgluFilter, MessengerIgluFilter messengerIgluFilter2, float f) {
        C24750yX.A0I(messengerIgluFilter, messengerIgluFilter2);
        ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03)).A0Z(messengerIgluFilter, messengerIgluFilter2, f);
    }

    @Override // p000X.InterfaceC44619Kzd
    public void D1H(JVN jvn) {
        C24750yX.A0G(jvn, 0);
        this.A06 = jvn;
    }

    @Override // p000X.InterfaceC44619Kzd
    public void D29(JNJ jnj) {
    }

    @Override // p000X.InterfaceC44619Kzd
    public void D2A(View.OnLayoutChangeListener onLayoutChangeListener) {
    }

    @Override // p000X.InterfaceC44619Kzd
    public void D79() {
    }

    @Override // p000X.InterfaceC44619Kzd
    public void DA7(Bitmap bitmap, J6F j6f) {
    }

    @Override // p000X.InterfaceC44619Kzd
    public void DA8(Uri uri, J6F j6f) {
        Integer numValueOf;
        Integer numValueOf2;
        Pair pairA0e;
        boolean zA0Q = C24750yX.A0Q(0, uri, j6f);
        this.A03.A04();
        AbstractC36439HSu.A1R(this);
        this.A00 = uri;
        this.A07 = j6f;
        String path = uri.getPath();
        if (path != null) {
            try {
                C54098Qox c54098Qox = new C54098Qox(path);
                int iA0V = c54098Qox.A0V("Orientation", zA0Q ? 1 : 0);
                int iA0V2 = c54098Qox.A0V("ImageWidth", 0);
                int iA0V3 = c54098Qox.A0V("ImageLength", 0);
                if (iA0V2 <= 0 || iA0V3 <= 0) {
                    pairA0e = C2CG.A02(uri);
                    if (pairA0e == null) {
                        return;
                    }
                } else {
                    if (iA0V == 6 || iA0V == 8) {
                        numValueOf = Integer.valueOf(iA0V3);
                        numValueOf2 = Integer.valueOf(iA0V2);
                    } else {
                        numValueOf = Integer.valueOf(iA0V2);
                        numValueOf2 = Integer.valueOf(iA0V3);
                    }
                    pairA0e = AbstractC36435HSq.A0e(numValueOf, numValueOf2);
                }
                RectF rectF = C41890JrB.A0D;
                Object obj = pairA0e.first;
                C24750yX.A0B(obj);
                int iA01 = AnonymousClass001.A01(obj);
                Object obj2 = pairA0e.second;
                C24750yX.A0B(obj2);
                C41890JrB c41890JrB = new C41890JrB(iA01, AnonymousClass001.A01(obj2), ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03)).getWidth(), ((MultimediaEditorVirtualVideoPlayerView) AbstractC93744aC.A09(this.A03)).getHeight());
                this.A01 = c41890JrB;
                if (c41890JrB.A0C <= 0 || c41890JrB.A0B <= 0 || c41890JrB.A09 <= 0 || c41890JrB.A08 <= 0) {
                    return;
                }
                A01(this);
            } catch (IOException unused) {
            }
        }
    }

    @Override // p000X.InterfaceC44619Kzd
    public void DA9(C2D2 c2d2, J6F j6f) {
    }

    @Override // p000X.InterfaceC44619Kzd
    public void DGR() {
        AbstractC42001JtZ abstractC42001JtZ = this.A02;
        if (abstractC42001JtZ == null || !abstractC42001JtZ.A02) {
            return;
        }
        abstractC42001JtZ.A0G();
    }

    @Override // p000X.InterfaceC44619Kzd
    public void destroy() {
        A00();
    }
}
