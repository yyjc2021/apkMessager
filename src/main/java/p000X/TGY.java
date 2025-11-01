package p000X;

/* loaded from: classes11.dex */
public final class TGY {
    public final Object A00;
    public final boolean A01;

    public TGY(boolean z, Object obj) {
        this.A01 = z;
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            TGY tgy = (TGY) obj;
            if (this.A01 != tgy.A01) {
                return false;
            }
            Object obj2 = this.A00;
            Object obj3 = tgy.A00;
            if (obj2 != null) {
                return obj2.equals(obj3);
            }
            if (obj3 != null) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return ((this.A01 ? 1 : 0) * 31) + AnonymousClass001.A03(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GeneratorValue{done=");
        sbA0k.append(this.A01);
        sbA0k.append(AnonymousClass000.A00(89));
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }
}
