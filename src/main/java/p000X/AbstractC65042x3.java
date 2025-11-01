package p000X;

import java.io.Serializable;
import java.lang.reflect.Member;

/* renamed from: X.2x3 */
/* loaded from: classes2.dex */
public abstract class AbstractC65042x3 extends C3K1 implements Serializable {
    public static final long serialVersionUID = 1;
    public final transient C57T A00;
    public final transient C4BL A01;

    public AbstractC65042x3(C57T c57t, C4BL c4bl) {
        this.A01 = c4bl;
        this.A00 = c57t;
    }

    public C3K1 A09(C57T c57t) {
        return this;
    }

    public Class A0A() {
        return ((C36q) this)._declaringClass;
    }

    public Object A0B(Object obj) {
        throw C18O.A0S("Cannot get virtual property '", ((C36q) this)._name, "'");
    }

    public String A0C() {
        return AbstractC10760Rg.A0k(A0A().getName(), "#", A06());
    }

    public Member A0D() {
        return null;
    }

    public final void A0E(boolean z) {
        Member memberA0D = A0D();
        if (memberA0D != null) {
            C38991mN.A0J(memberA0D, z);
        }
    }
}
