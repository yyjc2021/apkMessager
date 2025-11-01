package p000X;

import android.view.Choreographer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class K2I implements ECC {
    public Choreographer A00;
    public C44063Kq2 A01;

    /* JADX WARN: Removed duplicated region for block: B:49:0x004e  */
    @Override // p000X.ECC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DLs(InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C43772Kku c43772Kku;
        C44063Kq2 c44063Kq2 = this.A01;
        if (c44063Kq2 == null) {
            C0LZ c0lz = interfaceC09350Kg.getContext().get(C17K.A00);
            c44063Kq2 = c0lz instanceof C44063Kq2 ? (C44063Kq2) c0lz : null;
        }
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        ChoreographerFrameCallbackC42173Jys choreographerFrameCallbackC42173Jys = new ChoreographerFrameCallbackC42173Jys(this, function1, c42811uK);
        if (c44063Kq2 != null) {
            Choreographer choreographer = c44063Kq2.A05;
            if (C24750yX.areEqual(choreographer, this.A00)) {
                synchronized (c44063Kq2.A08) {
                    c44063Kq2.A01.add(choreographerFrameCallbackC42173Jys);
                    if (!c44063Kq2.A02) {
                        c44063Kq2.A02 = true;
                        choreographer.postFrameCallback(c44063Kq2.A07);
                    }
                }
                c43772Kku = new C43772Kku(7, c44063Kq2, choreographerFrameCallbackC42173Jys);
            } else {
                this.A00.postFrameCallback(choreographerFrameCallbackC42173Jys);
                c43772Kku = new C43772Kku(8, this, choreographerFrameCallbackC42173Jys);
            }
        }
        c42811uK.BUr(c43772Kku);
        return c42811uK.A0F();
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        C24750yX.A0G(function2, 2);
        return function2.invoke(obj, this);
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
