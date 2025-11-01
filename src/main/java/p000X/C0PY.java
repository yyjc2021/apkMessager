package p000X;

import java.util.Iterator;

/* renamed from: X.0PY */
/* loaded from: classes.dex */
public final class C0PY implements Iterator, InterfaceC09350Kg, C0SI {
    public int A00;
    public Iterator A01;
    public InterfaceC09350Kg A02;
    public Object A03;

    public C0AY A00(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        this.A03 = obj;
        this.A00 = 3;
        this.A02 = interfaceC09350Kg;
        return C0AY.A02;
    }

    @Override // p000X.InterfaceC09350Kg
    public InterfaceC09530Lf getContext() {
        return C0AR.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0029 A[LOOP:0: B:35:0x0000->B:55:0x0029, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0038 A[EDGE_INSN: B:61:0x0038->B:58:0x0038 BREAK  A[LOOP:0: B:35:0x0000->B:55:0x0029], SYNTHETIC] */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean hasNext() {
        InterfaceC09350Kg interfaceC09350Kg;
        while (true) {
            int i = this.A00;
            if (i == 0) {
                this.A00 = 5;
                interfaceC09350Kg = this.A02;
                if (interfaceC09350Kg != null) {
                    break;
                }
                this.A02 = null;
                interfaceC09350Kg.resumeWith(C0Es.A00);
            } else {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw AnonymousClass001.A0P("Iterator has failed.");
                }
                Iterator it = this.A01;
                if (it == null) {
                    break;
                }
                if (it.hasNext()) {
                    this.A00 = 2;
                    return true;
                }
                this.A01 = null;
                this.A00 = 5;
                interfaceC09350Kg = this.A02;
                if (interfaceC09350Kg != null) {
                }
            }
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.A00;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw AnonymousClass001.A14();
        }
        if (i == 2) {
            this.A00 = 1;
            Iterator it = this.A01;
            if (it != null) {
                return it.next();
            }
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        if (i != 3) {
            if (i != 4) {
                throw AnonymousClass001.A0P("Iterator has failed.");
            }
            throw AnonymousClass001.A14();
        }
        this.A00 = 0;
        Object obj = this.A03;
        this.A03 = null;
        return obj;
    }

    @Override // p000X.InterfaceC09350Kg
    public void resumeWith(Object obj) {
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        this.A00 = 4;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }

    public C0PY(int i) {
    }

    public C0PY() {
    }
}
