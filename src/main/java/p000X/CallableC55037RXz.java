package p000X;

import android.content.Context;
import android.media.MediaCodec;
import java.io.File;
import java.io.IOException;
import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.RXz */
/* loaded from: classes10.dex */
public final class CallableC55037RXz implements Callable {

    /* renamed from: $t */
    public final int f3221$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public CallableC55037RXz(Object obj, Object obj2, String str, int i, int i2) {
        this.f3221$t = i2;
        this.A03 = str;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        C54589RBy c54589RBy;
        Throwable th;
        Exception exc;
        String strA00;
        switch (this.f3221$t) {
            case 0:
                return QVO.A00((Context) this.A01, (QOA) this.A02, this.A03, this.A00);
            case 1:
                try {
                    return QVO.A00((Context) this.A01, (QOA) this.A02, this.A03, this.A00);
                } catch (Throwable unused) {
                    return new QH3(-3);
                }
            case 2:
                Reference reference = (Reference) this.A01;
                Context context = (Context) this.A02;
                int i = this.A00;
                String str = this.A03;
                Context context2 = (Context) reference.get();
                if (context2 != null) {
                    context = context2;
                }
                return AbstractC54061QnR.A00(context, str, i);
            default:
                boolean zAreEqual = false;
                C53778Qax c53778QaxA08 = ((C54044Qmv) this.A01).A08(PfR.A02, this.A03);
                if (c53778QaxA08 != null) {
                    File file = AbstractC50864Ofz.A0e(c53778QaxA08.A04, 0).A04.A01;
                    try {
                        if (file != null) {
                            String canonicalPath = file.getCanonicalPath();
                            String str2 = Pfp.A02.value;
                            C24750yX.A0G(str2, 1);
                            strA00 = C7VD.A00(canonicalPath, str2, false);
                        } else {
                            strA00 = Pfp.A02.value;
                        }
                        zAreEqual = C24750yX.areEqual(strA00, Pfp.A06.value);
                    } catch (IOException e) {
                        QZR qzr = new QZR();
                        QZR.A00(qzr, e);
                        Throwable th2 = qzr.A01;
                        if (th2 != null) {
                            throw new Exception(th2);
                        }
                    }
                }
                C54033Qme c54033Qme = (C54033Qme) this.A02;
                C53980QkI c53980QkI = c54033Qme.A0I;
                QZ6 qz6 = c54033Qme.A08;
                QOL qol = c54033Qme.A0F;
                C24750yX.A0G(qol, 1);
                QSX qsx = qz6.A0E;
                C24750yX.A0G(qsx, 0);
                if (qsx.A2C()) {
                    ByteBuffer byteBuffer = C54588RBx.A0L;
                    InterfaceC55726RnR interfaceC55726RnR = c53980QkI.A04;
                    InterfaceC56077RvR interfaceC56077RvR = c53980QkI.A03;
                    InterfaceC55877RrW rbc = zAreEqual ? new RBC() : c53980QkI.A05;
                    C54588RBx c54588RBx = new C54588RBx();
                    c54588RBx.A08 = qz6;
                    c54588RBx.A01 = qol;
                    c54588RBx.A04 = interfaceC55726RnR;
                    c54588RBx.A02 = interfaceC56077RvR;
                    c54588RBx.A05 = rbc;
                    ByteBuffer byteBuffer2 = C54588RBx.A0L;
                    C24750yX.A0D(byteBuffer2);
                    c54588RBx.A0B = byteBuffer2;
                    c54588RBx.A0C = byteBuffer2;
                    c54588RBx.A0A = new C51345Or9(c54588RBx);
                    c54588RBx.A0D = new ReentrantLock();
                    c54589RBy = c54588RBx;
                } else {
                    ByteBuffer byteBuffer3 = C54589RBy.A0L;
                    InterfaceC55726RnR interfaceC55726RnR2 = c53980QkI.A04;
                    InterfaceC56077RvR interfaceC56077RvR2 = c53980QkI.A03;
                    InterfaceC55877RrW rbc2 = zAreEqual ? new RBC() : c53980QkI.A05;
                    C54589RBy c54589RBy2 = new C54589RBy();
                    c54589RBy2.A0B = qz6;
                    c54589RBy2.A04 = qol;
                    c54589RBy2.A07 = interfaceC55726RnR2;
                    c54589RBy2.A05 = interfaceC56077RvR2;
                    c54589RBy2.A08 = rbc2;
                    c54589RBy2.A01 = new MediaCodec.BufferInfo();
                    c54589RBy2.A0D = C54589RBy.A0L;
                    c54589RBy = c54589RBy2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C54589RBy c54589RBy3 = c54589RBy;
                try {
                    c54589RBy3.AHT(this.A00);
                    return c54589RBy3;
                } finally {
                    if (th != null) {
                    }
                }
        }
    }
}
