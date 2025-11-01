package p000X;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* renamed from: X.1JR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1JR extends C45D {
    public final long A00;
    public final InterfaceC93404Za A01;
    public final InterfaceC93404Za A02;

    public C1JR(InterfaceC93404Za interfaceC93404Za, InterfaceC93404Za interfaceC93404Za2, long j) {
        this.A00 = j;
        this.A02 = interfaceC93404Za;
        this.A01 = interfaceC93404Za2;
    }

    public static C1HX A00(ObjectInputStream objectInputStream) throws IOException {
        int i = objectInputStream.readInt();
        if (i <= 0) {
            return null;
        }
        if (i > 40000) {
            throw AnonymousClass001.A0H("Data is corrupted: Metadata config size is exceeding the limit");
        }
        C1HX c1hx = new C1HX(i);
        int i2 = 0;
        do {
            c1hx.put(objectInputStream.readInt(), objectInputStream.readLong());
            i2++;
        } while (i2 < i);
        return c1hx;
    }

    public static void A01(InterfaceC93404Za interfaceC93404Za, ObjectOutputStream objectOutputStream) throws IOException {
        if (interfaceC93404Za == null) {
            objectOutputStream.writeInt(0);
            return;
        }
        int iMin = Math.min(interfaceC93404Za.size(), 40000);
        objectOutputStream.writeInt(iMin);
        for (int i = 0; i < iMin; i++) {
            int iKeyAt = interfaceC93404Za.keyAt(i);
            long jValueAt = interfaceC93404Za.valueAt(i);
            objectOutputStream.writeInt(iKeyAt);
            objectOutputStream.writeLong(jValueAt);
        }
    }

    @Override // p000X.C45D
    public int A02() {
        InterfaceC93404Za interfaceC93404Za = this.A02;
        int size = interfaceC93404Za != null ? 0 + interfaceC93404Za.size() : 0;
        InterfaceC93404Za interfaceC93404Za2 = this.A01;
        return interfaceC93404Za2 != null ? size + interfaceC93404Za2.size() : size;
    }

    @Override // p000X.C45D
    public long A03(int i) {
        int iIndexOfKey;
        InterfaceC93404Za interfaceC93404Za = this.A01;
        return ((interfaceC93404Za == null || (iIndexOfKey = interfaceC93404Za.indexOfKey(i)) < 0) && ((interfaceC93404Za = this.A02) == null || (iIndexOfKey = interfaceC93404Za.indexOfKey((short) (i >> 16))) < 0)) ? this.A00 : interfaceC93404Za.valueAt(iIndexOfKey);
    }

    @Override // p000X.C45D
    public void A04(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeByte(2);
        objectOutputStream.writeLong(this.A00);
        A01(this.A02, objectOutputStream);
        A01(this.A01, objectOutputStream);
    }
}
