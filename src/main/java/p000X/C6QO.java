package p000X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import com.facebook.keyframes.p018fb.FbKeyframesAppStateManager;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: X.6QO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QO extends C56266RzI {
    public int A00;
    public C55J A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public void A00() {
        this.A04 = true;
        super.pause();
    }

    public void A01() {
        if (this.A04) {
            this.A04 = false;
            if (this.A03) {
                return;
            }
            super.ChI();
        }
    }

    @Override // p000X.C56266RzI, p000X.InterfaceC76573fZ
    public void ChI() {
        C55J c55j = this.A01;
        if (c55j != null && this.A00 == Integer.MAX_VALUE) {
            FbKeyframesAppStateManager fbKeyframesAppStateManager = (FbKeyframesAppStateManager) c55j.A0A.get();
            C55J c55j2 = this.A01;
            AnonymousClass066.A00(c55j2);
            synchronized (fbKeyframesAppStateManager.A01) {
                Set setNewSetFromMap = fbKeyframesAppStateManager.A00;
                if (setNewSetFromMap == null) {
                    setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
                    fbKeyframesAppStateManager.A00 = setNewSetFromMap;
                }
                if (setNewSetFromMap.isEmpty()) {
                    AbstractC96434fP.A00.add(FbKeyframesAppStateManager.class.getName());
                }
                fbKeyframesAppStateManager.A00.add(c55j2);
            }
            this.A03 = false;
        }
        super.ChI();
    }

    @Override // p000X.C56266RzI, p000X.InterfaceC76573fZ
    public InterfaceC76573fZ CqB(int i) {
        this.A00 = i;
        super.CqB(i);
        return this;
    }

    @Override // p000X.C56266RzI, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C55J c55j = this.A01;
        if (c55j != null && !this.A02) {
            C55J.A03(c55j, "first_frame_rendered");
            this.A02 = true;
        }
        C55J c55j2 = this.A01;
        if (c55j2 != null) {
            C02M.A04(c55j2.A0C, c55j2.A03, "KF#draw():p:%s;a:%s", 1414506743);
        }
        super.draw(canvas);
        if (this.A01 != null) {
            C02M.A00(1760763062);
        }
    }

    @Override // p000X.C56266RzI, android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C55J c55j = this.A01;
        if (c55j != null) {
            C02M.A04(c55j.A0C, c55j.A03, "KF#update():p:%s;a:%s", -2028255726);
        }
        super.onAnimationUpdate(valueAnimator);
        if (this.A01 != null) {
            C02M.A00(1779893168);
        }
    }

    @Override // p000X.C56266RzI, p000X.InterfaceC76573fZ
    public void pause() {
        C55J c55j = this.A01;
        if (c55j != null && this.A00 == Integer.MAX_VALUE) {
            FbKeyframesAppStateManager fbKeyframesAppStateManager = (FbKeyframesAppStateManager) c55j.A0A.get();
            C55J c55j2 = this.A01;
            if (c55j2 == null) {
                AnonymousClass066.A00(c55j2);
                throw C0RU.createAndThrow();
            }
            synchronized (fbKeyframesAppStateManager.A01) {
                Set set = fbKeyframesAppStateManager.A00;
                if (set != null) {
                    set.remove(c55j2);
                    if (fbKeyframesAppStateManager.A00.isEmpty()) {
                        AbstractC96434fP.A00.remove(FbKeyframesAppStateManager.class.getName());
                    }
                }
            }
            this.A03 = true;
        }
        super.pause();
    }
}
