package p000X;

/* renamed from: X.Ova, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51568Ova extends C7CJ {
    @Override // p000X.AbstractC50930OhC
    public /* bridge */ /* synthetic */ Object A07(C112065Mx c112065Mx, float f) {
        Object obj;
        C50936OhI c50936OhI = this.A02;
        if (c50936OhI == null) {
            return (f != 1.0f || (obj = c112065Mx.A07) == null) ? c112065Mx.A0E : obj;
        }
        float f2 = c112065Mx.A0A;
        Float f3 = c112065Mx.A06;
        float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
        Object obj2 = c112065Mx.A0E;
        Object obj3 = c112065Mx.A07;
        if (obj3 == null) {
            obj3 = obj2;
        }
        return c50936OhI.A01(obj2, obj3, f2, fFloatValue, f, A04(), this.A01);
    }

    public void A0D(C50936OhI c50936OhI) {
        super.A0C(new C51576Ovi(this, new C53565QOh(), new C127305zB(), c50936OhI));
    }
}
