package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C0AQ;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0LO;
import p000X.C0LZ;
import p000X.C22460Am0;
import p000X.C42811uK;
import p000X.C58390TCq;
import p000X.C59830TyM;
import p000X.ECC;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;

/* loaded from: classes11.dex */
public final class PausableMonotonicFrameClock implements ECC {
    public C58390TCq A00;
    public ECC A01;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    @Override // p000X.ECC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DLs(InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C22460Am0 c22460Am0;
        boolean z;
        if (C22460Am0.A02(7, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 7);
            }
        }
        Object obj = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C58390TCq c58390TCq = this.A00;
            c22460Am0.A01 = function1;
            c22460Am0.A00 = 1;
            synchronized (c58390TCq.A03) {
                z = c58390TCq.A02;
            }
            if (!z) {
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c22460Am0);
                synchronized (c58390TCq.A03) {
                    c58390TCq.A00.add(c42811uKA0w);
                }
                c42811uKA0w.BUr(new C59830TyM(c42811uKA0w, c58390TCq, 15));
                Object objA0F = c42811uKA0w.A0F();
                if (objA0F != c0ay) {
                    objA0F = C0Es.A00;
                }
                if (objA0F != c0ay) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        function1 = (Function1) c22460Am0.A01;
        C0AX.A01(obj);
        ECC ecc = this.A01;
        c22460Am0.A01 = null;
        c22460Am0.A00 = 2;
        Object objDLs = ecc.DLs(c22460Am0, function1);
        return objDLs != c0ay ? objDLs : c0ay;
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
}
