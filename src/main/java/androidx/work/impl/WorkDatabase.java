package androidx.work.impl;

import p000X.C102894rF;
import p000X.C102914rH;
import p000X.C103184s5;
import p000X.C103304sH;
import p000X.C103464se;
import p000X.C44835L7s;
import p000X.C5KL;
import p000X.C5KS;
import p000X.C79B;
import p000X.InterfaceC102504qV;
import p000X.InterfaceC102514qW;
import p000X.InterfaceC102524qX;
import p000X.InterfaceC102534qY;
import p000X.InterfaceC102544qZ;
import p000X.InterfaceC102554qa;
import p000X.InterfaceC102564qb;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public abstract class WorkDatabase extends C79B {
    public InterfaceC102514qW A0H() {
        InterfaceC102514qW interfaceC102514qW;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this;
        if (workDatabase_Impl.A00 != null) {
            return workDatabase_Impl.A00;
        }
        synchronized (workDatabase_Impl) {
            if (workDatabase_Impl.A00 == null) {
                workDatabase_Impl.A00 = new C5KS(workDatabase_Impl);
            }
            interfaceC102514qW = workDatabase_Impl.A00;
        }
        return interfaceC102514qW;
    }

    public InterfaceC102564qb A0I() {
        InterfaceC102564qb interfaceC102564qb;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this;
        if (workDatabase_Impl.A01 != null) {
            return workDatabase_Impl.A01;
        }
        synchronized (workDatabase_Impl) {
            if (workDatabase_Impl.A01 == null) {
                workDatabase_Impl.A01 = new C103304sH(workDatabase_Impl);
            }
            interfaceC102564qb = workDatabase_Impl.A01;
        }
        return interfaceC102564qb;
    }

    public InterfaceC102534qY A0J() {
        InterfaceC102534qY interfaceC102534qY;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this;
        if (workDatabase_Impl.A03 != null) {
            return workDatabase_Impl.A03;
        }
        synchronized (workDatabase_Impl) {
            if (workDatabase_Impl.A03 == null) {
                workDatabase_Impl.A03 = new C102914rH(workDatabase_Impl);
            }
            interfaceC102534qY = workDatabase_Impl.A03;
        }
        return interfaceC102534qY;
    }

    public InterfaceC102544qZ A0K() {
        InterfaceC102544qZ interfaceC102544qZ;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this;
        if (workDatabase_Impl.A04 != null) {
            return workDatabase_Impl.A04;
        }
        synchronized (workDatabase_Impl) {
            if (workDatabase_Impl.A04 == null) {
                C5KL c5kl = new C5KL();
                c5kl.A01 = workDatabase_Impl;
                c5kl.A00 = new C44835L7s(c5kl, 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                workDatabase_Impl.A04 = c5kl;
            }
            interfaceC102544qZ = workDatabase_Impl.A04;
        }
        return interfaceC102544qZ;
    }

    public InterfaceC102554qa A0L() {
        InterfaceC102554qa interfaceC102554qa;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this;
        if (workDatabase_Impl.A05 != null) {
            return workDatabase_Impl.A05;
        }
        synchronized (workDatabase_Impl) {
            if (workDatabase_Impl.A05 == null) {
                workDatabase_Impl.A05 = new C103184s5(workDatabase_Impl);
            }
            interfaceC102554qa = workDatabase_Impl.A05;
        }
        return interfaceC102554qa;
    }

    public InterfaceC102504qV A0M() {
        InterfaceC102504qV interfaceC102504qV;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this;
        if (workDatabase_Impl.A06 != null) {
            return workDatabase_Impl.A06;
        }
        synchronized (workDatabase_Impl) {
            if (workDatabase_Impl.A06 == null) {
                workDatabase_Impl.A06 = new C102894rF(workDatabase_Impl);
            }
            interfaceC102504qV = workDatabase_Impl.A06;
        }
        return interfaceC102504qV;
    }

    public InterfaceC102524qX A0N() {
        InterfaceC102524qX interfaceC102524qX;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this;
        if (workDatabase_Impl.A07 != null) {
            return workDatabase_Impl.A07;
        }
        synchronized (workDatabase_Impl) {
            if (workDatabase_Impl.A07 == null) {
                workDatabase_Impl.A07 = new C103464se(workDatabase_Impl);
            }
            interfaceC102524qX = workDatabase_Impl.A07;
        }
        return interfaceC102524qX;
    }
}
