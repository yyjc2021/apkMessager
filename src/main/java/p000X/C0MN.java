package p000X;

/* renamed from: X.0MN */
/* loaded from: classes.dex */
public abstract class C0MN extends C0MS implements C0K0, C0RP {
    public final int arity;
    public final int flags;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0MN) {
                C0MN c0mn = (C0MN) obj;
                if (!this.name.equals(c0mn.name) || !this.signature.equals(c0mn.signature) || this.flags != c0mn.flags || this.arity != c0mn.arity || !C24750yX.areEqual(this.receiver, c0mn.receiver) || !C24750yX.areEqual(getOwner(), c0mn.getOwner())) {
                }
            } else if (obj instanceof C0K0) {
                return obj.equals(compute());
            }
            return false;
        }
        return true;
    }

    public C0MN(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }

    @Override // p000X.C0MS
    public C0LB computeReflected() {
        return this;
    }

    @Override // p000X.C0RP
    public int getArity() {
        return this.arity;
    }

    @Override // p000X.C0MS
    public C0K0 getReflected() {
        return (C0K0) super.getReflected();
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + this.name.hashCode()) * 31) + this.signature.hashCode();
    }

    @Override // p000X.C0K0
    public boolean isExternal() {
        ((C0K0) super.getReflected()).isExternal();
        throw null;
    }

    @Override // p000X.C0K0
    public boolean isInfix() {
        ((C0K0) super.getReflected()).isInfix();
        throw null;
    }

    @Override // p000X.C0K0
    public boolean isInline() {
        ((C0K0) super.getReflected()).isInline();
        throw null;
    }

    @Override // p000X.C0K0
    public boolean isOperator() {
        ((C0K0) super.getReflected()).isOperator();
        throw null;
    }

    @Override // p000X.C0MS, p000X.C0LB
    public boolean isSuspend() {
        ((C0K0) super.getReflected()).isSuspend();
        throw null;
    }

    public String toString() {
        C0LB c0lbCompute = compute();
        if (c0lbCompute != this) {
            return c0lbCompute.toString();
        }
        String str = this.name;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : AbstractC10760Rg.A0k("function ", str, " (Kotlin reflection is not available)");
    }

    @Override // p000X.C0MS
    public /* bridge */ /* synthetic */ C0LB getReflected() {
        return super.getReflected();
    }
}
