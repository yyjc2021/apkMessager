package p000X;

/* renamed from: X.OhJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50937OhJ extends C50936OhI {

    /* renamed from: $t */
    public final int f3069$t;
    public final Object A00;
    public final Object A01;

    public C50937OhJ(Object obj, Object obj2, int i) {
        this.f3069$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C50936OhI
    public Object A00(C127305zB c127305zB) {
        if (1 - this.f3069$t != 0) {
            return ((InterfaceC55616Rld) this.A01).BMd();
        }
        Number number = (Number) ((C50936OhI) this.A01).A00(c127305zB);
        if (number == null) {
            return null;
        }
        return Float.valueOf(number.floatValue() * 2.55f);
    }
}
