package p000X;

import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.1aD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32541aD {
    public final int A00;
    public final int A01;
    public final InterfaceC89484Fk A02;
    public final Set A03;
    public final Set A04;
    public final Set A05;

    public C32541aD(InterfaceC89484Fk interfaceC89484Fk, Set set, Set set2, Set set3, int i, int i2) {
        this.A04 = Collections.unmodifiableSet(set);
        this.A03 = Collections.unmodifiableSet(set2);
        this.A00 = i;
        this.A01 = i2;
        this.A02 = interfaceC89484Fk;
        this.A05 = Collections.unmodifiableSet(set3);
    }

    public static C32541aD A00(Class cls, final Object obj, Class... clsArr) {
        C32551aE c32551aE = new C32551aE(cls, clsArr);
        c32551aE.A02 = new InterfaceC89484Fk(obj) { // from class: X.1aF
            public final Object A00;

            {
                this.A00 = obj;
            }

            @Override // p000X.InterfaceC89484Fk
            public Object AJE(C49Z c49z) {
                return this.A00;
            }
        };
        return c32551aE.A00();
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("Component<");
        sbA0o.append(Arrays.toString(this.A04.toArray()));
        sbA0o.append(">{");
        sbA0o.append(this.A00);
        sbA0o.append(", type=");
        sbA0o.append(this.A01);
        sbA0o.append(", deps=");
        sbA0o.append(Arrays.toString(this.A03.toArray()));
        return C18O.A0n(sbA0o);
    }
}
