package p000X;

import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: X.K0f */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42248K0f implements View.OnTouchListener {
    public float A00;
    public float A01;
    public Integer A02 = C0RG.A00;
    public boolean A03;
    public float A04;
    public final /* synthetic */ C135106Vg A05;

    public ViewOnTouchListenerC42248K0f(C135106Vg c135106Vg) {
        this.A05 = c135106Vg;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x006a  */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        float rawX;
        float f;
        ?? A0Q = C24750yX.A0Q(0, view, motionEvent);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        C135106Vg c135106Vg = this.A05;
        Display defaultDisplay = ((WindowManager) AbstractC22360AkL.A0o(c135106Vg.A0D)).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        int action = motionEvent.getAction();
        float f2 = displayMetrics.widthPixels;
        float f3 = f2 * 0.25f;
        if (action == 0) {
            this.A02 = C0RG.A01;
            this.A03 = false;
            this.A04 = view.getX() - motionEvent.getRawX();
            this.A01 = view.getX();
            this.A00 = motionEvent.getX();
            return false;
        }
        if (action == A0Q) {
            Integer num = this.A02;
            boolean z = this.A03;
            this.A02 = C0RG.A00;
            this.A03 = false;
            if (!z && num == C0RG.A0C) {
                float x = view.getX() - this.A01;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                if (x < f3) {
                    AbstractC36436HSr.A0u(new C42044JuV(view, this, 0), viewPropertyAnimatorAnimate.x(this.A01).setDuration(500L));
                    return false;
                }
                if (motionEvent.getRawX() < 0.25f * f2) {
                    f2 = 0.0f;
                }
                AbstractC36436HSr.A0u(new C42049Jua(3, view, this, c135106Vg), viewPropertyAnimatorAnimate.x(f2).setDuration(500L));
                return A0Q;
            }
            if (c135106Vg.A0A) {
                c135106Vg.A0A = false;
                C135106Vg.A01(c135106Vg);
                return false;
            }
        } else if (action == 2) {
            if (this.A03) {
                c135106Vg.A0A = false;
                this.A02 = C0RG.A00;
                this.A03 = false;
            }
            Integer num2 = this.A02;
            Integer num3 = C0RG.A00;
            Integer num4 = C0RG.A01;
            if (num2 == num3) {
                this.A02 = num4;
                this.A04 = view.getX() - motionEvent.getRawX();
                this.A01 = view.getX();
                if (motionEvent.getHistorySize() > A0Q) {
                    this.A00 = motionEvent.getHistoricalX(0);
                    if (c135106Vg.A03 != null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (this.A02 != num4) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    if (motionEvent.getAction() != 2) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    this.A02 = C0RG.A0C;
                    if (motionEvent.getX() - this.A00 <= 0.0f) {
                        LinearLayoutManager linearLayoutManager = c135106Vg.A03;
                        C24750yX.A0F(linearLayoutManager);
                        if (linearLayoutManager.A1s() < c135106Vg.A0I.getItemCount() - (A0Q == true ? 1 : 0)) {
                            this.A03 = A0Q;
                        }
                    }
                    if (!this.A03 && this.A02 == C0RG.A0C) {
                        rawX = motionEvent.getRawX() + this.A04;
                        f = this.A01;
                        if (rawX >= f) {
                            c135106Vg.A0A = false;
                            this.A02 = num3;
                            this.A03 = false;
                            rawX = f;
                        } else {
                            c135106Vg.A0A = A0Q;
                        }
                        view.setX(rawX);
                        return A0Q;
                    }
                } else {
                    this.A00 = motionEvent.getX();
                    if (!this.A03) {
                        rawX = motionEvent.getRawX() + this.A04;
                        f = this.A01;
                        if (rawX >= f) {
                        }
                        view.setX(rawX);
                        return A0Q;
                    }
                }
            } else {
                if (num2 == num4) {
                    if (c135106Vg.A03 != null) {
                    }
                }
                if (!this.A03) {
                }
            }
        } else if (action == 3) {
        }
        return false;
    }
}
