package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TZi */
/* loaded from: classes11.dex */
public final class C58609TZi implements ECC {
    public C56376S3v A00;
    public C56376S3v A01;
    public Throwable A02;
    public final C59904Tzd A03;
    public final Object A04;
    public final Function0 A05;

    public C58609TZi(Function0 function0) {
        this.A05 = function0;
        this.A04 = AnonymousClass001.A0S();
        this.A03 = new C59904Tzd(0);
        this.A00 = new C56376S3v(16);
        this.A01 = new C56376S3v(16);
    }

    @Override // p000X.ECC
    public Object DLs(InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        int i;
        int i2;
        Function0 function0;
        int i3;
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        C57122Ser c57122Ser = new C57122Ser();
        c57122Ser.A00 = function1;
        c57122Ser.A01 = c42811uK;
        C0CN c0cn = new C0CN();
        c0cn.element = -1;
        Object obj = this.A04;
        synchronized (obj) {
            Throwable th = this.A02;
            if (th != null) {
                c42811uK.resumeWith(new C0AK(th));
            } else {
                C59904Tzd c59904Tzd = this.A03;
                do {
                    i = c59904Tzd.get();
                    i2 = i + 1;
                } while (!c59904Tzd.compareAndSet(i, i2));
                boolean z = (134217727 & i2) == 1;
                c0cn.element = (i2 >>> 27) & 15;
                this.A00.A06(c57122Ser);
                c42811uK.BUr(new C59824TyG(2, this, c0cn, c57122Ser));
                if (z && (function0 = this.A05) != null) {
                    try {
                        function0.invoke();
                    } catch (Throwable th2) {
                        synchronized (obj) {
                            if (this.A02 == null) {
                                this.A02 = th2;
                                C56376S3v c56376S3v = this.A00;
                                Object[] objArr = c56376S3v.A01;
                                int i4 = c56376S3v.A00;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    InterfaceC89104Dm interfaceC89104Dm = ((C57122Ser) objArr[i5]).A01;
                                    if (interfaceC89104Dm != null) {
                                        interfaceC89104Dm.resumeWith(new C0AK(th2));
                                    }
                                }
                                this.A00.A04();
                                do {
                                    i3 = c59904Tzd.get();
                                } while (!c59904Tzd.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                            }
                        }
                    }
                }
            }
        }
        return c42811uK.A0F();
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        return AbstractC56225RyY.A0u(obj, this, function2);
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return C0AQ.A00(this, c0lo);
    }

    @Override // p000X.C0LZ
    public /* synthetic */ C0LO getKey() {
        return ECC.A00;
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        return C0AQ.A01(this, c0lo);
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        return C0AQ.A02(this, interfaceC09530Lf);
    }

    public C58609TZi() {
        this(null);
    }
}
