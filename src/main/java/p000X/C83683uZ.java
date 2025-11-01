package p000X;

/* renamed from: X.3uZ */
/* loaded from: classes3.dex */
public final class C83683uZ extends AbstractC83663uX {
    public static final long serialVersionUID = 1;
    public AbstractC38111ku _referencedType;

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0F() {
        return this;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku) {
        return this;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        return null;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0L(Object obj) {
        return this;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0M(Object obj) {
        return this;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0N(Object obj) {
        return this;
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0O(Object obj) {
        return this;
    }

    @Override // p000X.C4F1, p000X.AbstractC38111ku
    public C38131kw A0P() {
        AbstractC38111ku abstractC38111ku = this._referencedType;
        return abstractC38111ku != null ? abstractC38111ku.A0P() : this._bindings;
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0Q(StringBuilder sb) {
        AbstractC38111ku abstractC38111ku = this._referencedType;
        return abstractC38111ku != null ? abstractC38111ku.A0Q(sb) : sb;
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0R(StringBuilder sb) {
        AbstractC38111ku abstractC38111ku = this._referencedType;
        if (abstractC38111ku != null) {
            return abstractC38111ku.A0Q(sb);
        }
        sb.append("?");
        return sb;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0c() {
        return false;
    }

    @Override // p000X.AbstractC38111ku
    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(40);
        sbA0l.append("[recursive type; ");
        AbstractC38111ku abstractC38111ku = this._referencedType;
        return AnonymousClass001.A0e(abstractC38111ku == null ? "UNRESOLVED" : abstractC38111ku._class.getName(), sbA0l);
    }
}
