package p000X;

/* renamed from: X.370, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass370 extends AbstractC83663uX {
    public static final long serialVersionUID = 1;
    public AbstractC38111ku _actualType;
    public int _ordinal;

    private void A02() {
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Operation should not be attempted on ", AnonymousClass001.A0Y(this)));
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0F() {
        A02();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0I(AbstractC38111ku abstractC38111ku) {
        A02();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0J(AbstractC38111ku abstractC38111ku, C38131kw c38131kw, Class cls, AbstractC38111ku[] abstractC38111kuArr) {
        A02();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0L(Object obj) {
        A02();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0M(Object obj) {
        A02();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0N(Object obj) {
        A02();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC38111ku
    public AbstractC38111ku A0O(Object obj) {
        A02();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0Q(StringBuilder sb) {
        sb.append('$');
        sb.append(this._ordinal + 1);
        return sb;
    }

    @Override // p000X.AbstractC38111ku
    public StringBuilder A0R(StringBuilder sb) {
        A0Q(sb);
        return sb;
    }

    @Override // p000X.AbstractC38111ku
    public boolean A0c() {
        return false;
    }

    @Override // p000X.C4F1
    public String A0e() {
        return toString();
    }

    @Override // p000X.AbstractC38111ku
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        A0Q(sbA0k);
        return sbA0k.toString();
    }
}
