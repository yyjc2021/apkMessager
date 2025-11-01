package p000X;

/* renamed from: X.1al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC32811al {
    public static C32541aD A00(String str, String str2) {
        final C32901ax c32901ax = new C32901ax(str, str2);
        C32551aE c32551aE = new C32551aE(C4AT.class, new Class[0]);
        c32551aE.A01 = 1;
        c32551aE.A02 = new InterfaceC89484Fk(c32901ax) { // from class: X.1ay
            public final Object A00;

            {
                this.A00 = c32901ax;
            }

            @Override // p000X.InterfaceC89484Fk
            public Object AJE(C49Z c49z) {
                return this.A00;
            }
        };
        return c32551aE.A00();
    }
}
