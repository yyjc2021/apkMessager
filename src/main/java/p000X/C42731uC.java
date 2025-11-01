package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.1uC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42731uC extends C4GW implements InterfaceC09350Kg, C0Mb {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A04 = AtomicReferenceFieldUpdater.newUpdater(C42731uC.class, Object.class, "_reusableCancellableContinuation$volatile");
    public static final String __redex_internal_original_name = "DispatchedContinuation";
    public Object A00;
    public final Object A01;
    public final InterfaceC09350Kg A02;
    public final AbstractC63382tr A03;
    public volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    public C42731uC(InterfaceC09350Kg interfaceC09350Kg, AbstractC63382tr abstractC63382tr) {
        ((C4GW) this).A00 = -1;
        this.A03 = abstractC63382tr;
        this.A02 = interfaceC09350Kg;
        this.A00 = AbstractC42741uD.A01;
        this.A01 = AbstractC42751uE.A01(interfaceC09350Kg.getContext());
    }

    @Override // p000X.C4GW
    public Object A0A() {
        Object obj = this.A00;
        this.A00 = AbstractC42741uD.A01;
        return obj;
    }

    @Override // p000X.C4GW
    public InterfaceC09350Kg A0D() {
        return this;
    }

    @Override // p000X.C0Mb
    public C0Mb getCallerFrame() {
        InterfaceC09350Kg interfaceC09350Kg = this.A02;
        if (interfaceC09350Kg instanceof C0Mb) {
            return (C0Mb) interfaceC09350Kg;
        }
        return null;
    }

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return this.A02.getContext();
    }

    @Override // p000X.InterfaceC09350Kg
    public void resumeWith(Object obj) {
        Object c42821uL = obj;
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            c42821uL = new C42821uL(thA00, false);
        }
        AbstractC63382tr abstractC63382tr = this.A03;
        InterfaceC09350Kg interfaceC09350Kg = this.A02;
        if (abstractC63382tr.isDispatchNeeded(interfaceC09350Kg.getContext())) {
            this.A00 = c42821uL;
            ((C4GW) this).A00 = 0;
            abstractC63382tr.dispatch(interfaceC09350Kg.getContext(), this);
            return;
        }
        AbstractC42781uH abstractC42781uHA00 = AbstractC42771uG.A00();
        long j = abstractC42781uHA00.A00;
        if (j >= 4294967296L) {
            this.A00 = c42821uL;
            ((C4GW) this).A00 = 0;
            abstractC42781uHA00.A02(this);
            return;
        }
        abstractC42781uHA00.A00 = j + 4294967296L;
        try {
            InterfaceC09530Lf context = interfaceC09350Kg.getContext();
            Object objA00 = AbstractC42751uE.A00(this.A01, context);
            try {
                interfaceC09350Kg.resumeWith(obj);
                while (abstractC42781uHA00.A04()) {
                }
            } finally {
                AbstractC42751uE.A02(objA00, context);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DispatchedContinuation[");
        sbA0k.append(this.A03);
        AnonymousClass001.A1G(sbA0k);
        sbA0k.append(AbstractC69183Er.A00(this.A02));
        return C18P.A0p(sbA0k);
    }
}
