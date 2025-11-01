package com.facebook.messaging.montage.composer.capturebutton;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.cameracore.view.CameraPreviewFlashView;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC18590mV;
import p000X.AbstractC186918qp;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22624Aom;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC37789HxV;
import p000X.AbstractC40371JBo;
import p000X.AbstractC43441vY;
import p000X.AbstractC51679OxY;
import p000X.AbstractC56277RzT;
import p000X.AbstractC76793hO;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C113475Ty;
import p000X.C114775aW;
import p000X.C157857ak;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C22891AtO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C37214HkW;
import p000X.C39077Ifo;
import p000X.C39193IiO;
import p000X.C41624Jkf;
import p000X.C41793Jng;
import p000X.C41976Jt4;
import p000X.C42041JuR;
import p000X.C42349K4c;
import p000X.C51678OxX;
import p000X.C6HV;
import p000X.C6HW;
import p000X.C865641e;
import p000X.ECK;
import p000X.EnumC131556Ha;
import p000X.EnumC39851Ivw;
import p000X.IYw;
import p000X.InterfaceC164477mF;
import p000X.InterfaceC44442Kwk;
import p000X.InterfaceC44600KzK;
import p000X.InterfaceC56147Rwm;
import p000X.J3K;
import p000X.J5A;
import p000X.J6X;
import p000X.J7k;
import p000X.J8Q;
import p000X.JND;
import p000X.JNE;
import p000X.JNF;
import p000X.JNL;
import p000X.JQ9;
import p000X.JQA;
import p000X.JU6;
import p000X.JXU;
import p000X.JYW;
import p000X.K18;
import p000X.K49;
import p000X.K4C;
import p000X.KD2;
import p000X.N22;
import p000X.QYE;
import p000X.R7L;
import p000X.UAL;

/* loaded from: classes8.dex */
public final class CaptureButton extends View implements InterfaceC164477mF {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public long A04;
    public LinearGradient A05;
    public JQ9 A06;
    public JQA A07;
    public Integer A08;
    public Long A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public float A0F;
    public float A0G;
    public float A0H;
    public int A0I;
    public int A0J;
    public final Matrix A0K;
    public final Paint A0L;
    public final Paint A0M;
    public final RectF A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final AbstractC56277RzT A0S;
    public final Paint A0T;
    public final Paint A0U;
    public final Paint A0V;
    public final Paint A0W;
    public final GestureDetector A0X;
    public final C113475Ty A0Y;
    public static final float A0Z = AbstractC22624Aom.A00(5.92f);
    public static final float A0b = AbstractC22624Aom.A00(2.96f);
    public static final float A0a = AbstractC22624Aom.A00(5.92f);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptureButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0R = C273318u.A00(49282);
        C27791Ba.A00(context, 49494);
        this.A0O = C273518x.A00(114689);
        this.A0K = AbstractC36435HSq.A0T();
        this.A0N = AbstractC36435HSq.A0a();
        this.A0F = 1.0f;
        this.A00 = 1.0f;
        this.A0P = C273318u.A00(114871);
        this.A0Q = C273518x.A00(114877);
        this.A0D = true;
        this.A08 = C0RG.A00;
        this.A0S = new C39077Ifo(this, 2);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC43441vY.A0F, 0, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        this.A0G = A0Z;
        this.A0H = A0a;
        try {
            this.A02 = -12817665;
            int color = typedArrayObtainStyledAttributes.getColor(6, 0);
            this.A0I = typedArrayObtainStyledAttributes.getColor(4, -1);
            this.A0J = typedArrayObtainStyledAttributes.getColor(5, 0);
            this.A0G = typedArrayObtainStyledAttributes.getDimension(1, this.A0G);
            this.A0H = typedArrayObtainStyledAttributes.getDimension(2, this.A0H);
            this.A03 = C01942._name_removed__res_0x7f1f0338;
            typedArrayObtainStyledAttributes.recycle();
            Paint paintA0V = AbstractC36435HSq.A0V(1);
            this.A0V = paintA0V;
            AbstractC36437HSs.A17(this.A0I, paintA0V);
            paintA0V.setStrokeWidth(this.A0G);
            Paint paintA0V2 = AbstractC36435HSq.A0V(1);
            this.A0U = paintA0V2;
            paintA0V2.setColor(-1);
            Paint.Style style = Paint.Style.FILL;
            paintA0V2.setStyle(style);
            Paint paintA0V3 = AbstractC36435HSq.A0V(1);
            this.A0T = paintA0V3;
            paintA0V3.setColor(1476395007);
            paintA0V3.setStyle(style);
            Paint paintA0V4 = AbstractC36435HSq.A0V(5);
            this.A0W = paintA0V4;
            paintA0V4.setColor(color);
            Paint paint = new Paint(paintA0V);
            this.A0L = paint;
            paint.setColor(this.A0J);
            paint.setStrokeWidth(this.A0G + this.A0H);
            Paint paintA0V5 = AbstractC36435HSq.A0V(1);
            this.A0M = paintA0V5;
            AbstractC36437HSs.A17(this.A02, paintA0V5);
            paintA0V5.setStrokeCap(Paint.Cap.ROUND);
            paintA0V5.setStrokeWidth(this.A0G);
            C113475Ty c113475TyA0a = AbstractC36439HSu.A0a(this.A0R);
            c113475TyA0a.A09(C865641e.A01());
            c113475TyA0a.A03();
            this.A0Y = c113475TyA0a;
            C273418w.A0G(this.A0Q);
            C273418w c273418wA00 = C273518x.A00(114875);
            this.A09 = C18N.A0l(((InterfaceC44442Kwk) C273418w.A0D(c273418wA00)).Bj4(AbstractC93764aE.A08(context)));
            setClickable(true);
            setLongClickable(true);
            this.A0X = new GestureDetector(context, new C37214HkW(this));
            ((C157857ak) C273418w.A0D(this.A0P)).A01 = new JNF(this);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private final void A00(Canvas canvas) throws Resources.NotFoundException {
        Paint paint;
        Paint paint2 = this.A0L;
        float fA0C = ((AbstractC36438HSt.A0C(this) / 2.0f) - (paint2.getStrokeWidth() / 2.0f)) * this.A00;
        float f = this.A0B ? this.A0F * 60.0f : 0.0f;
        float fA04 = AbstractC36435HSq.A04(this) / 2.0f;
        float fA02 = AbstractC36436HSr.A02(this);
        boolean z = this.A0B;
        Paint paint3 = this.A0M;
        if (z) {
            float f2 = A0b;
            paint3.setStrokeWidth(f2);
            Paint paint4 = this.A0V;
            paint4.setColor(-1);
            paint4.setStrokeWidth(f2);
            canvas.drawCircle(fA04, fA02, fA0C, paint4);
            Paint paint5 = this.A0U;
            paint5.setColor(-1);
            canvas.drawCircle(fA04, fA02, f, paint5);
            paint = this.A0T;
        } else {
            float f3 = this.A0G;
            paint3.setStrokeWidth(f3);
            Paint paint6 = this.A0V;
            paint6.setStrokeWidth(f3);
            canvas.drawCircle(fA04, fA02, fA0C, paint6);
            canvas.drawCircle(fA04, fA02, fA0C, paint2);
            paint = this.A0W;
        }
        canvas.drawCircle(fA04, fA02, fA0C, paint);
        if (this.A0E) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(2132344901);
            Paint paint7 = this.A0U;
            paint7.setColor(-1712065549);
            canvas.drawCircle(fA04, fA02, dimensionPixelSize, paint7);
        }
    }

    public static final void A01(CaptureButton captureButton) {
        Integer num = captureButton.A08;
        if (num == C0RG.A0C || num == C0RG.A01) {
            captureButton.A05();
        }
        A03(captureButton, false);
    }

    public static final void A02(CaptureButton captureButton) {
        ((UAL) C273418w.A0D(captureButton.A0O)).Cok(captureButton.A0S);
        captureButton.setProgress(0.0f);
        C113475Ty c113475Ty = captureButton.A0Y;
        c113475Ty.A06(1.2430000305175781d);
        c113475Ty.A04();
        Integer num = C0RG.A00;
        if (captureButton.A08 != num) {
            captureButton.A08 = num;
            captureButton.invalidate();
        }
        captureButton.A0B = false;
    }

    public static final void A03(CaptureButton captureButton, boolean z) {
        Paint paint = captureButton.A0V;
        int i = captureButton.A0I;
        if (z) {
            AbstractC36435HSq.A1P(Color.alpha(i), 0.6f, paint);
            captureButton.A0L.setAlpha(0);
        } else {
            paint.setColor(i);
            captureButton.A0L.setColor(captureButton.A0J);
        }
        captureButton.invalidate();
    }

    public final void A04() {
        this.A0B = this.A0A;
        Integer num = C0RG.A01;
        if (this.A08 != num) {
            this.A08 = num;
            invalidate();
        }
        C113475Ty c113475Ty = this.A0Y;
        c113475Ty.A03();
        c113475Ty.A07(1.2430000305175781d);
        JQA jqa = this.A07;
        if (jqa != null) {
            JXU jxu = jqa.A00;
            C42041JuR c42041JuR = jxu.A0a;
            CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
            if (circularArtPickerView != null) {
                FbUserSession fbUserSession = c42041JuR.A0G;
                J7k j7k = circularArtPickerView.A0I;
                if (j7k != null) {
                    j7k.A00(fbUserSession);
                }
            }
            C41624Jkf.A01(jxu.A0d, "start_video_recording");
            AbstractC37789HxV abstractC37789HxV = jqa.A01;
            Preconditions.checkNotNull(abstractC37789HxV);
            IYw iYw = (IYw) abstractC37789HxV;
            if (iYw.getContext() == null && iYw.A00 != null) {
                C273418w.A0G(iYw.A0B);
                if (iYw.A00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (C18N.A1X(C1CO.A03(), 72341328168688409L)) {
                    return;
                }
            }
            if (iYw.A1a() && ((AbstractC37789HxV) iYw).A05) {
                ((WindowManager) AbstractC22360AkL.A0o(iYw.requireContext())).getDefaultDisplay().getRotation();
                J8Q j8q = ((AbstractC37789HxV) iYw).A01;
                if (j8q == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean zA05 = C6HW.A05(j8q.A01.A0A);
                FbUserSession fbUserSessionA0L = C18P.A0L(iYw);
                AbstractC186918qp abstractC186918qp = (AbstractC186918qp) C273418w.A0D(iYw.A0A);
                boolean z = ((AbstractC37789HxV) iYw).A07;
                J8Q j8q2 = ((AbstractC37789HxV) iYw).A01;
                boolean zA1V = j8q2 != null ? AbstractC165627oS.A1V(KD2.A00(j8q2).A04 ? 1 : 0) : false;
                QuickPerformanceLogger quickPerformanceLogger = abstractC186918qp.A00;
                quickPerformanceLogger.markerStart(5505196);
                quickPerformanceLogger.markerTag(5505196, zA05 ? "inbox" : "composer");
                if (z) {
                    quickPerformanceLogger.markerTag(5505196, "first_capture");
                }
                if (zA1V) {
                    quickPerformanceLogger.markerTag(5505196, "has_effect");
                }
                J3K j3k = iYw.A02;
                if (j3k == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C24750yX.A0G(fbUserSessionA0L, 1);
                C41793Jng c41793Jng = j3k.A00;
                if (c41793Jng.A07.A0E()) {
                    return;
                }
                AbstractC51679OxY abstractC51679OxY = (AbstractC51679OxY) R7L.A00(c41793Jng.A07);
                c41793Jng.A00 = !AbstractC51679OxY.A08(abstractC51679OxY) ? 0 : ((C51678OxX) abstractC51679OxY).A0i.BPa();
                J6X j6x = c41793Jng.A0P;
                C22891AtO c22891AtOA00 = C41793Jng.A00(c41793Jng);
                File fileA01 = ((N22) AbstractC29061Hl.A04(j6x.A00, fbUserSessionA0L, 114893)).A01("MSGR_VIDEO_FOR_UPLOAD_", ".mp4");
                j6x.A0B = fileA01;
                j6x.A09 = c22891AtOA00;
                try {
                    AbstractC40371JBo.A00(fileA01);
                    AbstractC186918qp.A00(j6x.A06).markerPoint(5505196, "VIDEO_RECORDING_START_CALLED");
                    InterfaceC56147Rwm interfaceC56147Rwm = j6x.A04;
                    File file = j6x.A0B;
                    C24750yX.A0K(file, "null cannot be cast to non-null type java.io.File");
                    interfaceC56147Rwm.DCt(j6x.A02, file);
                } catch (IOException e) {
                    j6x.A02.CON(e);
                }
            }
        }
    }

    public final void A05() {
        if (A06()) {
            AbstractC36439HSu.A19(this);
            A02(this);
            JQA jqa = this.A07;
            if (jqa != null) {
                AbstractC37789HxV abstractC37789HxV = jqa.A01;
                Preconditions.checkNotNull(abstractC37789HxV);
                IYw iYw = (IYw) abstractC37789HxV;
                if (iYw.A1a()) {
                    J8Q j8q = ((AbstractC37789HxV) iYw).A01;
                    if (j8q == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    boolean zA05 = C6HW.A05(j8q.A01.A0A);
                    AbstractC186918qp abstractC186918qp = (AbstractC186918qp) C273418w.A0D(iYw.A0A);
                    if (iYw.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    boolean z = ((AbstractC37789HxV) iYw).A07;
                    J8Q j8q2 = ((AbstractC37789HxV) iYw).A01;
                    boolean zA1V = j8q2 != null ? AbstractC165627oS.A1V(KD2.A00(j8q2).A04 ? 1 : 0) : false;
                    QuickPerformanceLogger quickPerformanceLogger = abstractC186918qp.A00;
                    quickPerformanceLogger.markerStart(5505197);
                    quickPerformanceLogger.markerTag(5505197, zA05 ? "inbox" : "composer");
                    if (z) {
                        quickPerformanceLogger.markerTag(5505197, "first_capture");
                    }
                    if (zA1V) {
                        quickPerformanceLogger.markerTag(5505197, "has_effect");
                    }
                    J3K j3k = iYw.A02;
                    if (j3k == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (iYw.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41793Jng c41793Jng = j3k.A00;
                    if (c41793Jng.A07.A0E()) {
                        J6X j6x = c41793Jng.A0P;
                        AbstractC186918qp.A00(j6x.A06).markerPoint(5505197, "VIDEO_RECORDING_STOP_CALLED");
                        j6x.A04.DDT();
                    }
                }
                C42041JuR c42041JuR = jqa.A00.A0a;
                CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
                if (circularArtPickerView != null) {
                    circularArtPickerView.A0Q = false;
                }
                EnumC39851Ivw enumC39851Ivw = c42041JuR.A0s;
                if (enumC39851Ivw == EnumC39851Ivw.A03 || enumC39851Ivw == EnumC39851Ivw.A0F) {
                    c42041JuR.A0h();
                }
            }
        }
    }

    public final boolean A06() {
        Integer num = this.A08;
        return num == C0RG.A01 || num == C0RG.A0C;
    }

    public final boolean A07() {
        if (!this.A0D) {
            return false;
        }
        A03(this, true);
        if (this.A08 != C0RG.A00) {
            return true;
        }
        A04();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A08() {
        JND jnd;
        C41976Jt4 c41976Jt4;
        EnumC131556Ha enumC131556Ha;
        A03(this, false);
        JQ9 jq9 = this.A06;
        if (jq9 != null && (enumC131556Ha = jq9.A00.A0c.A02.A06.A05) != null && (enumC131556Ha.equals(EnumC131556Ha.A09) || enumC131556Ha.equals(EnumC131556Ha.A02))) {
            AbstractC36439HSu.A19(this);
            if (A06()) {
                A01(this);
                return true;
            }
            A07();
            return true;
        }
        Integer num = this.A08;
        if (num != C0RG.A00 && num != C0RG.A0N) {
            return false;
        }
        JQA jqa = this.A07;
        if (jqa == null) {
            return true;
        }
        AbstractC37789HxV abstractC37789HxV = jqa.A01;
        Preconditions.checkNotNull(abstractC37789HxV);
        IYw iYw = (IYw) abstractC37789HxV;
        if (iYw.A1a()) {
            J3K j3k = iYw.A02;
            if (j3k == null) {
                throw AnonymousClass001.A0O();
            }
            if (j3k.A00.A07.A0E()) {
                return true;
            }
        }
        JXU jxu = jqa.A00;
        C42041JuR c42041JuR = jxu.A0a;
        CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
        if (circularArtPickerView != null) {
            FbUserSession fbUserSession = c42041JuR.A0G;
            J7k j7k = circularArtPickerView.A0I;
            if (j7k != null) {
                j7k.A00(fbUserSession);
            }
        }
        C41624Jkf.A01(jxu.A0d, "capture_photo");
        if (iYw.A1a() && ((AbstractC37789HxV) iYw).A05) {
            ((AbstractC37789HxV) iYw).A0D.A00 = 1;
            J8Q j8q = ((AbstractC37789HxV) iYw).A01;
            if (j8q == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            boolean zA05 = C6HW.A05(j8q.A01.A0A);
            AbstractC186918qp abstractC186918qp = (AbstractC186918qp) C273418w.A0D(iYw.A0A);
            boolean z = ((AbstractC37789HxV) iYw).A06;
            J8Q j8q2 = ((AbstractC37789HxV) iYw).A01;
            C24750yX.A0F(j8q2);
            boolean z2 = KD2.A00(j8q2).A04;
            QuickPerformanceLogger quickPerformanceLogger = abstractC186918qp.A00;
            quickPerformanceLogger.markerStart(5505153);
            quickPerformanceLogger.markerTag(5505153, zA05 ? "inbox" : "composer");
            if (z) {
                quickPerformanceLogger.markerTag(5505153, "first_capture");
            }
            if (z2) {
                quickPerformanceLogger.markerTag(5505153, "has_effect");
            }
            J3K j3k2 = iYw.A02;
            if (j3k2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FbUserSession fbUserSession2 = iYw.A00;
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C41793Jng c41793Jng = j3k2.A00;
            if (c41793Jng.A0n) {
                J5A j5a = c41793Jng.A0N;
                JU6 ju6 = new JU6();
                ju6.A06 = true;
                ju6.A07 = false;
                if (C18N.A1X(C1CO.A08(), 36326730310442188L)) {
                    ju6.A02 = true;
                }
                ju6.A00 = ((N22) AbstractC29061Hl.A04(j5a.A00, fbUserSession2, 114893)).A01("photo", ".png");
                j5a.A01.DEc(ju6, new K49(j5a), new K4C(j5a));
                AbstractC186918qp.A00(j5a.A02).markerPoint(5505153, "CAMERA_PREVIEW_FROZEN");
                C41793Jng c41793Jng2 = j5a.A03.A00;
                JNL jnl = c41793Jng2.A0Z;
                if (jnl.A00 == 1) {
                    jnl.A00 = 2;
                    JNE jne = c41793Jng2.A0U;
                    if (jne != null && (jnd = jne.A00.A01) != null && (c41976Jt4 = ((AbstractC37789HxV) jnd.A00).A02) != null) {
                        C42349K4c c42349K4c = c41976Jt4.A00;
                        JYW jyw = c42349K4c.A1R;
                        if (jyw.A01()) {
                            C6HV c6hv = c42349K4c.A1D.A0A;
                            Context context = c42349K4c.A01;
                            if (jyw.A03(context, c6hv) && jyw.A02(context)) {
                                c42349K4c.A1L.D2l(3);
                            } else {
                                c42349K4c.A11.A0Z();
                                c42349K4c.A0T();
                            }
                        }
                    }
                }
                C39193IiO c39193IiO = c41793Jng.A0T;
                if (c39193IiO != null) {
                    CameraPreviewFlashView cameraPreviewFlashView = c39193IiO.A07;
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(100L);
                    alphaAnimation.setInterpolator(new LinearInterpolator());
                    alphaAnimation.setAnimationListener(new K18(cameraPreviewFlashView, 1));
                    cameraPreviewFlashView.setVisibility(0);
                    cameraPreviewFlashView.startAnimation(alphaAnimation);
                    ((C114775aW) C273418w.A0D(c39193IiO.A05)).A0C(AbstractC76793hO.A00(627));
                    c39193IiO.A0U();
                }
            }
        }
        EnumC39851Ivw enumC39851Ivw = c42041JuR.A0s;
        if (enumC39851Ivw != EnumC39851Ivw.A03 && enumC39851Ivw != EnumC39851Ivw.A0F) {
            return true;
        }
        c42041JuR.A0h();
        return true;
    }

    public final boolean A09(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (!this.A0X.onTouchEvent(motionEvent)) {
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.A0C = false;
                A01(this);
                return true;
            }
            if (action == 2 && this.A08 == C0RG.A0C && this.A07 != null && motionEvent.getY() < 0.0f) {
                JQA jqa = this.A07;
                if (jqa == null) {
                    throw AnonymousClass001.A0O();
                }
                float fAbs = Math.abs(motionEvent.getY() / getY());
                AbstractC37789HxV abstractC37789HxV = jqa.A01;
                Preconditions.checkNotNull(abstractC37789HxV);
                IYw iYw = (IYw) abstractC37789HxV;
                if (iYw.A1a() && ((AbstractC37789HxV) iYw).A05) {
                    J3K j3k = iYw.A02;
                    if (j3k == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C41793Jng c41793Jng = j3k.A00;
                    R7L r7l = c41793Jng.A07;
                    AbstractC51679OxY abstractC51679OxY = (AbstractC51679OxY) R7L.A00(r7l);
                    QYE qyeA0B = abstractC51679OxY.A0B();
                    int iA01 = (qyeA0B == null || !AbstractC51679OxY.A08(abstractC51679OxY)) ? 0 : AnonymousClass001.A01(qyeA0B.A02(QYE.A0o));
                    float f = c41793Jng.A00;
                    float f2 = iA01;
                    int iA00 = (int) AbstractC18590mV.A00(((f2 - f) * fAbs) + f, f, f2);
                    AbstractC51679OxY abstractC51679OxY2 = (AbstractC51679OxY) R7L.A00(r7l);
                    if (AbstractC51679OxY.A08(abstractC51679OxY2)) {
                        ((C51678OxX) abstractC51679OxY2).A0i.D70(null, iA00);
                    }
                }
            }
        }
        return true;
    }

    @Override // p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        invalidate();
    }

    @Override // p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        float fA01 = (float) AbstractC36438HSt.A01(c113475Ty);
        if (this.A0B) {
            this.A0F = (fA01 - 1.0f) * 6.0f;
        } else {
            this.A00 = fA01;
        }
        invalidate();
    }

    public final float getProgress() {
        return this.A01;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(176723256);
        super.onAttachedToWindow();
        this.A0Y.A0A(this);
        C0DX.A0C(1996099726, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1689095836);
        this.A0Y.A0B(this);
        super.onDetachedFromWindow();
        C0DX.A0C(976063518, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        LinearGradient linearGradient;
        C24750yX.A0G(canvas, 0);
        int iIntValue = this.A08.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            A00(canvas);
            return;
        }
        if (iIntValue != 2 && iIntValue != 3) {
            throw AnonymousClass001.A0T("Encountered a mode without drawing instructions");
        }
        A00(canvas);
        float f = this.A01 * 360.0f;
        float strokeWidth = this.A0L.getStrokeWidth() / 2.0f;
        float fA04 = AbstractC36435HSq.A04(this) / 2.0f;
        float fA02 = AbstractC36436HSr.A02(this);
        float fA0C = ((AbstractC36438HSt.A0C(this) / 2.0f) - strokeWidth) * this.A00;
        if (this.A0B && (linearGradient = this.A05) != null) {
            Matrix matrix = this.A0K;
            linearGradient.getLocalMatrix(matrix);
            float fElapsedRealtime = SystemClock.elapsedRealtime() - this.A04;
            Long l = this.A09;
            if (l == null) {
                throw AnonymousClass001.A0O();
            }
            matrix.setRotate(((fElapsedRealtime / (l.floatValue() / 2.0f)) * 360.0f) % 360.0f, AbstractC36435HSq.A04(this) / 2.0f, AbstractC36436HSr.A02(this));
            linearGradient.setLocalMatrix(matrix);
        }
        RectF rectF = this.A0N;
        AbstractC36438HSt.A15(rectF, fA04, fA0C, fA02);
        canvas.drawArc(rectF, 270.0f, f, false, this.A0M);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        CircularArtPickerView circularArtPickerView;
        CustomLinearLayout customLinearLayout;
        InterfaceC44600KzK interfaceC44600KzK;
        int iA09 = AbstractC165627oS.A09(motionEvent, -1722570129);
        AbstractC36439HSu.A19(this);
        JQ9 jq9 = this.A06;
        boolean zA09 = (jq9 != null && (circularArtPickerView = jq9.A00.A0a.A0V) != null && (customLinearLayout = circularArtPickerView.A0M) != null && customLinearLayout.getVisibility() == 8 && circularArtPickerView.getVisibility() == 0 && circularArtPickerView.A0i.A00 == 0 && circularArtPickerView.A0Q && (interfaceC44600KzK = circularArtPickerView.A0K) != null && interfaceC44600KzK.BaU()) ? false : A09(motionEvent);
        C0DX.A0B(-830185003, iA09);
        return zA09;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(i, bundle);
        }
        return false;
    }

    public final void setProgress(float f) {
        if (f < 0.0f || f > 1.0f) {
            return;
        }
        this.A01 = f;
        AbstractC36435HSq.A1P(255.0f, f, this.A0W);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaptureButton(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ CaptureButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaptureButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
