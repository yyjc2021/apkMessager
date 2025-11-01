package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LDE implements InterfaceC163837l8 {
    public InterfaceC50491OVd A00;
    public final InterfaceC164817mo A01;

    public LDE(InterfaceC164817mo interfaceC164817mo) {
        this.A01 = interfaceC164817mo;
    }

    @NeverInline
    public void A00(InterfaceC50491OVd interfaceC50491OVd) {
        synchronized (this) {
            if (this.A00 != interfaceC50491OVd) {
                return;
            }
            this.A00 = null;
            this.A01.Cp7(this);
        }
    }

    @Override // p000X.InterfaceC163837l8
    public /* bridge */ /* synthetic */ void ClC(Object obj) {
        AbstractC36793HdN abstractC36793HdN = (AbstractC36793HdN) obj;
        synchronized (this) {
            InterfaceC50491OVd interfaceC50491OVd = this.A00;
            if (interfaceC50491OVd == null) {
                return;
            }
            interfaceC50491OVd.CQ4(abstractC36793HdN);
        }
    }

    @Override // p000X.InterfaceC163837l8
    public /* bridge */ /* synthetic */ void ClG(Object obj) {
        AbstractC36793HdN abstractC36793HdN = (AbstractC36793HdN) obj;
        if (abstractC36793HdN != null) {
            synchronized (this) {
                InterfaceC50491OVd interfaceC50491OVd = this.A00;
                if (interfaceC50491OVd == null) {
                    return;
                }
                interfaceC50491OVd.CQ4(abstractC36793HdN);
            }
        }
    }
}
