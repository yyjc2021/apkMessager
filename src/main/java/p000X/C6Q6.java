package p000X;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6Q6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Q6 extends AbstractC57168Sha implements InterfaceC162237iP {
    public C58364TBq[] A00;
    public AbstractC57168Sha[] A01;
    public byte[] A02;
    public String[] A03;

    public void A00(C6Q5 c6q5) {
        List arrayList = c6q5.A01;
        if (arrayList == null) {
            arrayList = new ArrayList();
            c6q5.A01 = arrayList;
        }
        arrayList.add(this);
        C58364TBq[] c58364TBqArr = this.A00;
        if (c58364TBqArr != null) {
            for (C58364TBq c58364TBq : c58364TBqArr) {
                List arrayList2 = c6q5.A00;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    c6q5.A00 = arrayList2;
                }
                arrayList2.add(c58364TBq);
            }
        }
        byte[] bArr = this.A02;
        if (bArr != null) {
            byte[] bArr2 = c6q5.A03;
            if (bArr2 != null) {
                int length = bArr.length;
                int length2 = bArr2.length;
                int i = 0;
                if (length > length2) {
                    while (i < length2) {
                        bArr[i] = bArr[i] > bArr2[i] ? bArr[i] : bArr2[i];
                        i++;
                    }
                    c6q5.A03 = bArr;
                } else if (length < length2) {
                    while (i < length) {
                        bArr2[i] = bArr[i] > bArr2[i] ? bArr[i] : bArr2[i];
                        i++;
                    }
                }
            } else {
                c6q5.A03 = bArr;
            }
        }
        AbstractC57168Sha[] abstractC57168ShaArr = this.A01;
        if (abstractC57168ShaArr != null) {
            for (AbstractC57168Sha abstractC57168Sha : abstractC57168ShaArr) {
                ((C6Q6) abstractC57168Sha).A00(c6q5);
            }
        }
        ((C6Q9) super.A02).A03(c6q5, this, this.A03);
        this.A00 = null;
        this.A01 = null;
        this.A02 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        Sf3 sf3;
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        if (iA00 != 0) {
            InterfaceC162237iP interfaceC162237iP = (InterfaceC162237iP) C6Q7.class.newInstance();
            interfaceC162237iP.AMd(iA00, byteBuffer);
            sf3 = interfaceC162237iP;
        } else {
            sf3 = null;
        }
        Sf3 sf32 = sf3;
        if (sf32 == null) {
            throw AnonymousClass001.A0L("size cannot be null");
        }
        super.A03 = sf32;
        int iA002 = C6Q8.A00(byteBuffer, i, 1);
        super.A01 = iA002 != 0 ? byteBuffer.getFloat(iA002) : 0.0f;
        int iA003 = C6Q8.A00(byteBuffer, i, 2);
        super.A00 = iA003 != 0 ? byteBuffer.getFloat(iA003) : 0.0f;
        AbstractC56263RzF abstractC56263RzF = (AbstractC56263RzF) C6Q8.A01(C6Q9.class, byteBuffer, i, 4);
        if (abstractC56263RzF == null) {
            throw AnonymousClass001.A0L("root layer cannot be null");
        }
        super.A02 = abstractC56263RzF;
        this.A00 = (C58364TBq[]) C6Q8.A06(C6QL.class, byteBuffer, i, 5);
        this.A01 = (AbstractC57168Sha[]) C6Q8.A06(C6Q6.class, byteBuffer, i, 6);
        this.A03 = C6Q8.A07(byteBuffer, i, 7);
        this.A02 = C6Q8.A04(byteBuffer, i, 9);
        this.A04 = (SgE[]) C6Q8.A06(C6QM.class, byteBuffer, i, 10);
    }
}
