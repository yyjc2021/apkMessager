package p000X;

import java.lang.ref.Reference;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.4JS */
/* loaded from: classes3.dex */
public abstract class C4JS implements AnonymousClass495 {
    public void A03(C4AG c4ag) {
        Reference reference;
        InterfaceC75643dO interfaceC75643dO;
        boolean z;
        C3CN c3cn;
        C49E c49e = (C49E) this;
        C24750yX.A0G(c4ag, 0);
        AtomicReference atomicReference = c49e.A07;
        if (c4ag == atomicReference.get()) {
            synchronized (atomicReference) {
                if (c4ag == atomicReference.get()) {
                    Object objBAr = c4ag.BAr();
                    c49e.A08 = objBAr;
                    if (c49e.A08(objBAr)) {
                        C1GT.A00(atomicReference, c4ag, null);
                        while (true) {
                            Queue queue = c49e.A04;
                            if (queue.isEmpty() || (c3cn = (C3CN) queue.poll()) == null) {
                                break;
                            }
                            Object objA06 = c49e.A06();
                            if (objA06 == null) {
                                AbstractC17300kB.A01(AnonymousClass486.class, "Unable to resolve data ref!");
                            } else {
                                C2D2 c2d2 = (C2D2) objA06;
                                C24750yX.A0G(c2d2, 0);
                                c3cn.A00(c2d2);
                            }
                        }
                        while (true) {
                            Queue queue2 = c49e.A03;
                            if (queue2.isEmpty() || (reference = (Reference) queue2.poll()) == null) {
                                break;
                            }
                            AnonymousClass486 anonymousClass486 = (AnonymousClass486) reference.get();
                            if (anonymousClass486 != null) {
                                Map map = AbstractC57862iU.A01;
                                synchronized (map) {
                                    interfaceC75643dO = (InterfaceC75643dO) map.remove(anonymousClass486);
                                }
                                if (anonymousClass486.getCallback() == null) {
                                    if (interfaceC75643dO == null) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("AsyncDrawable loaded but doesn't have callback attached! ");
                                        sb.append(anonymousClass486.A00.A02.A01);
                                        String string = sb.toString();
                                        InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
                                        if (interfaceC17310kC.BYv(5)) {
                                            interfaceC17310kC.mo4w(AnonymousClass486.class.getSimpleName(), string);
                                        }
                                    }
                                } else {
                                    z = interfaceC75643dO != null;
                                }
                                anonymousClass486.A08(z);
                                AnonymousClass486.A02(anonymousClass486);
                            }
                        }
                        C49E.A01(c49e);
                    }
                }
            }
        }
    }

    public abstract void A04(C4AG c4ag);

    @Override // p000X.AnonymousClass495
    public void BtJ(C4AG c4ag) {
    }

    @Override // p000X.AnonymousClass495
    public void C4U(C4AG c4ag) {
        try {
            A04(c4ag);
        } finally {
            c4ag.AGF();
        }
    }

    @Override // p000X.AnonymousClass495
    public void CHJ(C4AG c4ag) {
        boolean zBXc = c4ag.BXc();
        try {
            A03(c4ag);
        } finally {
            if (zBXc) {
                c4ag.AGF();
            }
        }
    }

    @Override // p000X.AnonymousClass495
    public void CN0(C4AG c4ag) {
    }
}
