package p000X;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.5yX */
/* loaded from: classes4.dex */
public final class C126955yX extends C4MX {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A03 = AtomicReferenceFieldUpdater.newUpdater(C126955yX.class, Object.class, "_disposer$volatile");
    public InterfaceC76093eU A00;
    public final InterfaceC89104Dm A01;
    public final /* synthetic */ C126945yW A02;
    public volatile /* synthetic */ Object _disposer$volatile;

    public C126955yX(C126945yW c126945yW, InterfaceC89104Dm interfaceC89104Dm) {
        this.A02 = c126945yW;
        this.A01 = interfaceC89104Dm;
    }

    @Override // p000X.C4MX
    public void A06(Throwable th) {
        if (th != null) {
            InterfaceC89104Dm interfaceC89104Dm = this.A01;
            if (C42811uK.A02(new C42821uL(th, false), null, (C42811uK) interfaceC89104Dm) != null) {
                interfaceC89104Dm.AHA();
                C126965yY c126965yY = (C126965yY) A03.get(this);
                if (c126965yY != null) {
                    c126965yY.A00();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C126945yW.A01;
        C126945yW c126945yW = this.A02;
        if (atomicIntegerFieldUpdater.decrementAndGet(c126945yW) == 0) {
            InterfaceC89104Dm interfaceC89104Dm2 = this.A01;
            C4BV[] c4bvArr = c126945yW.A00;
            ArrayList arrayList = new ArrayList(c4bvArr.length);
            for (C4BV c4bv : c4bvArr) {
                arrayList.add(c4bv.AfG());
            }
            interfaceC89104Dm2.resumeWith(arrayList);
        }
    }

    @Override // p000X.C4MX
    public boolean A07() {
        return false;
    }
}
