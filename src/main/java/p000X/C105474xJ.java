package p000X;

/* renamed from: X.4xJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C105474xJ implements C4L4 {
    public Object A00;

    @Override // p000X.C4L4
    public void Cvg(C4MK c4mk, AbstractC90784Lo abstractC90784Lo) {
        Object obj = this.A00;
        if (obj instanceof C4L4) {
            ((C4L4) obj).Cvg(c4mk, abstractC90784Lo);
        } else if (obj instanceof AnonymousClass447) {
            c4mk.A0f((AnonymousClass447) obj);
        } else {
            c4mk.A19(String.valueOf(obj));
        }
    }

    @Override // p000X.C4L4
    public void Cvi(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc) {
        Object obj = this.A00;
        if (obj instanceof C4L4) {
            ((C4L4) obj).Cvi(c4mk, abstractC90784Lo, abstractC111145Jc);
        } else if (obj instanceof AnonymousClass447) {
            Cvg(c4mk, abstractC90784Lo);
        }
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        return obj == this || ((obj instanceof C105474xJ) && ((obj2 = this.A00) == (obj3 = ((C105474xJ) obj).A00) || (obj2 != null && obj2.equals(obj3))));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return String.format("[RawValue of type %s]", C38991mN.A07(this.A00));
    }
}
