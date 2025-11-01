package p000X;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;

/* renamed from: X.79T */
/* loaded from: classes4.dex */
public abstract class C79T extends C7JD implements InterfaceC162237iP {
    public InterfaceC162237iP A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        Class cls = this instanceof C6QA ? C6QB.class : this instanceof C6QD ? C6QE.class : this instanceof C6QH ? C6QI.class : this instanceof C6YI ? C6YK.class : C6YL.class;
        this.A00 = C6Q8.A01(cls, byteBuffer, i, 0);
        float[] fArrA05 = C6Q8.A05(byteBuffer, i, 2);
        if (fArrA05 != null) {
            ((C7Pn) this).A00 = fArrA05;
            Object[] objArrA06 = C6Q8.A06(cls, byteBuffer, i, 1);
            if (objArrA06 == null) {
                if (this.A00 == null) {
                    return;
                }
                objArrA06 = (Object[]) Array.newInstance((Class<?>) cls, 1);
                objArrA06[0] = this.A00;
            }
            ((C7JD) this).A00 = objArrA06;
            C7QW[] c7qwArr = (C7QW[]) C6Q8.A06(C6QG.class, byteBuffer, i, 3);
            if (c7qwArr != null) {
                this.A01 = c7qwArr;
            }
        }
    }
}
