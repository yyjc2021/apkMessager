package p000X;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Map;

/* renamed from: X.4CY, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4CY implements InterfaceC76763fz {
    public static final long serialVersionUID = 1;

    @Override // p000X.InterfaceC76763fz
    public C39311nH A3o() {
        SoftReference softReference;
        C39311nH c39311nH;
        ThreadLocal threadLocal = C39301nG.A01;
        Reference reference = (Reference) threadLocal.get();
        if (reference != null && (c39311nH = (C39311nH) reference.get()) != null) {
            return c39311nH;
        }
        C39311nH c39311nH2 = new C39311nH();
        C77513is c77513is = C39301nG.A00;
        if (c77513is != null) {
            ReferenceQueue referenceQueue = c77513is.A00;
            softReference = new SoftReference(c39311nH2, referenceQueue);
            Map map = c77513is.A01;
            map.put(softReference, AnonymousClass001.A0K());
            while (true) {
                Reference referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    break;
                }
                map.remove(referencePoll);
            }
        } else {
            softReference = new SoftReference(c39311nH2);
        }
        threadLocal.set(softReference);
        return c39311nH2;
    }
}
