package p000X;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;

/* renamed from: X.57t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1085257t extends AbstractC65042x3 {
    public static final long serialVersionUID = 1;
    public final int _index;
    public final AbstractC65052x4 _owner;
    public final AbstractC38111ku _type;

    public C1085257t(AbstractC38111ku abstractC38111ku, AbstractC65052x4 abstractC65052x4, C57T c57t, C4BL c4bl, int i) {
        super(c57t, c4bl);
        this._owner = abstractC65052x4;
        this._type = abstractC38111ku;
        this._index = i;
    }

    @Override // p000X.C3K1
    public int A03() {
        return this._owner.A03();
    }

    @Override // p000X.C3K1
    public AbstractC38111ku A04() {
        return this._type;
    }

    @Override // p000X.C3K1
    public Class A05() {
        return this._type._class;
    }

    @Override // p000X.C3K1
    public String A06() {
        return "";
    }

    @Override // p000X.C3K1
    public AnnotatedElement A08() {
        return null;
    }

    @Override // p000X.AbstractC65042x3
    public /* bridge */ /* synthetic */ C3K1 A09(C57T c57t) {
        if (c57t == this.A00) {
            return this;
        }
        AbstractC65052x4 abstractC65052x4 = this._owner;
        int i = this._index;
        abstractC65052x4._paramAnnotations[i] = c57t;
        return abstractC65052x4.A0H(i);
    }

    @Override // p000X.AbstractC65042x3
    public Class A0A() {
        return this._owner.A0A();
    }

    @Override // p000X.AbstractC65042x3
    public Object A0B(Object obj) {
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Cannot call getValue() on constructor parameter of ", this._owner.A0A().getName()));
    }

    @Override // p000X.AbstractC65042x3
    public Member A0D() {
        return this._owner.A0D();
    }

    @Override // p000X.C3K1
    public boolean equals(Object obj) {
        if (obj != this) {
            if (C38991mN.A0M(getClass(), obj)) {
                C1085257t c1085257t = (C1085257t) obj;
                if (!c1085257t._owner.equals(this._owner) || c1085257t._index != this._index) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C3K1
    public int hashCode() {
        return this._owner.hashCode() + this._index;
    }

    @Override // p000X.C3K1
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[parameter #");
        sbA0k.append(this._index);
        sbA0k.append(", annotations: ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
