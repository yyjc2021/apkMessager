package p000X;

import android.R;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.media.editing.photo.image.MultimediaEditorDraweeView;
import com.facebook.messaging.media.editing.photo.image.MultimediaEditorPhotoImageViewer;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropDraweeView;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultItemView;
import com.facebook.video.plugins.XappCoverImagePlugin;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.SoftReference;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/* renamed from: X.HTb */
/* loaded from: classes8.dex */
public class C36444HTb implements InterfaceC44586Kz6 {
    public static final InterfaceC44586Kz6 A00 = new C36444HTb();

    @Override // p000X.InterfaceC44586Kz6
    public void C4d(String str, Throwable th) {
        InterfaceC36391HQq interfaceC36391HQq;
        if (this instanceof C37861Hz0) {
            C37861Hz0 c37861Hz0 = (C37861Hz0) this;
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c37861Hz0.A00);
            XappCoverImagePlugin xappCoverImagePlugin = c37861Hz0.A01;
            ((C188728ux) C273418w.A0D(xappCoverImagePlugin.A02)).A01(fbUserSessionA0M, C18P.A06(xappCoverImagePlugin.A01));
            return;
        }
        if (this instanceof C37863HzA) {
            K4Y k4y = ((C37863HzA) this).A00;
            k4y.A0G.A04();
            k4y.A07.setVisibility(4);
            return;
        }
        if (this instanceof C37868HzG) {
            C37868HzG c37868HzG = (C37868HzG) this;
            switch (c37868HzG.f2235$t) {
                case 0:
                    AbstractC37944I1o abstractC37944I1o = (AbstractC37944I1o) c37868HzG.A00;
                    CallerContext callerContext = AbstractC37944I1o.A02;
                    abstractC37944I1o.A00.softReport(AbstractC37944I1o.__redex_internal_original_name, th);
                    return;
                case 1:
                    EI3 ei3 = (EI3) c37868HzG.A00;
                    CallerContext callerContext2 = EI3.A0B;
                    interfaceC36391HQq = ei3.A05;
                    break;
                default:
                    ((ContentSearchResultItemView) c37868HzG.A01).A06.A04();
                    return;
            }
        } else {
            if (!(this instanceof HzD)) {
                if (this instanceof C37860Hyz) {
                    C37860Hyz c37860Hyz = (C37860Hyz) this;
                    switch (c37860Hyz.f2232$t) {
                        case 1:
                            InterfaceC878547h interfaceC878547h = ((C32729FaE) c37860Hyz.A00).A03;
                            if (interfaceC878547h != null) {
                                interfaceC878547h.onFailure(th);
                                break;
                            }
                            break;
                        case 2:
                            ((C2JG) c37860Hyz.A00).A03(CJG.A03);
                            break;
                        case 3:
                        case 4:
                            C24750yX.A0G(th, 1);
                            ((AbstractC36494HVn) c37860Hyz.A00).onFailure(th);
                            break;
                    }
                    return;
                }
                return;
            }
            HzD hzD = (HzD) this;
            switch (hzD.f2234$t) {
                case 1:
                    InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) hzD.A00;
                    if (interfaceC44586Kz6 != null) {
                        interfaceC44586Kz6.C4d(str, th);
                        return;
                    }
                    return;
                case 2:
                default:
                    return;
                case 3:
                    interfaceC36391HQq = ((F1R) hzD.A00).A0C;
                    break;
            }
        }
        interfaceC36391HQq.Bxx(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0269 A[ADDED_TO_REGION, ORIG_RETURN, REMOVE, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x053c  */
    @Override // p000X.InterfaceC44586Kz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C5i(Animatable animatable, Object obj, String str) {
        InterfaceC878547h interfaceC878547h;
        MediaResource mediaResource;
        InterfaceC84623wX interfaceC84623wX;
        MediaResource mediaResource2;
        InterfaceC44606KzQ interfaceC44606KzQ;
        Bitmap bitmapA00;
        int systemWindowInsetBottom;
        WindowInsets rootWindowInsets;
        ImageAttachmentData imageAttachmentData;
        View view;
        int i;
        if (this instanceof C37867HzF) {
            C37867HzF c37867HzF = (C37867HzF) this;
            C4LF c4lf = (C4LF) obj;
            if (animatable != 0) {
                C6Hx c6Hx = c37867HzF.A01;
                CallerContext callerContext = C6Hx.A0A;
                if (c6Hx.A04 != null && Objects.equal(c6Hx.A07, c37867HzF.A00)) {
                    JFQ.A00(animatable, true);
                }
            }
            if (c4lf != null) {
                C6Hx.A02(c37867HzF.A01, c4lf.getWidth(), c4lf.getHeight());
                return;
            }
            return;
        }
        if (this instanceof HzD) {
            HzD hzD = (HzD) this;
            switch (hzD.f2234$t) {
                case 0:
                    if (obj != null) {
                        if (animatable != 0) {
                            animatable.start();
                        }
                        J6V j6v = (J6V) hzD.A00;
                        j6v.A0A.A00.A04.A00();
                        view = j6v.A01;
                        i = 8;
                        break;
                    } else {
                        return;
                    }
                case 1:
                    InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) hzD.A00;
                    if (interfaceC44586Kz6 != null) {
                        interfaceC44586Kz6.C5i(animatable, obj, str);
                        return;
                    }
                    return;
                case 2:
                    IZS izs = (IZS) hzD.A00;
                    CallerContext callerContext2 = IZS.A09;
                    view = izs.A01;
                    if (view != null) {
                        i = 4;
                        break;
                    } else {
                        return;
                    }
                case 3:
                    C4LF c4lf2 = (C4LF) obj;
                    F1R f1r = (F1R) hzD.A00;
                    f1r.A0B.Cxe(-16777216);
                    f1r.A02 = animatable;
                    f1r.A0C.By3();
                    if (c4lf2 == null || (imageAttachmentData = f1r.A08) == null) {
                        return;
                    }
                    String str2 = imageAttachmentData.A0C;
                    if (str2 == null) {
                        str2 = "";
                    }
                    Preconditions.checkNotNull(f1r.A05);
                    f1r.A05.post(new RunnableC36082HDy(hzD, c4lf2, str2));
                    return;
                default:
                    C4LF c4lf3 = (C4LF) obj;
                    if (c4lf3 != null) {
                        LTZ ltz = (LTZ) hzD.A00;
                        CallerContext callerContext3 = LTZ.A0N;
                        ltz.A01.setVisibility(8);
                        ltz.A00.setVisibility(0);
                        int width = c4lf3.getWidth();
                        int height = c4lf3.getHeight();
                        DisplayMetrics displayMetricsA08 = C18O.A08(ltz.requireContext());
                        int i2 = displayMetricsA08.widthPixels;
                        if (AbstractC22358AkJ.A04(ltz.requireContext()) == 2) {
                            i2 = displayMetricsA08.heightPixels;
                        }
                        float f = width;
                        float f2 = i2 / f;
                        if (f2 > 2.0f) {
                            i2 = (int) (f * 2.0f);
                            f2 = 2.0f;
                        }
                        ltz.A00.setMinimumWidth(i2);
                        ltz.A00.setMinimumHeight((int) (height * f2));
                        return;
                    }
                    return;
            }
            view.setVisibility(i);
            return;
        }
        if (this instanceof C37864HzB) {
            JMX jmx = ((C37864HzB) this).A00.A05;
            if (jmx != null) {
                CanvasOverlayCropViewFragment canvasOverlayCropViewFragment = jmx.A00;
                CallerContext callerContext4 = CanvasOverlayCropViewFragment.A0J;
                canvasOverlayCropViewFragment.A05.setVisibility(0);
                canvasOverlayCropViewFragment.A02 = AbstractC40416JDl.A00(canvasOverlayCropViewFragment.A0B);
                if (canvasOverlayCropViewFragment.A1J() != null) {
                    Window window = canvasOverlayCropViewFragment.A1J().getWindow();
                    if (window == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
                        return;
                    }
                    systemWindowInsetBottom = rootWindowInsets.getSystemWindowInsetBottom() + rootWindowInsets.getSystemWindowInsetTop();
                    Rect rectA0Y = AbstractC36435HSq.A0Y();
                    window.getDecorView().getWindowVisibleDisplayFrame(rectA0Y);
                    int i3 = rectA0Y.top;
                    View viewFindViewById = window.findViewById(R.id.content);
                    if (viewFindViewById == null) {
                        return;
                    }
                    int iA0D = AbstractC36435HSq.A0D(viewFindViewById.getTop(), i3);
                    HTD htd = new HTD(canvasOverlayCropViewFragment.getContext().getApplicationContext());
                    if ((window.getAttributes().flags & 1024) != 0) {
                        systemWindowInsetBottom += iA0D;
                    } else if (htd.A03() != rectA0Y.height()) {
                        systemWindowInsetBottom -= iA0D;
                    }
                } else {
                    systemWindowInsetBottom = 0;
                }
                if (canvasOverlayCropViewFragment.A02 != null) {
                    CanvasOverlayCropDraweeView canvasOverlayCropDraweeView = canvasOverlayCropViewFragment.A0B;
                    FbUserSession fbUserSession = canvasOverlayCropViewFragment.A09;
                    AnonymousClass066.A00(fbUserSession);
                    canvasOverlayCropDraweeView.A00(canvasOverlayCropViewFragment.A02, fbUserSession, systemWindowInsetBottom);
                }
                Rect rect = canvasOverlayCropViewFragment.A03;
                if (rect == null || canvasOverlayCropViewFragment.A0E.equals(rect)) {
                    C40758JRd c40758JRd = canvasOverlayCropViewFragment.A0D;
                    if (c40758JRd != null) {
                        CanvasOverlayCropDraweeView canvasOverlayCropDraweeView2 = canvasOverlayCropViewFragment.A0B;
                        int i4 = canvasOverlayCropDraweeView2.A03;
                        int i5 = c40758JRd.A01;
                        int i6 = c40758JRd.A00;
                        int iMin = Math.min(canvasOverlayCropDraweeView2.A02, (i4 / i5) * i6);
                        int i7 = (iMin / i6) * i5;
                        int i8 = (int) canvasOverlayCropDraweeView2.A00;
                        int i9 = (int) canvasOverlayCropDraweeView2.A01;
                        canvasOverlayCropViewFragment.A0C.A06(AbstractC36435HSq.A0Z(i8, i9, i7 + i8, i9 + iMin), canvasOverlayCropViewFragment.A01);
                    }
                } else {
                    canvasOverlayCropViewFragment.A0C.A06(canvasOverlayCropViewFragment.A03, canvasOverlayCropViewFragment.A01);
                }
                if (canvasOverlayCropViewFragment.A0C.getVisibility() == 8) {
                    canvasOverlayCropViewFragment.A0C.setVisibility(0);
                    canvasOverlayCropViewFragment.A06.setVisibility(canvasOverlayCropViewFragment.A0D != null ? 4 : 0);
                    canvasOverlayCropViewFragment.A08.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof C37868HzG) {
            C37868HzG c37868HzG = (C37868HzG) this;
            switch (c37868HzG.f2235$t) {
                case 0:
                    ((MenuItemC42184Jz3) c37868HzG.A00).A03((Drawable) c37868HzG.A01);
                    break;
                case 1:
                    EI3 ei3 = (EI3) c37868HzG.A00;
                    CallerContext callerContext5 = EI3.A0B;
                    ImageView imageView = (ImageView) ei3.A07.A01();
                    C24750yX.A0G(imageView, 0);
                    Drawable drawable = imageView.getDrawable();
                    if (drawable instanceof C111585Lb) {
                        C2D2 c2d2 = ((C111585Lb) drawable).A02;
                        if (C2D2.A06(c2d2)) {
                            C4LQ c4lq = (C4LQ) c2d2.A09();
                            bitmapA00 = c4lq instanceof C2D5 ? ((C2D5) c4lq).A04 : FbDraweeView.A00(imageView.getDrawable());
                        }
                    } else if (drawable instanceof C37127Hiy) {
                        AbstractC40272J7r abstractC40272J7r = ((C37127Hiy) drawable).A0L.A05;
                        bitmapA00 = abstractC40272J7r instanceof C37951I1v ? ((C37951I1v) abstractC40272J7r).A02 : null;
                    }
                    ListenableFuture listenableFuture = ei3.A01;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                        ei3.A01 = null;
                    }
                    if (bitmapA00 != null) {
                        ListenableFuture listenableFutureA00 = Kb3.A00(ei3.A08, ei3, bitmapA00, 9);
                        ei3.A01 = listenableFutureA00;
                        C1E6.A0E(KJX.A01(ei3, 12), listenableFutureA00, ei3.A09);
                    } else {
                        ei3.A04.Cxe(-1);
                    }
                    ei3.A00 = animatable;
                    ei3.A05.By3();
                    break;
                default:
                    if (animatable != 0) {
                        JFQ.A00(animatable, true);
                    }
                    C37529HsO.A00((C37529HsO) c37868HzG.A00);
                    ((ContentSearchResultItemView) c37868HzG.A01).A06.A03();
                    break;
            }
            return;
        }
        if (this instanceof C37863HzA) {
            K4Y k4y = ((C37863HzA) this).A00;
            CallerContext callerContext6 = K4Y.A0Q;
            JQ1 jq1 = k4y.A0A;
            if (jq1 != null) {
                HtT htT = jq1.A01;
                List list = C44C.A0J;
                JMA jma = htT.A02;
                if (jma != null && (interfaceC44606KzQ = jma.A00.A0C) != null) {
                    interfaceC44606KzQ.C5f();
                }
            }
            FbUserSession fbUserSession2 = k4y.A04;
            if (k4y.A0M) {
                SoftReference softReference = k4y.A0I;
                if (softReference == null || softReference.get() == null || !(!((Bitmap) softReference.get()).isRecycled()) || ((mediaResource2 = k4y.A0F) != null && mediaResource2.A0R == C5VO.A0I)) {
                    interfaceC84623wX = InterfaceC84623wX.A05;
                    if (k4y.A06 != interfaceC84623wX) {
                        k4y.A07.setScaleType(interfaceC84623wX == InterfaceC84623wX.A01 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER);
                    }
                    k4y.A06 = interfaceC84623wX;
                    if (interfaceC84623wX == InterfaceC84623wX.A01) {
                        return;
                    }
                } else {
                    SoftReference softReference2 = k4y.A0I;
                    Preconditions.checkNotNull(softReference2);
                    Object obj2 = softReference2.get();
                    Preconditions.checkNotNull(obj2);
                    float height2 = ((Bitmap) obj2).getHeight();
                    Preconditions.checkNotNull(k4y.A0I.get());
                    BigDecimal bigDecimal = new BigDecimal(height2 / ((Bitmap) r0).getWidth());
                    RoundingMode roundingMode = RoundingMode.HALF_UP;
                    if (bigDecimal.setScale(2, roundingMode).floatValue() >= BigDecimal.valueOf(1.3333333730697632d).setScale(2, roundingMode).floatValue()) {
                        interfaceC84623wX = InterfaceC84623wX.A01;
                    }
                    if (k4y.A06 != interfaceC84623wX) {
                    }
                    k4y.A06 = interfaceC84623wX;
                    if (interfaceC84623wX == InterfaceC84623wX.A01) {
                    }
                }
            }
            if (!k4y.A0N || (mediaResource = k4y.A0F) == null) {
                return;
            }
            if (mediaResource.A0R != C5VO.A0G && !C81463qK.A01(fbUserSession2)) {
                k4y.A0P = null;
                AbstractC165617oR.A11(k4y.A07, 251658240);
                return;
            }
            SoftReference softReference3 = k4y.A0I;
            if (softReference3 == null || softReference3.get() == null || !(!((Bitmap) softReference3.get()).isRecycled())) {
                return;
            }
            try {
                C4KU c4ku = k4y.A08;
                SoftReference softReference4 = k4y.A0I;
                Preconditions.checkNotNull(softReference4);
                Object obj3 = softReference4.get();
                Preconditions.checkNotNull(obj3);
                C2D2 c2d2A01 = C4KU.A01((Bitmap) obj3, c4ku);
                k4y.A0J.add(c2d2A01.toString());
                ((C41747Jms) k4y.A0K.get()).A04(c2d2A01, new K9A(fbUserSession2, c2d2A01, k4y), c2d2A01.toString(), -8355712, false);
                return;
            } catch (AbstractC43269Kby | IllegalArgumentException | OutOfMemoryError unused) {
                return;
            }
        }
        if (this instanceof C37860Hyz) {
            C37860Hyz c37860Hyz = (C37860Hyz) this;
            switch (c37860Hyz.f2232$t) {
                case 0:
                    C41681s6 c41681s6 = (C41681s6) c37860Hyz.A00;
                    if (c41681s6.A02 != null) {
                        c41681s6.A0S(AbstractC165627oS.A0W(false, 0), AbstractC22351AkC.A00(774));
                        break;
                    }
                    break;
                case 1:
                    if (animatable instanceof C111655Li) {
                        Object obj4 = ((C111655Li) animatable).A00;
                        if ((obj4 instanceof InterfaceC76573fZ) && (interfaceC878547h = ((C32729FaE) c37860Hyz.A00).A03) != null) {
                            interfaceC878547h.Bp1((InterfaceC76573fZ) obj4);
                            break;
                        }
                    }
                    break;
                case 3:
                case 4:
                    if (animatable instanceof C111655Li) {
                        Object obj5 = ((C111655Li) animatable).A00;
                        if (obj5 instanceof InterfaceC76573fZ) {
                            ((AbstractC36494HVn) c37860Hyz.A00).Bp1((InterfaceC76573fZ) obj5);
                            break;
                        }
                    }
                    break;
                case 5:
                    C37874HzO c37874HzO = (C37874HzO) c37860Hyz.A00;
                    c37874HzO.hashCode();
                    AbstractC41917Jrh abstractC41917Jrh = c37874HzO.A04;
                    if (!abstractC41917Jrh.A09 && c37874HzO.A08) {
                        abstractC41917Jrh.A09 = true;
                        C37874HzO.A01(c37874HzO);
                        break;
                    }
                    break;
            }
            return;
        }
        if (this instanceof C37858Hyx) {
            C37858Hyx c37858Hyx = (C37858Hyx) this;
            c37858Hyx.A04.get();
            c37858Hyx.A03.get();
            return;
        }
        if (this instanceof C37861Hz0) {
            C37861Hz0 c37861Hz0 = (C37861Hz0) this;
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c37861Hz0.A00);
            XappCoverImagePlugin xappCoverImagePlugin = c37861Hz0.A01;
            ((C188728ux) C273418w.A0D(xappCoverImagePlugin.A02)).A02(fbUserSessionA0M, C18P.A06(xappCoverImagePlugin.A01));
            return;
        }
        if (this instanceof Hz1) {
            Hz1 hz1 = (Hz1) this;
            C4LF c4lf4 = (C4LF) obj;
            if (!hz1.A02 || c4lf4 == null) {
                return;
            }
            Drawable drawable2 = (Drawable) hz1.A01.A03;
            Rect bounds = drawable2.getBounds();
            int i10 = hz1.A00;
            if (i10 == -1) {
                if (bounds.width() == c4lf4.getWidth() && bounds.height() == c4lf4.getHeight()) {
                    return;
                }
                drawable2.setBounds(0, 0, c4lf4.getWidth(), c4lf4.getHeight());
                return;
            }
            int height3 = (int) ((i10 / c4lf4.getHeight()) * c4lf4.getWidth());
            if (bounds.width() == height3 && bounds.height() == i10) {
                return;
            }
            drawable2.setBounds(0, 0, height3, i10);
            return;
        }
        if (this instanceof C37865HzC) {
            C37865HzC c37865HzC = (C37865HzC) this;
            if (animatable != 0) {
                JFQ.A00(animatable, c37865HzC.A00);
                return;
            }
            return;
        }
        if (this instanceof C37866HzE) {
            MultimediaEditorDraweeView multimediaEditorDraweeView = ((C37866HzE) this).A01;
            multimediaEditorDraweeView.requestLayout();
            C40623JLr c40623JLr = multimediaEditorDraweeView.A02;
            if (c40623JLr != null) {
                MultimediaEditorPhotoImageViewer multimediaEditorPhotoImageViewer = c40623JLr.A00;
                CallerContext callerContext7 = MultimediaEditorPhotoImageViewer.A0C;
                ((GDL) C273418w.A0D(multimediaEditorPhotoImageViewer.A02)).A00();
                JNJ jnj = multimediaEditorPhotoImageViewer.A05;
                if (jnj != null) {
                    KD9 kd9 = jnj.A00;
                    Integer num = KD9.A0c;
                    kd9.A0K.A00(null);
                    return;
                }
                return;
            }
            return;
        }
        if (!(this instanceof Hz9)) {
            if (this instanceof C37857Hyw) {
                C37857Hyw c37857Hyw = (C37857Hyw) this;
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC44083Kqo interfaceC44083Kqo = c37857Hyw.A01;
                if (interfaceC44083Kqo != null) {
                    C37126Hix c37126Hix = (C37126Hix) interfaceC44083Kqo;
                    c37126Hix.A07 = jCurrentTimeMillis - c37857Hyw.A00;
                    c37126Hix.invalidateSelf();
                    return;
                }
                return;
            }
            if (this instanceof C37859Hyy) {
                switch (((C37859Hyy) this).f2231$t) {
                    case 1:
                        if (animatable instanceof C111655Li) {
                            Object obj6 = ((C111655Li) animatable).A00;
                            if (obj6 instanceof InterfaceC76573fZ) {
                                ((InterfaceC76573fZ) obj6).CqC().ChI();
                                break;
                            }
                        }
                        break;
                }
                return;
            }
            return;
        }
        switch (((Hz9) this).f2233$t) {
            case 0:
            case 2:
            case 3:
            case 4:
                break;
            case 1:
                if (obj == null) {
                    return;
                }
                break;
            default:
                return;
        }
        if (animatable != 0) {
            animatable.start();
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public void C9t(String str, Throwable th) {
        if (this instanceof HzD) {
            HzD hzD = (HzD) this;
            switch (hzD.f2234$t) {
                case 1:
                    InterfaceC44586Kz6 interfaceC44586Kz6 = (InterfaceC44586Kz6) hzD.A00;
                    if (interfaceC44586Kz6 != null) {
                        interfaceC44586Kz6.C9t(str, th);
                        break;
                    }
                    break;
                case 2:
                    IZS izs = (IZS) hzD.A00;
                    CallerContext callerContext = IZS.A09;
                    izs.A08 = false;
                    break;
            }
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public void C9v(String str, Object obj) {
        InterfaceC44586Kz6 interfaceC44586Kz6;
        if (this instanceof HzD) {
            HzD hzD = (HzD) this;
            if (1 - hzD.f2234$t != 0 || (interfaceC44586Kz6 = (InterfaceC44586Kz6) hzD.A00) == null) {
                return;
            }
            interfaceC44586Kz6.C9v(str, obj);
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public void COm(String str) {
        InterfaceC44586Kz6 interfaceC44586Kz6;
        if (this instanceof HzD) {
            HzD hzD = (HzD) this;
            if (1 - hzD.f2234$t != 0 || (interfaceC44586Kz6 = (InterfaceC44586Kz6) hzD.A00) == null) {
                return;
            }
            interfaceC44586Kz6.COm(str);
            return;
        }
        if (this instanceof C37860Hyz) {
            C37860Hyz c37860Hyz = (C37860Hyz) this;
            if (5 - c37860Hyz.f2232$t == 0) {
                C37874HzO c37874HzO = (C37874HzO) c37860Hyz.A00;
                c37874HzO.hashCode();
                AbstractC41917Jrh abstractC41917Jrh = c37874HzO.A04;
                abstractC41917Jrh.A09 = false;
                abstractC41917Jrh.A02();
            }
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public void CXT(String str, Object obj) {
        InterfaceC44586Kz6 interfaceC44586Kz6;
        if (!(this instanceof HzD)) {
            if (this instanceof C37857Hyw) {
                ((C37857Hyw) this).A00 = System.currentTimeMillis();
            }
        } else {
            HzD hzD = (HzD) this;
            if (1 - hzD.f2234$t != 0 || (interfaceC44586Kz6 = (InterfaceC44586Kz6) hzD.A00) == null) {
                return;
            }
            interfaceC44586Kz6.CXT(str, obj);
        }
    }
}
