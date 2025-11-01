package p000X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import java.util.Iterator;

/* renamed from: X.RzI */
/* loaded from: classes11.dex */
public class C56266RzI extends Drawable implements InterfaceC76573fZ, ValueAnimator.AnimatorUpdateListener {
    public C55P A03;
    public C6QR A04;
    public C6QY A05;
    public C6QU A06;
    public boolean A08 = false;
    public int A01 = 255;
    public int A02 = 0;
    public boolean A07 = false;
    public float A00 = 0.0f;

    public C56266RzI(C55P c55p) throws C79373mT {
        int i;
        this.A03 = c55p;
        byte[] bArr = c55p.A03;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = bArr[i2] & 255;
            if (i2 >= 0 && i3 >= 0 && i3 <= 255) {
                if (i3 != 0) {
                    if (C6QP.A00 == null) {
                        C6QP.A00 = new C6QQ();
                    }
                    switch (i2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                            i = 1;
                            break;
                        case 4:
                        case 15:
                            i = 2;
                            break;
                    }
                    if (i3 <= i) {
                    }
                }
            }
            throw new C79373mT(AbstractC10760Rg.A0q("capability ", " version ", " is unsupported", i2, i3));
        }
        C6QR c6qr = new C6QR(c55p);
        this.A04 = c6qr;
        this.A06 = C6QU.A00(c6qr.A0E, c6qr);
        C6QY c6qy = new C6QY(this.A04);
        this.A05 = c6qy;
        c6qy.addUpdateListener(this);
        this.A05.A0C = true;
        Cue(0.0f);
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ A6E(Animator.AnimatorListener animatorListener) {
        this.A05.addListener(animatorListener);
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ A7s(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.A05.addUpdateListener(animatorUpdateListener);
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ A8E(boolean z) {
        this.A04.A06 = z;
        this.A06.A00 = null;
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public void A8I(float f) {
        Float fValueOf;
        C6QY c6qy = this.A05;
        if (f <= 0.0f || f >= 60.0f) {
            c6qy.A0B = false;
            fValueOf = null;
        } else {
            c6qy.A0B = true;
            float f2 = 1.0E9f / f;
            c6qy.A02 = f2;
            fValueOf = Float.valueOf(f2);
        }
        this.A04.A04.A00 = fValueOf == null ? 1.6666667E7f : fValueOf.floatValue();
    }

    @Override // p000X.InterfaceC76573fZ
    public void AOU() {
        this.A05.A0C = false;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ AVJ(String str) throws C79373mT {
        SgE[] sgEArr = this.A04.A0E.A04;
        if (sgEArr != null) {
            for (SgE sgE : sgEArr) {
                if (str.equals(sgE.A02)) {
                    C6QY c6qy = this.A05;
                    c6qy.A00(sgE.A01, sgE.A00);
                    Cue(c6qy.A03);
                    return this;
                }
            }
        }
        throw new C79373mT("Specified marker does not exist");
    }

    @Override // p000X.InterfaceC76573fZ
    public float B7m() {
        return this.A05.A03;
    }

    @Override // p000X.InterfaceC76573fZ
    public int B9t() {
        return this.A05.A08;
    }

    @Override // p000X.InterfaceC76573fZ
    public boolean BXc() {
        return this.A05.A08 == 0;
    }

    public void ChI() {
        C0ID.A00(this.A05);
        this.A02 = 0;
        this.A07 = false;
    }

    @Override // p000X.InterfaceC76573fZ
    public void CoG() {
        this.A05.removeAllListeners();
    }

    @Override // p000X.InterfaceC76573fZ
    public void Coq(Animator.AnimatorListener animatorListener) {
        this.A05.removeListener(animatorListener);
    }

    public InterfaceC76573fZ CqB(int i) {
        this.A05.setRepeatCount(i);
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ CqC() {
        CqB(Integer.MAX_VALUE);
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ Cue(float f) {
        C6QY c6qy = this.A05;
        float f2 = c6qy.A00;
        float f3 = c6qy.A07;
        c6qy.setCurrentFraction(f2 < f3 ? Math.min(f3, Math.max(f2, f)) : Math.max(f3, Math.min(f2, f)));
        float f4 = c6qy.A03;
        this.A00 = f4;
        C6QU c6qu = this.A06;
        c6qu.A0B(null, f4, this.A01);
        c6qu.A06();
        invalidateSelf();
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ D0E(TimeInterpolator timeInterpolator) {
        this.A05.setInterpolator(timeInterpolator);
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ DLu(float f, float f2) {
        C6QY c6qy = this.A05;
        c6qy.A00(f, f2);
        Cue(c6qy.A03);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z = false;
        if (this.A07) {
            ChI();
        } else {
            this.A02 = 0;
        }
        if (canvas != null) {
            if (getBounds().left != 0 || getBounds().top != 0) {
                z = true;
                canvas.save();
                canvas.translate(getBounds().left, getBounds().top);
            }
            this.A06.A0A(canvas, this.A00);
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.A04.A0E.A03.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.A04.A0E.A03.A01;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int i = this.A01;
        if (i >= 255) {
            return -1;
        }
        return i <= 0 ? -2 : -3;
    }

    @Override // p000X.InterfaceC76573fZ
    public boolean isPlaying() {
        return this.A05.isRunning();
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.A08) {
            int i = this.A02;
            if (i >= 5) {
                this.A05.pause();
                this.A07 = true;
                return;
            }
            this.A02 = i + 1;
            C6QY c6qy = this.A05;
            float f = c6qy.A03;
            this.A00 = f;
            C6QU c6qu = this.A06;
            c6qu.A0B(null, f, this.A01);
            c6qu.A06();
            invalidateSelf();
            C6QT c6qt = this.A04.A04;
            long j = c6qy.A09;
            if (c6qt.A08) {
                if (c6qt.A06 == 0) {
                    c6qt.A05 = j;
                    c6qt.A06 = j;
                }
                c6qt.A03++;
                int iMax = Math.max(Math.round((j - c6qt.A05) / c6qt.A00) - 1, 0);
                if (iMax >= 8) {
                    c6qt.A01++;
                } else if (iMax >= 4) {
                    c6qt.A02++;
                } else if (iMax >= 2) {
                    c6qt.A07++;
                } else if (iMax == 1) {
                    c6qt.A04++;
                }
                Iterator it = c6qt.A0A.iterator();
                if (it.hasNext()) {
                    it.next();
                    c6qt.A09.size();
                    throw AnonymousClass001.A0R("onFrameRendered");
                }
                c6qt.A05 = j;
                c6qt.A09.clear();
            }
        }
    }

    public void pause() {
        C6QY c6qy = this.A05;
        if (c6qy.A0E.A01 == 1) {
            c6qy.pause();
        }
        this.A02 = 0;
        this.A07 = false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        C6QR c6qr = this.A04;
        c6qr.A0C.set(i, i2, i3, i4);
        float fA01 = AbstractC22355AkG.A01(this);
        AbstractC57168Sha abstractC57168Sha = c6qr.A0E;
        float fMin = Math.min(fA01 / abstractC57168Sha.A03.A01, getBounds().height() / abstractC57168Sha.A03.A00);
        this.A08 = true;
        if (c6qr.A00 != fMin) {
            c6qr.A00 = fMin;
            this.A06.A07();
            Cue(this.A05.A03);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // p000X.InterfaceC76573fZ
    public void stop() {
        this.A05.end();
        this.A02 = 0;
        this.A07 = false;
    }
}
