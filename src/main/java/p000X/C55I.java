package p000X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Set;

/* renamed from: X.55I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C55I implements InterfaceC76573fZ {
    public int A04 = 0;
    public int A05 = Integer.MIN_VALUE;
    public float A02 = 0.0f;
    public float A01 = Float.MIN_VALUE;
    public float A03 = Float.MIN_VALUE;
    public float A00 = Float.MIN_VALUE;
    public Set A08 = null;
    public Set A09 = null;
    public String A07 = null;
    public TimeInterpolator A06 = null;
    public boolean A0A = false;
    public boolean A0B = false;

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ A6E(Animator.AnimatorListener animatorListener) {
        Set setA0A = this.A08;
        if (setA0A == null) {
            setA0A = AbstractC93744aC.A0A();
            this.A08 = setA0A;
        }
        setA0A.add(animatorListener);
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ A7s(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        Set setA0A = this.A09;
        if (setA0A == null) {
            setA0A = AbstractC93744aC.A0A();
            this.A09 = setA0A;
        }
        setA0A.add(animatorUpdateListener);
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ A8E(boolean z) {
        this.A0A = z;
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public void A8I(float f) {
        this.A01 = f;
    }

    @Override // p000X.InterfaceC76573fZ
    public void AOU() {
        this.A0B = true;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ AVJ(String str) {
        this.A07 = str;
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public float B7m() {
        return this.A02;
    }

    @Override // p000X.InterfaceC76573fZ
    public int B9t() {
        return this.A05;
    }

    @Override // p000X.InterfaceC76573fZ
    public boolean BXc() {
        return false;
    }

    @Override // p000X.InterfaceC76573fZ
    public void ChI() {
        this.A04 = 3;
    }

    @Override // p000X.InterfaceC76573fZ
    public void CoG() {
        Set setA0A = this.A08;
        if (setA0A == null) {
            setA0A = AbstractC93744aC.A0A();
            this.A08 = setA0A;
        }
        setA0A.clear();
    }

    @Override // p000X.InterfaceC76573fZ
    public void Coq(Animator.AnimatorListener animatorListener) {
        Set setA0A = this.A08;
        if (setA0A == null) {
            setA0A = AbstractC93744aC.A0A();
            this.A08 = setA0A;
        }
        setA0A.remove(animatorListener);
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ CqB(int i) {
        this.A05 = i;
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ CqC() {
        this.A05 = Integer.MAX_VALUE;
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ Cue(float f) {
        this.A02 = f;
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ D0E(TimeInterpolator timeInterpolator) {
        this.A06 = timeInterpolator;
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public InterfaceC76573fZ DLu(float f, float f2) {
        this.A03 = f;
        this.A00 = f2;
        return this;
    }

    @Override // p000X.InterfaceC76573fZ
    public boolean isPlaying() {
        return this.A04 == 3;
    }

    @Override // p000X.InterfaceC76573fZ
    public void pause() {
        this.A04 = 2;
    }

    @Override // p000X.InterfaceC76573fZ
    public void stop() {
        this.A04 = 1;
    }
}
