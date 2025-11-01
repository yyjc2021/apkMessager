package p000X;

import android.view.View;

/* renamed from: X.2Ia */
/* loaded from: classes2.dex */
public final class C49962Ia implements AnonymousClass488 {
    @Override // p000X.AnonymousClass488
    public float AVu(C2I1 c2i1) {
        C24750yX.A0G(c2i1, 0);
        C42051so c42051so = c2i1.A03;
        if (c42051so == null || (c42051so.A0H & 524288) == 0) {
            return 1.0f;
        }
        return c42051so.A04;
    }

    @Override // p000X.AnonymousClass488
    public float AVv(Object obj) {
        View viewA0I = C18P.A0I(this, obj);
        float scaleX = viewA0I.getScaleX();
        if (scaleX == viewA0I.getScaleY()) {
            return scaleX;
        }
        throw AnonymousClass001.A0T("Tried to get scale of view, but scaleX and scaleY are different");
    }

    @Override // p000X.AnonymousClass488
    public void Crq(Object obj) {
        View viewA0I = C18P.A0I(this, obj);
        viewA0I.setScaleX(1.0f);
        viewA0I.setScaleY(1.0f);
    }

    @Override // p000X.AnonymousClass488
    public void Cvl(Object obj, float f) {
        C24750yX.A0G(obj, 0);
        View viewA02 = obj instanceof View ? (View) obj : C2IU.A02(this, obj);
        viewA02.setScaleX(f);
        viewA02.setScaleY(f);
    }

    @Override // p000X.AnonymousClass488
    public String getName() {
        return "scale";
    }
}
