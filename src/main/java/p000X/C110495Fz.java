package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* renamed from: X.5Fz */
/* loaded from: classes4.dex */
public final class C110495Fz implements InterfaceC76233en {
    public final List A00 = new CopyOnWriteArrayList();

    @NeverInline
    public C110495Fz() {
    }

    public final void A00(InterfaceC55709RnA interfaceC55709RnA) {
        this.A00.add(AbstractC93734aB.A1C(interfaceC55709RnA));
    }

    @Override // p000X.InterfaceC76233en
    public String getHandlerName() {
        return "VideoRealtimeMqttHandler";
    }

    @Override // p000X.InterfaceC76233en
    public void onMessage(String str, byte[] bArr, int i, long j, Long l) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 1);
        List<Reference> list = this.A00;
        ArrayList arrayListA0t = null;
        for (Reference reference : list) {
            InterfaceC55709RnA interfaceC55709RnA = (InterfaceC55709RnA) reference.get();
            if (interfaceC55709RnA == null) {
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                arrayListA0t.add(reference);
            } else {
                C54520R9h c54520R9h = (C54520R9h) interfaceC55709RnA;
                if (c54520R9h.A01.contains(str)) {
                    Executor executorA0E = C273418w.A0E((C273418w) c54520R9h.A00.A02);
                    if (executorA0E != null) {
                        executorA0E.execute(new RunnableC54969RUz(interfaceC55709RnA, str, bArr, j));
                    } else {
                        interfaceC55709RnA.BQV(str, bArr, j);
                    }
                }
            }
        }
        if (arrayListA0t != null) {
            list.removeAll(arrayListA0t);
        }
    }
}
