package p000X;

import java.util.Arrays;

/* renamed from: X.0Vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11830Vx {
    public int A00;
    public AbstractC11820Vw[] A01;
    public int A02;
    public C0At A03;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[Catch: all -> 0x0047, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:6:0x0009, B:7:0x000b, B:8:0x000d, B:10:0x0011, B:11:0x0017, B:14:0x001d, B:16:0x0023, B:17:0x002f, B:19:0x0034), top: B:27:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC11820Vw A0B() {
        int i;
        AbstractC11820Vw abstractC11820VwA0D;
        C0At c0At;
        synchronized (this) {
            AbstractC11820Vw[] abstractC11820VwArrA0E = this.A01;
            if (abstractC11820VwArrA0E == null) {
                abstractC11820VwArrA0E = A0E();
            } else {
                int i2 = this.A00;
                int length = abstractC11820VwArrA0E.length;
                if (i2 >= length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC11820VwArrA0E, length * 2);
                    C24750yX.A0C(objArrCopyOf);
                    abstractC11820VwArrA0E = (AbstractC11820Vw[]) objArrCopyOf;
                }
                i = this.A02;
                do {
                    abstractC11820VwA0D = abstractC11820VwArrA0E[i];
                    if (abstractC11820VwA0D == null) {
                        abstractC11820VwA0D = A0D();
                        abstractC11820VwArrA0E[i] = abstractC11820VwA0D;
                    }
                    i++;
                    if (i >= abstractC11820VwArrA0E.length) {
                        i = 0;
                    }
                } while (!abstractC11820VwA0D.A00(this));
                this.A02 = i;
                this.A00++;
                c0At = this.A03;
            }
            this.A01 = abstractC11820VwArrA0E;
            i = this.A02;
            do {
                abstractC11820VwA0D = abstractC11820VwArrA0E[i];
                if (abstractC11820VwA0D == null) {
                }
                i++;
                if (i >= abstractC11820VwArrA0E.length) {
                }
            } while (!abstractC11820VwA0D.A00(this));
            this.A02 = i;
            this.A00++;
            c0At = this.A03;
        }
        if (c0At != null) {
            c0At.A0G(1);
        }
        return abstractC11820VwA0D;
    }

    public final void A0C(AbstractC11820Vw abstractC11820Vw) {
        C0At c0At;
        int i;
        InterfaceC09350Kg[] interfaceC09350KgArrA01;
        synchronized (this) {
            int i2 = this.A00 - 1;
            this.A00 = i2;
            c0At = this.A03;
            if (i2 == 0) {
                this.A02 = 0;
            }
            if (abstractC11820Vw == null) {
                C24750yX.A0K(abstractC11820Vw, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                throw C0RU.createAndThrow();
            }
            interfaceC09350KgArrA01 = abstractC11820Vw.A01(this);
        }
        for (InterfaceC09350Kg interfaceC09350Kg : interfaceC09350KgArrA01) {
            if (interfaceC09350Kg != null) {
                interfaceC09350Kg.resumeWith(C0Es.A00);
            }
        }
        if (c0At != null) {
            c0At.A0G(-1);
        }
    }

    public abstract AbstractC11820Vw A0D();

    public abstract AbstractC11820Vw[] A0E();

    public final C0At BGg() {
        C0At c0At;
        synchronized (this) {
            c0At = this.A03;
            if (c0At == null) {
                int i = this.A00;
                c0At = new C0At(C0RG.A01, 1, Integer.MAX_VALUE);
                c0At.DG3(Integer.valueOf(i));
                this.A03 = c0At;
            }
        }
        return c0At;
    }
}
