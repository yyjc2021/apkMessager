package p000X;

import java.util.Arrays;

/* renamed from: X.Rzh */
/* loaded from: classes11.dex */
public final class C56289Rzh implements UAb, InterfaceC60122U8z {
    public InterfaceC60122U8z A00;
    public boolean A01;
    public final UAb A02;

    public C56289Rzh(UAb uAb) {
        this.A02 = uAb;
    }

    public static void A00(Throwable th, Throwable th2) throws Throwable {
        AbstractC47457MiR.A00(th);
        AbstractC57730SuB.A00(new OKR(Arrays.asList(th2, th)));
    }

    @Override // p000X.UAb
    public void BwM() throws Throwable {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        if (this.A00 != null) {
            try {
                this.A02.BwM();
                return;
            } catch (Throwable th) {
                AbstractC47457MiR.A00(th);
                AbstractC57730SuB.A00(th);
                return;
            }
        }
        NullPointerException nullPointerExceptionA0R = AnonymousClass001.A0R("Subscription not set!");
        try {
            UAb uAb = this.A02;
            uAb.CXY(SYY.INSTANCE);
            try {
                uAb.onError(nullPointerExceptionA0R);
            } catch (Throwable th2) {
                A00(th2, nullPointerExceptionA0R);
            }
        } catch (Throwable th3) {
            A00(th3, nullPointerExceptionA0R);
        }
    }

    @Override // p000X.UAb
    public void CHa(Object obj) throws Throwable {
        if (this.A01) {
            return;
        }
        InterfaceC60122U8z interfaceC60122U8z = this.A00;
        if (interfaceC60122U8z == null) {
            this.A01 = true;
            NullPointerException nullPointerExceptionA0R = AnonymousClass001.A0R("Subscription not set!");
            try {
                UAb uAb = this.A02;
                uAb.CXY(SYY.INSTANCE);
                try {
                    uAb.onError(nullPointerExceptionA0R);
                    return;
                } catch (Throwable th) {
                    A00(th, nullPointerExceptionA0R);
                    return;
                }
            } catch (Throwable th2) {
                A00(th2, nullPointerExceptionA0R);
                return;
            }
        }
        if (obj == null) {
            th = AnonymousClass001.A0R("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                interfaceC60122U8z.dispose();
            } catch (Throwable th3) {
                AbstractC47457MiR.A00(th3);
                onError(new OKR(Arrays.asList(th, th3)));
                return;
            }
        } else {
            try {
                this.A02.CHa(obj);
                return;
            } catch (Throwable th4) {
                th = th4;
                AbstractC47457MiR.A00(th);
                try {
                    this.A00.dispose();
                } catch (Throwable th5) {
                    AbstractC47457MiR.A00(th5);
                    onError(new OKR(Arrays.asList(th, th5)));
                    return;
                }
            }
        }
        onError(th);
    }

    @Override // p000X.UAb
    public void CXY(InterfaceC60122U8z interfaceC60122U8z) throws Throwable {
        if (EnumC56292Rzk.A02(this.A00, interfaceC60122U8z)) {
            this.A00 = interfaceC60122U8z;
            try {
                this.A02.CXY(this);
            } catch (Throwable th) {
                AbstractC47457MiR.A00(th);
                this.A01 = true;
                try {
                    interfaceC60122U8z.dispose();
                    AbstractC57730SuB.A00(th);
                } catch (Throwable th2) {
                    A00(th2, th);
                }
            }
        }
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        this.A00.dispose();
    }

    @Override // p000X.UAb
    public void onError(Throwable th) throws Throwable {
        if (this.A01) {
            AbstractC57730SuB.A00(th);
            return;
        }
        this.A01 = true;
        if (this.A00 != null) {
            if (th == null) {
                th = AnonymousClass001.A0R("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.A02.onError(th);
                return;
            } catch (Throwable th2) {
                A00(th2, th);
                return;
            }
        }
        NullPointerException nullPointerExceptionA0R = AnonymousClass001.A0R("Subscription not set!");
        try {
            UAb uAb = this.A02;
            uAb.CXY(SYY.INSTANCE);
            try {
                uAb.onError(new OKR(Arrays.asList(th, nullPointerExceptionA0R)));
            } catch (Throwable th3) {
                AbstractC47457MiR.A00(th3);
                AbstractC57730SuB.A00(new OKR(Arrays.asList(th, nullPointerExceptionA0R, th3)));
            }
        } catch (Throwable th4) {
            AbstractC47457MiR.A00(th4);
            AbstractC57730SuB.A00(new OKR(Arrays.asList(th, nullPointerExceptionA0R, th4)));
        }
    }
}
