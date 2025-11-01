package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.354, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass354 extends C45D {
    public C1JH A00;

    @NeverInline
    public static AnonymousClass354 A00(ObjectInputStream objectInputStream, AtomicReference atomicReference) throws IOException {
        C1JH c1jhA00 = C1JH.A00(objectInputStream, atomicReference);
        if (c1jhA00 == null) {
            return null;
        }
        AnonymousClass354 anonymousClass354 = new AnonymousClass354();
        anonymousClass354.A00 = c1jhA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass354;
    }

    @Override // p000X.C45D
    public int A02() {
        C1JH c1jh = this.A00;
        InterfaceC76473fO interfaceC76473fO = c1jh.A03;
        int size = interfaceC76473fO != null ? 1 + interfaceC76473fO.size() : 1;
        InterfaceC76473fO interfaceC76473fO2 = c1jh.A02;
        return interfaceC76473fO2 != null ? size + interfaceC76473fO2.size() : size;
    }

    @Override // p000X.C45D
    public long A03(int i) {
        return this.A00.A03(i);
    }

    @Override // p000X.C45D
    public void A04(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeByte(1);
        C1JH c1jh = this.A00;
        objectOutputStream.writeInt(c1jh.A00);
        C1JH.A02(c1jh.A03, objectOutputStream);
        C1JH.A02(c1jh.A02, objectOutputStream);
        C1JH.A02(c1jh.A01, objectOutputStream);
    }
}
