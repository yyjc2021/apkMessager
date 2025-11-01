package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.notify.JoinRequestNotification;
import com.facebook.messaging.photos.editing.layer.Layer;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hyi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37843Hyi extends C4JS {
    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        if (AbstractC36438HSt.A1Y(c4ag)) {
            C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
            try {
                A05((c2d2A0p == null || !(c2d2A0p.A09() instanceof C2D5)) ? null : ECJ.A05(c2d2A0p));
            } finally {
                C2D2.A04(c2d2A0p);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Bitmap bitmap) throws Throwable {
        C4AG c4ag;
        Rect rectA0Y;
        C5VN c5vn;
        AbstractC62992t9 abstractC62992t9;
        Object bitmapDrawable;
        Bitmap bitmapA02;
        C2D2 c2d2A07;
        Layer layer;
        AbstractC62992t9 abstractC62992t92;
        if (this instanceof IE8) {
            IE8 ie8 = (IE8) this;
            switch (ie8.f2241$t) {
                case 0:
                    GKW.A01(bitmap, (GKW) ie8.A00, (JoinRequestNotification) ie8.A01);
                    return;
                case 1:
                    abstractC62992t9 = (AbstractC62992t9) ie8.A00;
                    bitmapDrawable = new BitmapDrawable((Resources) ie8.A01, bitmap);
                    break;
                case 2:
                    if (bitmap != null && !bitmap.isRecycled()) {
                        Bitmap.Config config = bitmap.getConfig();
                        C24750yX.A0F(config);
                        Bitmap bitmapCopy = bitmap.copy(config, bitmap.isMutable());
                        abstractC62992t9 = (AbstractC62992t9) ie8.A00;
                        bitmapDrawable = new BitmapDrawable((Resources) ie8.A01, bitmapCopy);
                        break;
                    } else {
                        return;
                    }
                    break;
                default:
                    Boolean boolA0g = C18N.A0g();
                    if (bitmap == null) {
                        abstractC62992t92 = (AbstractC62992t9) ie8.A01;
                    } else if (C18N.A0B(C1CO.A08(), 36603369154550525L) != 0) {
                        int height = bitmap.getHeight() / 10;
                        int width = bitmap.getWidth() / 10;
                        for (int i = 0; i < bitmap.getHeight(); i += height) {
                            for (int i2 = 0; i2 < bitmap.getWidth(); i2 += width) {
                                if (bitmap.getPixel(i, i2) == 0) {
                                    abstractC62992t92 = (AbstractC62992t9) ie8.A01;
                                    boolA0g = AnonymousClass001.A0K();
                                }
                            }
                        }
                        abstractC62992t92 = (AbstractC62992t9) ie8.A01;
                    } else if (bitmap.hasAlpha()) {
                        abstractC62992t92 = (AbstractC62992t9) ie8.A01;
                        boolA0g = AnonymousClass001.A0K();
                    }
                    abstractC62992t92.set(boolA0g);
                    return;
            }
        } else if (this instanceof IEA) {
            IEA iea = (IEA) this;
            if (bitmap == null) {
                KD9 kd9 = iea.A03;
                Integer num = KD9.A0c;
                C273418w.A06(kd9.A0D).DBI(KD9.__redex_internal_original_name, "Null result trying to load gallery image");
                return;
            }
            KD9 kd92 = iea.A03;
            if (kd92.A06 == null) {
                return;
            }
            C4AG c4ag2 = kd92.A09;
            if (c4ag2 != null && c4ag2.isClosed()) {
                return;
            }
            C2D2 c2d2 = null;
            try {
                BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(kd92.A0B);
                FbUserSession fbUserSession = iea.A01;
                C2D2 c2d2A03 = bitmapUtil.A03(bitmap);
                if (c2d2A03 != null) {
                    try {
                        c2d2A07 = c2d2A03.A07();
                    } catch (Throwable th) {
                        th = th;
                        c2d2 = c2d2A03;
                        C2D2.A04(c2d2);
                        throw th;
                    }
                } else {
                    c2d2A07 = null;
                }
                C24750yX.A0K(c2d2A07, "null cannot be cast to non-null type com.facebook.common.references.CloseableReference<android.graphics.Bitmap?>");
                try {
                    KD9.A03(iea.A00, fbUserSession, c2d2A07, kd92, kd92.A0B(), kd92.A0P, kd92.A00);
                    C40821JTx c40821JTx = iea.A02;
                    if (c40821JTx != null) {
                        float f = c40821JTx.A00;
                        if (f > 0.0f) {
                            CanvasEditorView canvasEditorView = kd92.A0L;
                            if ((canvasEditorView.A0V() instanceof Layer) && (layer = (Layer) canvasEditorView.A0V()) != null) {
                                layer.A09(f);
                            }
                        }
                    }
                    JVW jvw = kd92.A0K;
                    int width2 = bitmap.getWidth();
                    int height2 = bitmap.getHeight();
                    C42349K4c c42349K4c = jvw.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                    C40903JXg c40903JXg = c42349K4c.A1C;
                    if (c40903JXg != null && C6HW.A07(c40903JXg.A01())) {
                        CanvasEditorView canvasEditorView2 = c42349K4c.A1J;
                        int width3 = canvasEditorView2.getWidth();
                        int height3 = canvasEditorView2.getHeight();
                        float f2 = height2;
                        float f3 = height3 / f2;
                        float f4 = width2;
                        float f5 = width3 / f4;
                        if (f3 < f5) {
                            width3 = (int) (f4 * f3);
                        } else {
                            height3 = (int) (f2 * f5);
                        }
                        if (canvasEditorView2.A0V() != null) {
                            AbstractC36478HUu.A00(canvasEditorView2.A0V().BNo(), width3, height3);
                            C38792Ia7 c38792Ia7 = c42349K4c.A11.A0o.A0U;
                            if (c38792Ia7 != null) {
                                AbstractC36478HUu.A00(c38792Ia7.A05, width3, height3);
                            }
                        }
                    }
                    C2D2.A04(c2d2A07);
                    C273418w.A0G(kd92.A0E);
                    C6HV c6hvA01 = kd92.A0J.A01();
                    C24750yX.A0G(c6hvA01, 0);
                    if (c6hvA01 == C6HV.A0C || c6hvA01 == C6HV.A0f) {
                        jvw.A00(null);
                    } else {
                        c2d2A07 = c2d2A03 != null ? c2d2A03.A07() : ((BitmapUtil) C273418w.A0D(kd92.A0B)).A03(bitmap);
                        C24750yX.A0K(c2d2A07, "null cannot be cast to non-null type com.facebook.common.references.CloseableReference<android.graphics.Bitmap?>");
                        jvw.A00(c2d2A07);
                        C2D2.A04(c2d2A07);
                    }
                    int[] iArr = kd92.A0a;
                    if (iArr != null) {
                        KD9.A07(kd92, iArr);
                    } else {
                        C2D2 c2d2A072 = c2d2A03.A07();
                        try {
                            KD9.A05(fbUserSession, c2d2A072, c40821JTx, kd92);
                            C2D2.A04(c2d2A072);
                        } catch (Throwable th2) {
                            C2D2.A04(c2d2A072);
                            throw th2;
                        }
                    }
                    C2D2.A04(c2d2A03);
                    return;
                } catch (Throwable th3) {
                    C2D2.A04(c2d2A07);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (this instanceof IE7) {
                InterfaceC89104Dm interfaceC89104Dm = ((IE7) this).A01;
                if (bitmap != null) {
                    float fMax = Math.max(bitmap.getWidth(), bitmap.getHeight()) / r0.A00;
                    if (fMax < 1.0f) {
                        fMax = 1.0f;
                    }
                    float fCeil = (float) Math.ceil(fMax);
                    if (fCeil > 1.0f) {
                        fCeil = 1.0f;
                    }
                    bitmapA02 = AbstractC36441HSw.A02(bitmap, fCeil);
                    C24750yX.A0C(bitmapA02);
                } else {
                    bitmapA02 = null;
                }
                interfaceC89104Dm.resumeWith(bitmapA02);
                return;
            }
            if (!(this instanceof IEB)) {
                if (this instanceof IE5) {
                    IE5 ie5 = (IE5) this;
                    if (bitmap != null) {
                        ie5.A00.set(bitmap);
                        return;
                    }
                    return;
                }
                if (this instanceof IE9) {
                    IE9 ie9 = (IE9) this;
                    if (ie9.f2242$t != 0) {
                        C38794Ia9 c38794Ia9 = (C38794Ia9) ie9.A00;
                        HZS hzsA00 = c38794Ia9.A05.A00(bitmap, ((C2CD) ie9.A01).A05.toString());
                        int i3 = -16777216;
                        if (hzsA00 != null) {
                            C41791Jne c41791Jne = (C41791Jne) hzsA00.A04.get(HZT.A08);
                            if (c41791Jne != null) {
                                i3 = c41791Jne.A05;
                            }
                        }
                        c38794Ia9.A03.A06(new RunnableC43021KUv(ie9, i3));
                        return;
                    }
                    if (bitmap != null) {
                        EOM eom = (EOM) ie9.A01;
                        List list = eom.A08;
                        list.add(bitmap);
                        if (list.size() != ((List) ie9.A00).size() || eom.A0A) {
                            return;
                        }
                        List list2 = eom.A08;
                        C24750yX.A0B(list2);
                        if (list2.isEmpty()) {
                            return;
                        }
                        eom.A0A = true;
                        eom.postInvalidateOnAnimation();
                        eom.A02 = SystemClock.elapsedRealtime();
                        return;
                    }
                    return;
                }
                IE6 ie6 = (IE6) this;
                switch (ie6.f2240$t) {
                    case 0:
                        C38272IEf c38272IEf = (C38272IEf) ie6.A00;
                        if (bitmap == null) {
                            C38272IEf.A03(c38272IEf);
                            return;
                        }
                        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
                        Matrix matrixA0T = AbstractC36435HSq.A0T();
                        int i4 = c38272IEf.A0A;
                        float f6 = i4;
                        float f7 = f6 / iMin;
                        matrixA0T.setScale(f7, f7);
                        C2D2 c2d2A00 = C4KU.A00(bitmap, matrixA0T, (C4KU) C273418w.A0D(c38272IEf.A0C), (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin, true);
                        C37093HiQ c37093HiQ = new C37093HiQ(c38272IEf.A0B.getResources(), AbstractC22353AkE.A0D(c2d2A00));
                        c37093HiQ.A01(f6 / 2.0f);
                        c37093HiQ.setBounds(0, 0, i4, i4);
                        c38272IEf.A01 = c37093HiQ;
                        c38272IEf.A02 = c2d2A00;
                        C38272IEf.A04(c38272IEf, 2);
                        return;
                    case 1:
                        KD9 kd93 = (KD9) ie6.A00;
                        if (bitmap == null) {
                            Integer num2 = KD9.A0c;
                            C273418w.A06(kd93.A0D).DBI(KD9.__redex_internal_original_name, "Null result trying to load gallery image");
                            return;
                        } else {
                            if (kd93.A06 == null || (c4ag = kd93.A09) == null || c4ag.isClosed()) {
                                return;
                            }
                            KD9.A01(bitmap, ImageView.ScaleType.FIT_CENTER, kd93.A08, kd93, kd93.A0N, kd93.A0P, kd93.A00);
                            return;
                        }
                    case 2:
                        if (bitmap != null) {
                            C37116Hin c37116Hin = (C37116Hin) ie6.A00;
                            C37069Hi2 c37069Hi2 = new C37069Hi2();
                            c37069Hi2.A00 = bitmap;
                            Paint paintA0V = AbstractC36435HSq.A0V(7);
                            c37069Hi2.A01 = paintA0V;
                            c37069Hi2.A02 = AbstractC36435HSq.A0a();
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            paintA0V.setShader(new BitmapShader(bitmap, tileMode, tileMode));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            CallerContext callerContext2 = C37116Hin.A05;
                            c37116Hin.A01 = c37069Hi2;
                            c37069Hi2.setCallback(c37116Hin);
                            Drawable drawable = c37116Hin.A01;
                            C24750yX.A0F(drawable);
                            drawable.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                            c37116Hin.invalidateSelf();
                            return;
                        }
                        return;
                    default:
                        AbstractC22352AkD.A1V(ie6.A00, bitmap);
                        return;
                }
            }
            IEB ieb = (IEB) this;
            if (bitmap == null) {
                abstractC62992t9 = ieb.A04;
                c5vn = ieb.A03;
            } else {
                if (ieb.A06) {
                    Canvas canvas = ieb.A00;
                    int width4 = canvas.getWidth();
                    int height4 = canvas.getHeight();
                    int width5 = bitmap.getWidth();
                    int height5 = bitmap.getHeight();
                    float f8 = width4 / height4;
                    float f9 = width5;
                    float f10 = height5;
                    float f11 = f9 / f10;
                    rectA0Y = AbstractC36435HSq.A0Y();
                    if (f8 > f11) {
                        int i5 = (int) (f9 / f8);
                        int i6 = (height5 - i5) / 2;
                        rectA0Y.set(0, i6, width5, i5 + i6);
                    } else {
                        int i7 = (int) (f10 * f8);
                        int i8 = (width5 - i7) / 2;
                        rectA0Y.set(i8, 0, i7 + i8, height5);
                    }
                } else {
                    rectA0Y = null;
                }
                c5vn = ieb.A03;
                Canvas canvas2 = ieb.A00;
                Rect rect = ieb.A01;
                ExifOrientation exifOrientation = ieb.A02;
                boolean z = ieb.A05;
                canvas2.save();
                int iMin2 = Math.min(canvas2.getWidth(), canvas2.getHeight());
                int iA00 = C0RE.A00(exifOrientation);
                if (z) {
                    iA00 = -iA00;
                }
                float f12 = iA00;
                float fA01 = AbstractC36435HSq.A01(iMin2);
                canvas2.rotate(f12, fA01, fA01);
                canvas2.drawBitmap(bitmap, rectA0Y, rect, AbstractC36435HSq.A0V(2));
                canvas2.restore();
                abstractC62992t9 = ieb.A04;
            }
            bitmapDrawable = c5vn.A06;
        }
        abstractC62992t9.set(bitmapDrawable);
    }
}
