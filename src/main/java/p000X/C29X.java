package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.29X */
/* loaded from: classes2.dex */
public class C29X {
    public static final C29Y A02 = new C29Y(null, null);
    public final C29X A00;
    public final InterfaceC75743dY A01;

    public C29X(C29X c29x, InterfaceC75743dY interfaceC75743dY) {
        this.A00 = c29x;
        this.A01 = interfaceC75743dY;
    }

    public final C29X A00(C29X c29x) {
        if (c29x == null) {
            return this;
        }
        C29X c29x2 = this;
        if (this == A02) {
            c29x2 = null;
        }
        return new C29X(c29x2, c29x) { // from class: X.2Fe
            public final C29X A00;
            public final C29X A01;

            public C49282Fe(C29X c29x22, C29X c29x3) {
                super(c29x22, null);
                this.A00 = c29x22;
                this.A01 = c29x3;
            }

            @Override // p000X.C29X
            public void A02(Function1 function1) {
                C29X c29x3 = this.A00;
                if (c29x3 != null) {
                    c29x3.A02(function1);
                }
                this.A01.A02(function1);
            }

            @Override // p000X.C29X
            public boolean equals(Object obj) {
                if (this != obj) {
                    if (obj instanceof C49282Fe) {
                        C49282Fe c49282Fe = (C49282Fe) obj;
                        if (!C24750yX.areEqual(this.A00, c49282Fe.A00) || !C24750yX.areEqual(this.A01, c49282Fe.A01)) {
                        }
                    }
                    return false;
                }
                return true;
            }

            @Override // p000X.C29X
            public int hashCode() {
                return C18N.A07(this.A01, AnonymousClass001.A00(this.A00) * 31);
            }

            public String toString() {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("CombinedStyle(first=");
                sbA0k.append(this.A00);
                sbA0k.append(", second=");
                return AnonymousClass001.A0a(this.A01, sbA0k);
            }
        };
    }

    public final void A01(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        A02(new C61882rI(1, c41681s6, anonymousClass205));
    }

    public void A02(Function1 function1) {
        C29X c29x = this.A00;
        if (c29x != null) {
            c29x.A02(function1);
        }
        InterfaceC75743dY interfaceC75743dY = this.A01;
        if (interfaceC75743dY != null) {
            function1.invoke(interfaceC75743dY);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C29X c29x = (C29X) obj;
                if (!C24750yX.areEqual(this.A00, c29x.A00) || !C24750yX.areEqual(this.A01, c29x.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass001.A03(this.A00) * 31;
        InterfaceC75743dY interfaceC75743dY = this.A01;
        return iA03 + (interfaceC75743dY != null ? interfaceC75743dY.hashCode() : 0);
    }
}
