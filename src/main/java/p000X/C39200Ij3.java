package p000X;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.widget.CustomFrameLayout;

@Deprecated
/* renamed from: X.Ij3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39200Ij3 extends CustomFrameLayout implements InterfaceC36388HQn, InterfaceC90424Jx, InterfaceC36333HOi {
    public float A00;
    public ViewGroup A01;
    public ViewGroup A02;
    public ViewGroup A03;
    public FbUserSession A04;
    public C0M4 A05;
    public C0M4 A06;
    public AbstractC40276J7v A07;
    public JPK A08;
    public Integer A09;
    public boolean A0A;

    private void A00(int i) {
        float fA05 = AbstractC36435HSq.A05(this.A03);
        Integer num = this.A09;
        float f = this.A00;
        int i2 = (int) (this.A08.A00 * fA05);
        if (Math.abs(i) < 1800) {
            Integer num2 = C0RG.A00;
            if (num != num2 && num != C0RG.A01) {
                num2 = C0RG.A0C;
            }
            if (num != num2 ? f <= i2 : f >= (-i2)) {
                ViewPropertyAnimator listener = (f < 0.0f ? this.A03 : this.A01).animate().translationY(0.0f).translationX(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).setListener(new HUM(this, 20));
                listener.setUpdateListener(new C36458HTw(this, 48));
                listener.start();
                return;
            }
        }
        A0U(num, i);
    }

    public void A0U(Integer num, int i) {
        int height;
        int width;
        ViewPropertyAnimator interpolator = this.A03.animate().setInterpolator(new K1C());
        getContext().getResources();
        ViewPropertyAnimator listener = interpolator.setDuration((long) Math.min((Math.max(AbstractC36435HSq.A05(this.A03) - Math.abs(this.A00), 0.0f) / Math.abs(i)) * 1000.0f, 350.0f * 1.5f)).setListener(new HUM(this, 19));
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            height = -this.A03.getHeight();
        } else {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        width = this.A03.getWidth();
                    }
                    listener.setUpdateListener(new C36458HTw(this, 47));
                    listener.start();
                    this.A0A = false;
                    ((C476427v) this.A06.get()).A02(this);
                }
                width = -this.A03.getWidth();
                listener.translationX(width);
                listener.setUpdateListener(new C36458HTw(this, 47));
                listener.start();
                this.A0A = false;
                ((C476427v) this.A06.get()).A02(this);
            }
            height = this.A03.getHeight();
        }
        listener.translationY(height);
        listener.setUpdateListener(new C36458HTw(this, 47));
        listener.start();
        this.A0A = false;
        ((C476427v) this.A06.get()).A02(this);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        c476527w.A00(73);
        c476527w.A00(74);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        if (c4gi.AVp() == 73) {
            ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341594457382174L);
        }
    }

    @Override // p000X.InterfaceC36333HOi
    public boolean Bc1(float f, float f2) {
        return f2 <= AbstractC36435HSq.A05(this.A01);
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1v() {
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1w() {
        AbstractC93764aE.A0i();
        A00(0);
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1x(Integer num, int i) {
        this.A09 = num;
        AbstractC93764aE.A0i();
        A00(i);
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1y(Integer num, float f, float f2) {
        this.A09 = num;
        float f3 = this.A00 + f2;
        this.A00 = f3;
        this.A07.A00(AbstractC36436HSr.A04(this, Math.abs(f3)));
        float f4 = this.A00;
        (f4 < 0.0f ? this.A03 : this.A01).setTranslationY(f4);
    }

    @Override // p000X.InterfaceC36388HQn
    public boolean C1z(Integer num, float f, float f2) {
        this.A09 = num;
        ViewGroup viewGroup = this.A01;
        return (f >= viewGroup.getX() && f <= viewGroup.getX() + AbstractC36435HSq.A04(viewGroup) && f2 >= viewGroup.getY() && f2 <= viewGroup.getY() + AbstractC36435HSq.A02(viewGroup.getContext(), 48.0f)) || this.A07.A01(num);
    }

    @Override // p000X.InterfaceC36333HOi
    public boolean D7z() {
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return C30288EGs.A01(motionEvent, (C30288EGs) ECG.A0t(this.A05));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1253757203);
        boolean zA02 = C30288EGs.A02(motionEvent, (C30288EGs) ECG.A0t(this.A05));
        C0DX.A0B(-1631795151, iA05);
        return zA02;
    }
}
