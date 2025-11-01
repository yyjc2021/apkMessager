package p000X;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.2lH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58972lH {
    public static final C58982lI A02;
    public InputStream A00;
    public OutputStream A01;

    static {
        InterfaceC75433d2 interfaceC75433d2;
        InterfaceC75433d2 interfaceC75433d22;
        try {
            final int i = 1;
            final int i2 = 0;
            final Object objInvoke = C58982lI.A02.invoke(null, C58972lH.class.getName());
            Class<?> cls = objInvoke.getClass();
            final Method declaredMethod = cls.getDeclaredMethod("error", String.class);
            final Method declaredMethod2 = cls.getDeclaredMethod("warn", String.class);
            interfaceC75433d2 = new InterfaceC75433d2(objInvoke, declaredMethod, i2) { // from class: X.3Tv

                /* renamed from: $t */
                public final int f322$t;
                public final Object A00;
                public final Object A01;

                {
                    this.f322$t = i2;
                    if (i2 != 0) {
                        this.A01 = declaredMethod;
                        this.A00 = objInvoke;
                    } else {
                        this.A00 = declaredMethod;
                        this.A01 = objInvoke;
                    }
                }
            };
            interfaceC75433d22 = new InterfaceC75433d2(objInvoke, declaredMethod2, i) { // from class: X.3Tv

                /* renamed from: $t */
                public final int f322$t;
                public final Object A00;
                public final Object A01;

                {
                    this.f322$t = i;
                    if (i != 0) {
                        this.A01 = declaredMethod2;
                        this.A00 = objInvoke;
                    } else {
                        this.A00 = declaredMethod2;
                        this.A01 = objInvoke;
                    }
                }
            };
        } catch (ExceptionInInitializerError | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | InvocationTargetException unused) {
            final int i3 = 0;
            interfaceC75433d2 = new InterfaceC75433d2(i3) { // from class: X.2sr

                /* renamed from: $t */
                public final int f203$t;

                {
                    this.f203$t = i3;
                }
            };
            final int i4 = 1;
            interfaceC75433d22 = new InterfaceC75433d2(i4) { // from class: X.2sr

                /* renamed from: $t */
                public final int f203$t;

                {
                    this.f203$t = i4;
                }
            };
        }
        A02 = new C58982lI(interfaceC75433d2, interfaceC75433d22);
    }

    public C58972lH(InputStream inputStream) {
        this.A01 = null;
        this.A00 = inputStream;
    }

    public void A00(byte[] bArr, int i) {
        int i2;
        C677035f c677035f;
        int i3 = 0;
        while (i3 < i) {
            int i4 = i - i3;
            InputStream inputStream = this.A00;
            if (inputStream != null) {
                try {
                    int i5 = inputStream.read(bArr, i3, i4);
                    if (i5 < 0) {
                        i2 = 4;
                        c677035f = new C677035f();
                    } else if (i5 > 0) {
                        i3 += i5;
                    } else {
                        c677035f = new C677035f(AbstractC10760Rg.A0q("Cannot read. Remote side has closed. Tried to read ", " bytes, but only got ", AbstractC50862Ofx.A00(22), i, i3));
                        i2 = 0;
                    }
                } catch (IOException e) {
                    C677035f c677035f2 = new C677035f(e);
                    c677035f2.type_ = 0;
                    throw c677035f2;
                }
            } else {
                i2 = 1;
                c677035f = new C677035f("Cannot read from null inputStream");
            }
            c677035f.type_ = i2;
            throw c677035f;
        }
    }

    public void A01(byte[] bArr, int i) throws IOException {
        OutputStream outputStream = this.A01;
        if (outputStream == null) {
            C677035f c677035f = new C677035f("Cannot write to null outputStream");
            c677035f.type_ = 1;
            throw c677035f;
        }
        try {
            outputStream.write(bArr, 0, i);
        } catch (IOException e) {
            C677035f c677035f2 = new C677035f(e);
            c677035f2.type_ = 0;
            throw c677035f2;
        }
    }

    public C58972lH(int i) {
    }

    public C58972lH() {
        this.A00 = null;
        this.A01 = null;
    }
}
