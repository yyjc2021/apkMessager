package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QJ extends C7Se implements InterfaceC162237iP {
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        Object[] objArr;
        Object obj;
        C79T c79t = (C79T) C6Q8.A01(C6QH.class, byteBuffer, i, 0);
        C79T c79t2 = (C79T) C6Q8.A01(C6QH.class, byteBuffer, i, 1);
        if (c79t != null && c79t2 != null) {
            Object obj2 = c79t.A00;
            if (obj2 == null || (obj = c79t2.A00) == null) {
                Object[] objArr2 = ((C7JD) c79t).A00;
                if (objArr2 != null && (objArr = ((C7JD) c79t2).A00) != null) {
                    C6QI[] c6qiArr = (C6QI[]) objArr2;
                    int length = c6qiArr.length;
                    C6YK[] c6ykArr = new C6YK[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        C58929TfC[] c58929TfCArr = {c6qiArr[i2], ((C6QI[]) objArr)[i2]};
                        C6YK c6yk = new C6YK();
                        c6yk.A01 = c58929TfCArr;
                        c6yk.A00 = 2;
                        c6ykArr[i2] = c6yk;
                    }
                    float[] fArr = ((C7Pn) c79t).A00;
                    C7QW[] c7qwArr = c79t.A01;
                    C6YI c6yi = new C6YI();
                    ((C7JD) c6yi).A00 = c6ykArr;
                    ((C7Pn) c6yi).A00 = fArr;
                    c6yi.A01 = c7qwArr;
                    this.A02 = c6yi;
                }
            } else {
                C58929TfC[] c58929TfCArr2 = {(C58929TfC) obj2, (C58929TfC) obj};
                C56268RzK c56268RzK = new C56268RzK();
                c56268RzK.A01 = c58929TfCArr2;
                c56268RzK.A00 = 2;
                this.A01 = c56268RzK;
            }
        }
        C79T c79t3 = (C79T) C6Q8.A01(C6QA.class, byteBuffer, i, 2);
        if (c79t3 != null) {
            this.A07 = (C158687cO) c79t3.A00;
            if (((C7JD) c79t3).A00 != null) {
                this.A05 = c79t3;
            }
        }
        C79T c79t4 = (C79T) C6Q8.A01(C6QA.class, byteBuffer, i, 3);
        if (c79t4 != null) {
            this.A06 = (C158687cO) c79t4.A00;
            if (((C7JD) c79t4).A00 != null) {
                this.A04 = c79t4;
            }
        }
        int iA00 = C6Q8.A00(byteBuffer, i, 4);
        this.A00 = iA00 != 0 ? byteBuffer.get(iA00) : (byte) 0;
        C79T c79t5 = (C79T) C6Q8.A01(C6YI.class, byteBuffer, i, 5);
        if (c79t5 != null) {
            this.A01 = (C56268RzK) c79t5.A00;
            if (((C7JD) c79t5).A00 != null) {
                this.A02 = c79t5;
            }
        }
        C79T c79t6 = (C79T) C6Q8.A01(C6YJ.class, byteBuffer, i, 6);
        if (c79t6 != null) {
            this.A08 = (C58928TfB) c79t6.A00;
            if (((C7JD) c79t6).A00 != null) {
                this.A03 = c79t6;
            }
        }
    }
}
