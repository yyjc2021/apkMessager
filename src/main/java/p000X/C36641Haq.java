package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Haq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36641Haq implements InterfaceC44372Kva {
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ AtomicReference A01;

    @NeverInline
    public C36641Haq(C2JG c2jg, AtomicReference atomicReference) {
        this.A01 = atomicReference;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC44372Kva
    public final void CHX(C36611HaM c36611HaM) {
        this.A01.set(c36611HaM);
        this.A00.A05(C43850KmM.A00);
    }
}
