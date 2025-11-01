package p000X;

import java.util.Collections;

/* renamed from: X.600, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass600 extends AbstractC50930OhC {
    public final Object A00;

    public AnonymousClass600(C50936OhI c50936OhI, Object obj) {
        super(Collections.emptyList());
        A0C(c50936OhI);
        this.A00 = obj;
    }

    @Override // p000X.AbstractC50930OhC
    public float A03() {
        return 1.0f;
    }

    @Override // p000X.AbstractC50930OhC
    public Object A06() {
        C50936OhI c50936OhI = this.A02;
        Object obj = this.A00;
        float f = this.A01;
        return c50936OhI.A01(obj, obj, 0.0f, 0.0f, f, f, f);
    }

    @Override // p000X.AbstractC50930OhC
    public Object A07(C112065Mx c112065Mx, float f) {
        return A06();
    }

    @Override // p000X.AbstractC50930OhC
    public void A09() {
        if (this.A02 != null) {
            super.A09();
        }
    }

    @Override // p000X.AbstractC50930OhC
    public void A0A(float f) {
        this.A01 = f;
    }
}
