package com.facebook.messaging.montage.viewer.controlsoverlay;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbFrameLayout;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC49292Ff;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C22398Aky;
import p000X.C22616Aoa;
import p000X.C22618Aod;
import p000X.C22671ApX;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2Pl;
import p000X.C30296EHb;
import p000X.InterfaceC30146EAg;

/* loaded from: classes6.dex */
public final class MontageViewerControlsContainer extends FbFrameLayout {
    public View A00;
    public InterfaceC30146EAg A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public View A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final Paint A09;
    public final Paint A0A;
    public final FbUserSession A0B;
    public final C0K4 A0C;
    public final C2Pl A0D;
    public final C30296EHb A0E;
    public final C22671ApX A0F;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerControlsContainer(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public final void A00(InterfaceC30146EAg interfaceC30146EAg) {
        this.A01 = interfaceC30146EAg;
        ((C22618Aod) this.A0C.getValue()).A02 = interfaceC30146EAg;
    }

    public final void A01(boolean z) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        long j;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        View view = this.A05;
        if (z) {
            if (view == null || (viewPropertyAnimatorAnimate2 = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(1.0f)) == null) {
                return;
            } else {
                j = 0;
            }
        } else if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null) {
            return;
        } else {
            j = 300;
        }
        ViewPropertyAnimator startDelay = viewPropertyAnimatorAlpha.setStartDelay(j);
        if (startDelay != null) {
            startDelay.start();
        }
    }

    public final void A02(boolean z) {
        if (this.A03 != z) {
            this.A03 = z;
            invalidate();
        }
    }

    @NeverInline
    public final boolean A03() {
        C22618Aod c22618Aod = (C22618Aod) this.A0C.getValue();
        return (c22618Aod.A00 == -1.0f && c22618Aod.A01 == -1.0f) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (!this.A03) {
            if (this.A04) {
                canvas.drawPaint(this.A09);
            }
            if (this.A02 && ((C22618Aod) this.A0C.getValue()).A00(getWidth())) {
                canvas.drawPaint(this.A0A);
            }
        }
        super.dispatchDraw(canvas);
        if (this.A03) {
            canvas.drawColor(-1308622848);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(806012648);
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b09dd);
        this.A05 = viewFindViewById;
        if (viewFindViewById == null) {
            viewFindViewById = this;
        }
        this.A05 = viewFindViewById;
        this.A00 = findViewById(R.id._name_removed__res_0x7f0b0547);
        C0DX.A0C(-709981322, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        if (!C18N.A1X(AbstractC93734aB.A0o(this.A0B, 0), 2378183852051601372L)) {
            return false;
        }
        InterfaceC30146EAg interfaceC30146EAg = this.A01;
        if (interfaceC30146EAg != null) {
            interfaceC30146EAg.CaY(motionEvent);
        }
        return this.A0E.A02(motionEvent);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(2105106695);
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() != 0 && getHeight() != 0) {
            float f = i2;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.A09.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{1023410176, 0, 0, 1023410176}, new float[]{0.0f, this.A07 / f, (i2 - this.A06) / f, 1.0f}, tileMode));
            Paint paint = this.A0A;
            Context context = getContext();
            paint.setShader(new LinearGradient((context == null || !AbstractC49292Ff.A00(context) || C22671ApX.A00(this.A0B)) ? 0 : getWidth() - this.A08, 0.0f, (context == null || !AbstractC49292Ff.A00(context) || C22671ApX.A00(this.A0B)) ? this.A08 : getWidth(), 0.0f, 1023410176, 0, tileMode));
        }
        C0DX.A0C(-457145736, iA06);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA09 = AbstractC165627oS.A09(motionEvent, -469223798);
        ((C22618Aod) this.A0C.getValue()).A01(this, motionEvent);
        C0DX.A0B(669693458, iA09);
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerControlsContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerControlsContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = true;
        this.A02 = true;
        this.A0F = (C22671ApX) C272118f.A01(100778);
        this.A0B = AbstractC22362AkN.A0B(context);
        this.A0C = AnonymousClass016.A00(C0RG.A0C, C22398Aky.A04(context, this, 2));
        this.A0D = (C2Pl) C272118f.A01(98439);
        Resources resources = getResources();
        this.A08 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19012c);
        this.A07 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000f);
        this.A06 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
        this.A09 = new Paint(5);
        this.A0A = new Paint(5);
        this.A0E = new C30296EHb(context, new C22616Aoa(), false, false);
    }

    public /* synthetic */ MontageViewerControlsContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
