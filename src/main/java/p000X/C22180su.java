package p000X;

/* renamed from: X.0su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22180su implements InterfaceC09590Lo {
    public final float A00;
    public final float A01;

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ boolean A00(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    @Override // p000X.InterfaceC09590Lo
    public /* bridge */ /* synthetic */ Comparable AmC() {
        return Float.valueOf(this.A00);
    }

    @Override // p000X.InterfaceC09590Lo
    public /* bridge */ /* synthetic */ Comparable BF9() {
        return Float.valueOf(this.A01);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C22180su)) {
            return false;
        }
        if (isEmpty() && ((C22180su) obj).isEmpty()) {
            return true;
        }
        C22180su c22180su = (C22180su) obj;
        return this.A01 == c22180su.A01 && this.A00 == c22180su.A00;
    }

    @Override // p000X.InterfaceC09590Lo
    public boolean isEmpty() {
        return this.A01 > this.A00;
    }

    public C22180su(float f, float f2) {
        this.A01 = f;
        this.A00 = f2;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.floatToIntBits(this.A01) * 31) + Float.floatToIntBits(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A01);
        sbA0k.append("..");
        sbA0k.append(this.A00);
        return sbA0k.toString();
    }
}
