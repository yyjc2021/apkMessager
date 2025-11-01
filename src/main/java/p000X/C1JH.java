package p000X;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1JH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1JH {
    public final int A00;
    public final InterfaceC76473fO A01;
    public final InterfaceC76473fO A02;
    public final InterfaceC76473fO A03;
    public final boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1JH(InterfaceC76473fO interfaceC76473fO, InterfaceC76473fO interfaceC76473fO2, InterfaceC76473fO interfaceC76473fO3, int i) {
        boolean z;
        boolean z2;
        this.A00 = i;
        this.A03 = interfaceC76473fO;
        this.A02 = interfaceC76473fO2;
        this.A01 = interfaceC76473fO3;
        boolean z3 = false;
        if (interfaceC76473fO2 != null) {
            z = interfaceC76473fO2.size() == 0;
        }
        if (interfaceC76473fO != null) {
            z2 = interfaceC76473fO.size() == 0;
        }
        if (z && z2) {
            z3 = true;
        }
        this.A04 = z3;
    }

    public static C1JH A00(ObjectInputStream objectInputStream, AtomicReference atomicReference) throws IOException {
        int i = objectInputStream.readInt();
        if (atomicReference.get() != null) {
            return null;
        }
        C1JI c1jiA01 = A01(objectInputStream);
        if (atomicReference.get() != null) {
            return null;
        }
        C1JI c1jiA012 = A01(objectInputStream);
        if (atomicReference.get() == null) {
            return new C1JH(c1jiA01, c1jiA012, A01(objectInputStream), i);
        }
        return null;
    }

    public static C1JI A01(ObjectInputStream objectInputStream) throws IOException {
        int i = objectInputStream.readInt();
        if (i <= 0) {
            return null;
        }
        if (i > 40000) {
            throw AnonymousClass001.A0H("Data is corrupted: Sampling size is exceeding the limit");
        }
        C1JI c1ji = new C1JI(i);
        int i2 = 0;
        do {
            c1ji.put(objectInputStream.readInt(), objectInputStream.readInt());
            i2++;
        } while (i2 < i);
        return c1ji;
    }

    public static void A02(InterfaceC76473fO interfaceC76473fO, ObjectOutputStream objectOutputStream) throws IOException {
        if (interfaceC76473fO == null) {
            objectOutputStream.writeInt(0);
            return;
        }
        int iMin = Math.min(interfaceC76473fO.size(), 40000);
        objectOutputStream.writeInt(iMin);
        for (int i = 0; i < iMin; i++) {
            int iKeyAt = interfaceC76473fO.keyAt(i);
            int iValueAt = interfaceC76473fO.valueAt(i);
            objectOutputStream.writeInt(iKeyAt);
            objectOutputStream.writeInt(iValueAt);
        }
    }

    public int A03(int i) {
        int i2;
        int i3;
        InterfaceC76473fO interfaceC76473fO = this.A02;
        if (interfaceC76473fO != null && (i3 = interfaceC76473fO.get(i, -1)) != -1) {
            return i3;
        }
        InterfaceC76473fO interfaceC76473fO2 = this.A03;
        if (interfaceC76473fO2 != null && (i2 = interfaceC76473fO2.get((short) (i >> 16), -1)) != -1) {
            return i2;
        }
        if (this.A04 || this.A00 > 0) {
            return this.A00;
        }
        return -1;
    }
}
