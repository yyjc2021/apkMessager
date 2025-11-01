package p000X;

/* renamed from: X.0Ko */
/* loaded from: classes.dex */
public abstract class AbstractC09410Ko extends C0MS implements C0K8 {
    public final boolean syntheticJavaProperty;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC09410Ko) {
                C0MS c0ms = (C0MS) obj;
                if (!getOwner().equals(c0ms.getOwner()) || !this.name.equals(c0ms.name) || !this.signature.equals(c0ms.signature) || !C24750yX.areEqual(this.receiver, c0ms.receiver)) {
                }
            } else if (obj instanceof C0K8) {
                return obj.equals(compute());
            }
            return false;
        }
        return true;
    }

    public AbstractC09410Ko(Class cls, Object obj, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = false;
    }

    @Override // p000X.C0MS
    /* renamed from: A00 */
    public C0K8 getReflected() {
        if (this.syntheticJavaProperty) {
            throw AnonymousClass001.A0q("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (C0K8) super.getReflected();
    }

    @Override // p000X.C0MS
    public C0LB compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + this.name.hashCode()) * 31) + this.signature.hashCode();
    }

    public String toString() {
        C0LB c0lbCompute = compute();
        return c0lbCompute != this ? c0lbCompute.toString() : AbstractC10760Rg.A0k("property ", this.name, " (Kotlin reflection is not available)");
    }
}
