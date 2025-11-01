package p000X;

import android.graphics.PointF;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;
import com.facebook.messaging.quicksnap.consumption.p060ui.util.MsgrQuicksnapSwipeDetectorOverlay;
import com.facebook.smartcapture.p109ui.PhotoRequirementsView;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.HkY */
/* loaded from: classes8.dex */
public final class C37216HkY extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: $t */
    public final int f2204$t;
    public final Object A00;

    @NeverInline
    public C37216HkY(Object obj, int i) {
        this.f2204$t = i;
        this.A00 = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        if (13 - this.f2204$t != 0) {
            return super.onContextClick(motionEvent);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.f2204$t) {
            case 1:
                QEH qeh = ((C51664OxH) this.A00).A05;
                if (qeh == null) {
                    return false;
                }
                motionEvent.getX();
                motionEvent.getY();
                C51678OxX c51678OxX = qeh.A00;
                if (!c51678OxX.A0R) {
                    return false;
                }
                c51678OxX.DER();
                return true;
            case 8:
                C24750yX.A0G(motionEvent, 0);
                AnonymousClass947 anonymousClass947 = (AnonymousClass947) this.A00;
                if (!anonymousClass947.A06()) {
                    return false;
                }
                View view = anonymousClass947.A03;
                if (view != null) {
                    view.performHapticFeedback(3);
                }
                anonymousClass947.A02(motionEvent);
                return true;
            case 12:
                C24750yX.A0G(motionEvent, 0);
                C39003Ieb c39003Ieb = (C39003Ieb) this.A00;
                ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = c39003Ieb.A03;
                if (zoomablePhotoMessageVitoView != null) {
                    if (zoomablePhotoMessageVitoView.A01.A04.A07() <= 1.0f) {
                        return true;
                    }
                    PointF pointFA0P = AbstractC36438HSt.A0P(motionEvent);
                    ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView2 = c39003Ieb.A03;
                    if (zoomablePhotoMessageVitoView2 != null) {
                        PointF pointFA08 = zoomablePhotoMessageVitoView2.A01.A04.A08(pointFA0P);
                        ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView3 = c39003Ieb.A03;
                        if (zoomablePhotoMessageVitoView3 != null) {
                            zoomablePhotoMessageVitoView3.A01.A04.A09(pointFA08, pointFA0P, 1.0f, 300L);
                            return true;
                        }
                    }
                }
                C24750yX.A0O("imageView");
                throw C0RU.createAndThrow();
            case 13:
                return true;
            case 14:
                C24750yX.A0G(motionEvent, 0);
                JYP jyp = (JYP) this.A00;
                jyp.A00 = motionEvent.getX();
                jyp.A01 = motionEvent.getY();
                jyp.A06 = 1;
                return true;
            case 15:
                return false;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.f2204$t) {
            case 5:
            case 6:
            case 9:
            case 11:
            case 13:
            case 15:
                return true;
            case 7:
            case 8:
            case 12:
            case 14:
            default:
                return super.onDown(motionEvent);
            case 10:
                ((J7W) this.A00).A04 = false;
                return false;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.f2204$t) {
            case 3:
                return motionEvent != null && motionEvent2 != null && JDV.A00(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY()) == C0RG.A00 && ((C40891JWu) this.A00).A00(motionEvent);
            case 7:
                C24750yX.A0G(motionEvent2, 1);
                if (motionEvent == null) {
                    return false;
                }
                float y = motionEvent2.getY() - motionEvent.getY();
                float x = motionEvent2.getX() - motionEvent.getX();
                float fAbs = Math.abs(f2);
                MsgrQuicksnapSwipeDetectorOverlay msgrQuicksnapSwipeDetectorOverlay = (MsgrQuicksnapSwipeDetectorOverlay) this.A00;
                if (fAbs <= msgrQuicksnapSwipeDetectorOverlay.A03 || Math.abs(y) <= Math.abs(x)) {
                    return false;
                }
                msgrQuicksnapSwipeDetectorOverlay.A01 = true;
                InterfaceC44526Ky8 interfaceC44526Ky8 = msgrQuicksnapSwipeDetectorOverlay.A00;
                if (f2 < 0.0f) {
                    if (interfaceC44526Ky8 == null) {
                        return true;
                    }
                    interfaceC44526Ky8.CYy();
                    return true;
                }
                if (interfaceC44526Ky8 == null) {
                    return true;
                }
                interfaceC44526Ky8.CYw();
                return true;
            case 13:
                C24750yX.A0G(motionEvent2, 1);
                float y2 = motionEvent2.getY() - (motionEvent != null ? motionEvent.getY() : 0.0f);
                if (Math.abs(y2) <= 100.0f || Math.abs(f2) <= 100.0f) {
                    return false;
                }
                if (y2 > 0.0f) {
                    PhotoRequirementsView photoRequirementsView = (PhotoRequirementsView) this.A00;
                    C37302Hmr c37302Hmr = photoRequirementsView.A01;
                    if (c37302Hmr != null) {
                        c37302Hmr.A00();
                        photoRequirementsView.A01 = null;
                    }
                    photoRequirementsView.A02 = false;
                }
            default:
                return super.onFling(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        switch (this.f2204$t) {
            case 2:
                HWK hwk = (HWK) this.A00;
                hwk.A07 = true;
                Preconditions.checkNotNull(hwk.A04);
                break;
            case 5:
            case 6:
            case 15:
                break;
            case 9:
                C24750yX.A0G(motionEvent, 0);
                super.onLongPress(motionEvent);
                DFQ dfq = (DFQ) this.A00;
                dfq.A02 = true;
                C27245CrJ c27245CrJ = dfq.A01;
                if (c27245CrJ != null) {
                    C27577Cxv c27577Cxv = c27245CrJ.A02;
                    FbUserSession fbUserSession = c27245CrJ.A01.A00;
                    C23923BRa c23923BRa = c27245CrJ.A00;
                    c27577Cxv.A00(fbUserSession, c23923BRa.A02.A02, c23923BRa.A03);
                    break;
                }
                break;
            case 10:
                J7W j7w = (J7W) this.A00;
                InterfaceC44108KrE interfaceC44108KrE = j7w.A02;
                if (interfaceC44108KrE != null) {
                    j7w.A04 = true;
                    if (j7w.A03) {
                        ((View) ((KEA) interfaceC44108KrE).A00).performLongClick();
                        break;
                    }
                }
                break;
            default:
                super.onLongPress(motionEvent);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00cb  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        JMO jmo;
        switch (this.f2204$t) {
            case 1:
                QEI qei = ((C51664OxH) this.A00).A06;
                if (qei == null) {
                    return false;
                }
                int iA0K = AbstractC36435HSq.A0K(motionEvent);
                int iA0L = AbstractC36435HSq.A0L(motionEvent);
                C51678OxX c51678OxX = qei.A00;
                QYE qyeA0B = c51678OxX.A0B();
                if (qyeA0B == null) {
                    return false;
                }
                float[] fArrA1Y = AbstractC36435HSq.A1Y();
                fArrA1Y[0] = iA0K;
                fArrA1Y[1] = iA0L;
                InterfaceC56033Ruf interfaceC56033Ruf = c51678OxX.A0i;
                interfaceC56033Ruf.Bi6(fArrA1Y);
                if (c51678OxX.A0U && (AnonymousClass001.A1U(qyeA0B.A02(QYE.A0a)) || AnonymousClass001.A1U(qyeA0B.A02(QYE.A0b)))) {
                    interfaceC56033Ruf.AV9((int) fArrA1Y[0], (int) fArrA1Y[1]);
                }
                return true;
            case 2:
            case 3:
            case 7:
            case 10:
            case 14:
            default:
                return super.onSingleTapConfirmed(motionEvent);
            case 4:
                C25139Br6 c25139Br6 = (C25139Br6) this.A00;
                InterfaceC44277Kty interfaceC44277Kty = c25139Br6.A08;
                if (interfaceC44277Kty != null) {
                    return interfaceC44277Kty.CUa(c25139Br6.A03);
                }
                return false;
            case 5:
                jmo = ((C37312HnF) this.A00).A06;
                if (jmo != null) {
                    MediaViewFragment mediaViewFragment = jmo.A00;
                    if (mediaViewFragment.A0U != null) {
                        C40995JaQ c40995JaQ = mediaViewFragment.A0I;
                        if (c40995JaQ != null) {
                            if (c40995JaQ.A09.A0J) {
                                MediaViewFragment.A0E(mediaViewFragment);
                                C40995JaQ c40995JaQ2 = mediaViewFragment.A0I;
                                if (c40995JaQ2 != null) {
                                    c40995JaQ2.A04();
                                    C27638Cz5 c27638Cz5 = mediaViewFragment.A0M;
                                    if (c27638Cz5 != null) {
                                        c27638Cz5.A02();
                                    }
                                    J7l j7l = mediaViewFragment.A0U;
                                    if (j7l != null) {
                                        j7l.A00(true);
                                    }
                                }
                            } else {
                                MediaViewFragment.A0I(mediaViewFragment);
                                C40995JaQ c40995JaQ3 = mediaViewFragment.A0I;
                                if (c40995JaQ3 != null) {
                                    c40995JaQ3.A06();
                                    C27638Cz5 c27638Cz52 = mediaViewFragment.A0M;
                                    if (c27638Cz52 != null) {
                                        c27638Cz52.A03();
                                    }
                                    J7l j7l2 = mediaViewFragment.A0U;
                                    if (j7l2 != null) {
                                        j7l2.A00(false);
                                    }
                                    MediaViewFragment.A0G(mediaViewFragment);
                                }
                            }
                        }
                        C24750yX.A0O("mediaViewPagerController");
                        throw C0RU.createAndThrow();
                    }
                }
                return true;
            case 6:
                C39100IgX c39100IgX = (C39100IgX) this.A00;
                CallerContext callerContext = C39100IgX.A0G;
                jmo = c39100IgX.A06;
                if (jmo != null) {
                }
                return true;
            case 8:
                C24750yX.A0G(motionEvent, 0);
                AnonymousClass947 anonymousClass947 = (AnonymousClass947) this.A00;
                if (anonymousClass947.A05) {
                    return false;
                }
                ReqContext reqContextA04 = C03H.A04("ReactionsTouchListener", ReqContextTypeResolver.resolveName("ui_components"));
                try {
                    anonymousClass947.A05(anonymousClass947.A03, motionEvent);
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    return true;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(reqContextA04, th);
                        throw th2;
                    }
                }
            case 9:
                C24750yX.A0G(motionEvent, 0);
                return super.onSingleTapConfirmed(motionEvent);
            case 11:
            case 13:
                return true;
            case 12:
                ((C190598yG) C273418w.A0D(((AbstractC39237Ik9) this.A00).A0H)).A05();
                return false;
            case 15:
                AbstractC40919JXw abstractC40919JXw = (AbstractC40919JXw) this.A00;
                View view = abstractC40919JXw.A00;
                if (view == null) {
                    return false;
                }
                abstractC40919JXw.A01(view);
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Object next;
        switch (this.f2204$t) {
            case 0:
                C24750yX.A0G(motionEvent, 0);
                C57207Sip c57207Sip = (C57207Sip) this.A00;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Iterator it = c57207Sip.A08.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C40148J2m) next).A00.contains((int) x, (int) y)) {
                        }
                    } else {
                        next = null;
                    }
                }
                C40148J2m c40148J2m = (C40148J2m) next;
                if (c40148J2m != null) {
                    c40148J2m.A01 = !c40148J2m.A01;
                }
                c57207Sip.A04 = SUD.A03;
                return true;
            case 7:
                MsgrQuicksnapSwipeDetectorOverlay msgrQuicksnapSwipeDetectorOverlay = (MsgrQuicksnapSwipeDetectorOverlay) this.A00;
                if (msgrQuicksnapSwipeDetectorOverlay.A01) {
                    return false;
                }
                InterfaceC44526Ky8 interfaceC44526Ky8 = msgrQuicksnapSwipeDetectorOverlay.A00;
                if (interfaceC44526Ky8 == null) {
                    return true;
                }
                interfaceC44526Ky8.CZC();
                return true;
            case 11:
                TextureViewSurfaceTextureListenerC51385OsA textureViewSurfaceTextureListenerC51385OsA = (TextureViewSurfaceTextureListenerC51385OsA) this.A00;
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (!textureViewSurfaceTextureListenerC51385OsA.A0D) {
                    return true;
                }
                InterfaceC56033Ruf interfaceC56033Ruf = textureViewSurfaceTextureListenerC51385OsA.A0Q;
                if (!interfaceC56033Ruf.isConnected()) {
                    return true;
                }
                float[] fArrA1Y = AbstractC36435HSq.A1Y();
                fArrA1Y[0] = x2;
                fArrA1Y[1] = y2;
                if (!interfaceC56033Ruf.Bi6(fArrA1Y)) {
                    Log.e(AbstractC50862Ofx.A00(147), "mapViewPointToDriverPoint called before initialiseViewToDriverMatrix");
                    return true;
                }
                int i = (int) fArrA1Y[0];
                int i2 = (int) fArrA1Y[1];
                if (textureViewSurfaceTextureListenerC51385OsA.A0G) {
                    interfaceC56033Ruf.DBa(new C51795P3a(textureViewSurfaceTextureListenerC51385OsA, 15), i, i2);
                }
                if (!textureViewSurfaceTextureListenerC51385OsA.A0F) {
                    return true;
                }
                interfaceC56033Ruf.AV9(i, i2);
                return true;
            case 13:
                return true;
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
