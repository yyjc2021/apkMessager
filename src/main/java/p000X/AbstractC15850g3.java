package p000X;

import com.android.internal.os.SomeArgs;

/* renamed from: X.0g3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC15850g3 {
    public static boolean A00;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0g5] */
    public static C15870g5 A00(Object obj) {
        if (!A00) {
            A00 = true;
        }
        try {
            final SomeArgs someArgs = (SomeArgs) obj;
            return new AbstractC15860g4(someArgs) { // from class: X.0g5
                public final SomeArgs A00;

                @Override // p000X.AbstractC15860g4
                public int A01(int i) throws C17860lA {
                    try {
                        return 1 != i ? this.A00.argi2 : this.A00.argi1;
                    } catch (NoClassDefFoundError | NoSuchFieldError e) {
                        String str = String.format("Cannot access SomeArgs int field for %s%d.", AnonymousClass001.A1a("argi", i));
                        AbstractC15890g7.A00.A04(str, e);
                        throw new C17860lA(str, e);
                    }
                }

                @Override // p000X.AbstractC15860g4
                public Object A02() throws C17860lA {
                    try {
                        return this.A00.arg1;
                    } catch (NoClassDefFoundError | NoSuchFieldError e) {
                        String str = String.format("Cannot access SomeArgs obj field for %s%d.", AnonymousClass001.A1a("arg", 1));
                        AbstractC15890g7.A00.A04(str, e);
                        throw new C17860lA(str, e);
                    }
                }

                {
                    this.A00 = someArgs;
                }
            };
        } catch (ClassCastException | Error e) {
            AbstractC15890g7.A00.A0A(e, "Cannot construct linked SomeArgsWrapper for %s", AnonymousClass001.A0Y(obj));
            return null;
        }
    }
}
