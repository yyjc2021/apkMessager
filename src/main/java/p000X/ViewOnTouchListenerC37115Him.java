package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.forked.viewer.model.ViewerInfo;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVoteModel;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Him */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC37115Him extends Drawable implements Drawable.Callback, View.OnTouchListener, InterfaceC164477mF {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public Paint A0B;
    public Paint A0C;
    public RectF A0D;
    public C1Ae A0E;
    public C37123Hiu A0F;
    public C37084HiH A0G;
    public C41640Jkw A0H;
    public C113475Ty A0I;
    public C113475Ty A0J;
    public C113475Ty A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public static final int A00(float f, int i, int i2) {
        return Color.rgb(Color.red(i) + ((int) ((Color.red(i2) - r3) * f)), Color.green(i) + ((int) ((Color.green(i2) - r2) * f)), Color.blue(i) + ((int) ((Color.blue(i2) - r1) * f)));
    }

    public static final void A01(Rect rect, ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him) {
        viewOnTouchListenerC37115Him.A0C.setShader(new LinearGradient(0.0f, rect.exactCenterY(), AbstractC36435HSq.A03(rect), rect.exactCenterY(), viewOnTouchListenerC37115Him.A0A, viewOnTouchListenerC37115Him.A09, Shader.TileMode.CLAMP));
    }

    @Override // p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        canvas.save();
        AbstractC36438HSt.A14(canvas, rectA0J);
        Rect rectA0J2 = AbstractC36436HSr.A0J(this);
        float fHeight = rectA0J2.height() / 2.0f;
        RectF rectF = this.A0D;
        rectF.set(0.0f, fHeight - (this.A02 / 2.0f), AbstractC36435HSq.A03(rectA0J2), fHeight + (this.A02 / 2.0f));
        float f = this.A01;
        canvas.drawRoundRect(rectF, f, f, this.A0B);
        float fHeight2 = r1.height() / 2.0f;
        float fA03 = this.A00 * AbstractC36435HSq.A03(AbstractC36436HSr.A0J(this));
        RectF rectF2 = this.A0D;
        float f2 = this.A02 / 2.0f;
        rectF2.set(0.0f, fHeight2 - f2, fA03, fHeight2 + f2);
        float f3 = this.A01;
        canvas.drawRoundRect(rectF2, f3, f3, this.A0C);
        if (this.A0M) {
            int iA00 = A00(this.A03, this.A0A, this.A09);
            C37084HiH c37084HiH = this.A0G;
            c37084HiH.A02 = iA00;
            c37084HiH.invalidateSelf();
            float f4 = (float) (this.A0N ? this.A0J : this.A0K).A09.A00;
            Rect rectA0J3 = AbstractC36436HSr.A0J(this);
            float intrinsicWidth = c37084HiH.getIntrinsicWidth();
            float intrinsicHeight = c37084HiH.getIntrinsicHeight();
            float fA032 = this.A03 * AbstractC36435HSq.A03(rectA0J3);
            float fHeight3 = rectA0J3.height() / 2;
            canvas.save();
            canvas.scale(f4, f4, fA032, fHeight3);
            float f5 = intrinsicWidth / 2.0f;
            float f6 = intrinsicHeight / 2.0f;
            c37084HiH.setBounds((int) (fA032 - f5), (int) (fHeight3 - f6), (int) (fA032 + f5), (int) (fHeight3 + f6));
            c37084HiH.draw(canvas);
            canvas.restore();
        }
        Rect rectA0J4 = AbstractC36436HSr.A0J(this);
        C37123Hiu c37123Hiu = this.A0F;
        float f7 = (int) c37123Hiu.A00;
        float f8 = (float) this.A0I.A09.A00;
        float fA033 = this.A00 * AbstractC36435HSq.A03(rectA0J4);
        float fHeight4 = rectA0J4.height() / 2;
        canvas.save();
        canvas.scale(f8, f8, fA033, fHeight4);
        float f9 = f7 / 2.0f;
        c37123Hiu.setBounds((int) (fA033 - f9), (int) (fHeight4 - f9), (int) (fA033 + f9), (int) (fHeight4 + f9));
        c37123Hiu.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = this.A07;
        return i <= 0 ? (int) this.A0F.A00 : i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        A01(rect, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0026, code lost:
    
        if (r1 != 3) goto L90;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        float f;
        C30281EGj c30281EGj;
        C30281EGj c30281EGj2;
        C24750yX.A0G(motionEvent, 1);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        int iA0K = AbstractC36435HSq.A0K(motionEvent) - rectA0J.left;
        int iA0L = AbstractC36435HSq.A0L(motionEvent) - rectA0J.top;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.A0L && this.A0O) {
                        float fMin = (float) Math.min(Math.max(iA0K / AbstractC36435HSq.A03(rectA0J), 0.0d), 1.0d);
                        this.A00 = fMin;
                        C37123Hiu c37123Hiu = this.A0F;
                        int iA00 = A00(fMin, this.A0A, this.A09);
                        C37084HiH c37084HiH = c37123Hiu.A04;
                        c37084HiH.A02 = iA00;
                        c37084HiH.invalidateSelf();
                        c37123Hiu.invalidateSelf();
                        invalidateSelf();
                        C41640Jkw c41640Jkw = this.A0H;
                        if (c41640Jkw != null) {
                            C41640Jkw.A00(c41640Jkw, this.A00);
                            return true;
                        }
                    }
                }
            }
            C41640Jkw c41640Jkw2 = this.A0H;
            if (c41640Jkw2 != null) {
                if (this.A0L && this.A0O) {
                    float f2 = this.A00;
                    EH0 eh0 = c41640Jkw2.A09;
                    String str = c41640Jkw2.A0D;
                    User user = c41640Jkw2.A0C;
                    FbUserSession fbUserSession = c41640Jkw2.A05;
                    ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil = c41640Jkw2.A08;
                    EKN ekn = c41640Jkw2.A0B;
                    C33194FlV c33194FlV = c41640Jkw2.A0A;
                    Executor executor = c41640Jkw2.A0E;
                    C40762JRh c40762JRh = c41640Jkw2.A06;
                    C40291J8m c40291J8m = viewOnTouchListenerC37114Hil.A0D;
                    if (c40291J8m == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String str2 = c40291J8m.A06;
                    if (str2 != null && c40762JRh.A02.get(str2) == null) {
                        FbSliderVoteModel fbSliderVoteModelA05 = C38690IVf.A05(user, f2);
                        C24750yX.A0G(fbSliderVoteModelA05, 1);
                        viewOnTouchListenerC37114Hil.A0E = fbSliderVoteModelA05;
                        ViewOnTouchListenerC37114Hil.A00(fbUserSession, viewOnTouchListenerC37114Hil);
                        ViewerInfo viewerInfo = fbSliderVoteModelA05.A01;
                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, ECE.A00(13));
                        C06T.A00(c06tA0Q, str2, "story_card_slider_poll_id");
                        C06T.A00(c06tA0Q, Double.valueOf(100.0f * f2), "slider_vote");
                        if (viewerInfo != null) {
                            C06T.A00(c06tA0Q, viewerInfo.A00, "actor_id");
                        }
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                        C1OB c1obA02 = C1O9.A02(fbUserSession);
                        C99824lL c99824lLA0C = ECJ.A0C(graphQlQueryParamSetA0U, new C84803wu(C38028I4v.class, "VoteStoryCardSliderPollMutation", null, "input", "fbandroid", -1878162032, 384, 3519497753L, 3519497753L, false, true));
                        AbstractC93734aB.A1N(c99824lLA0C, 158987426143252L);
                        C1E6.A0E(new KJW(fbSliderVoteModelA05, c33194FlV, eh0, c40762JRh, str2, 2), c1obA02.A05(c99824lLA0C, C1081055s.A02), executor);
                        C30300EHf c30300EHf = ekn.A01;
                        if (c30300EHf != null && (c30281EGj2 = c30300EHf.A00) != null) {
                            ((C30317EHx) c30281EGj2.A01(C30317EHx.class)).A01(EnumC30323EIe.A0f);
                        }
                    }
                    viewOnTouchListenerC37114Hil.A0F.A0L = false;
                    C41640Jkw.A00(c41640Jkw2, f2);
                    ChoreographerFrameCallbackC37124Hiv choreographerFrameCallbackC37124Hiv = c41640Jkw2.A07;
                    choreographerFrameCallbackC37124Hiv.A0B.add(0, choreographerFrameCallbackC37124Hiv.A08);
                    choreographerFrameCallbackC37124Hiv.A08 = null;
                    ImageView imageView = c41640Jkw2.A04;
                    View view2 = c41640Jkw2.A03;
                    Context context = imageView.getContext();
                    int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000d);
                    Drawable drawable = imageView.getDrawable();
                    if (drawable == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil2 = (ViewOnTouchListenerC37114Hil) drawable;
                    float[] fArrA1Y = AbstractC36435HSq.A1Y();
                    ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him = viewOnTouchListenerC37114Hil2.A0F;
                    fArrA1Y[0] = viewOnTouchListenerC37115Him.A03 * AbstractC36435HSq.A03(AbstractC36436HSr.A0J(viewOnTouchListenerC37115Him));
                    fArrA1Y[1] = AbstractC36437HSs.A0C(viewOnTouchListenerC37115Him) / 2;
                    fArrA1Y[0] = fArrA1Y[0] + viewOnTouchListenerC37114Hil2.A04;
                    float intrinsicHeight = viewOnTouchListenerC37114Hil2.getIntrinsicHeight() - ((int) (((viewOnTouchListenerC37115Him.getIntrinsicHeight() + (ViewOnTouchListenerC37114Hil.A01(viewOnTouchListenerC37114Hil2) ? viewOnTouchListenerC37114Hil2.A02 : viewOnTouchListenerC37114Hil2.A03)) - ((int) fArrA1Y[1])) * viewOnTouchListenerC37114Hil2.A00));
                    fArrA1Y[1] = intrinsicHeight;
                    fArrA1Y[1] = intrinsicHeight + dimensionPixelOffset;
                    boolean zA00 = AbstractC49292Ff.A00(context);
                    float fA04 = fArrA1Y[0];
                    if (zA00) {
                        fA04 -= AbstractC36435HSq.A04(imageView);
                    }
                    view2.setTranslationX(fA04);
                    view2.setTranslationY(fArrA1Y[1]);
                    imageView.post(new KS5(view2));
                } else {
                    boolean z = this.A0O;
                    float f3 = this.A00;
                    if (z) {
                        C41640Jkw.A00(c41640Jkw2, f3);
                        ChoreographerFrameCallbackC37124Hiv choreographerFrameCallbackC37124Hiv2 = c41640Jkw2.A07;
                        choreographerFrameCallbackC37124Hiv2.A0B.add(0, choreographerFrameCallbackC37124Hiv2.A08);
                        choreographerFrameCallbackC37124Hiv2.A08 = null;
                    }
                }
            }
            this.A0O = false;
            this.A0I.A04();
            this.A0K.A04();
            return true;
        }
        boolean zContains = this.A0F.getBounds().contains(iA0K, iA0L);
        this.A0O = zContains;
        if (zContains) {
            this.A0I.A07(0.8999999761581421d);
        }
        if (this.A0G.getBounds().contains(iA0K, iA0L)) {
            this.A0K.A07(0.8999999761581421d);
        }
        C41640Jkw c41640Jkw3 = this.A0H;
        if (c41640Jkw3 != null) {
            if (this.A0L && this.A0O) {
                f = this.A00;
                C30300EHf c30300EHf2 = c41640Jkw3.A0B.A01;
                if (c30300EHf2 != null && (c30281EGj = c30300EHf2.A00) != null) {
                    ((C30317EHx) c30281EGj.A01(C30317EHx.class)).A02(EnumC30323EIe.A0f);
                }
            } else {
                boolean z2 = this.A0O;
                f = this.A00;
                if (z2) {
                }
            }
            C41640Jkw.A00(c41640Jkw3, f);
            ChoreographerFrameCallbackC37124Hiv choreographerFrameCallbackC37124Hiv3 = c41640Jkw3.A07;
            String str3 = choreographerFrameCallbackC37124Hiv3.A09;
            C24750yX.A0G(str3, 1);
            C40223J5m c40223J5m = new C40223J5m();
            c40223J5m.A05 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            choreographerFrameCallbackC37124Hiv3.A08 = c40223J5m;
            c40223J5m.A03 = choreographerFrameCallbackC37124Hiv3.A00;
            c40223J5m.A04 = choreographerFrameCallbackC37124Hiv3.A01;
            c40223J5m.A01 = choreographerFrameCallbackC37124Hiv3.A02;
            if (!choreographerFrameCallbackC37124Hiv3.A0C) {
                choreographerFrameCallbackC37124Hiv3.A0C = true;
                choreographerFrameCallbackC37124Hiv3.doFrame(System.currentTimeMillis());
                return true;
            }
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A0F.setAlpha(i);
        this.A0B.setAlpha(i);
        this.A0C.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A0F.setColorFilter(colorFilter);
        this.A0B.setColorFilter(colorFilter);
        this.A0C.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
