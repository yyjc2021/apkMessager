package p000X;

/* loaded from: classes10.dex */
public final class RFI implements InterfaceC55998Ru0 {
    public C53618QTd A00;
    public InterfaceC56192Rxq A01;
    public QZD A02;

    @Override // p000X.InterfaceC55998Ru0
    public boolean AS4(Object message, Object other) {
        return ((AbstractC51992PRh) message).A01.equals(((AbstractC51992PRh) other).A01);
    }

    @Override // p000X.InterfaceC55998Ru0
    public int BD8(Object message) {
        C53935QjF c53935QjF = ((AbstractC51992PRh) message).A01;
        int i = c53935QjF.A01;
        if (i != -1) {
            return i;
        }
        int iA00 = 0;
        for (int i2 = 0; i2 < c53935QjF.A00; i2++) {
            iA00 += 2 + C51995PRk.A00(c53935QjF.A03[i2] >>> 3) + 1 + AbstractC54024QmR.A03((RKS) c53935QjF.A04[i2]) + 1;
        }
        c53935QjF.A01 = iA00;
        return iA00;
    }

    @Override // p000X.InterfaceC55998Ru0
    public int BS4(Object message) {
        return ((AbstractC51992PRh) message).A01.hashCode();
    }

    @Override // p000X.InterfaceC55998Ru0
    public final boolean BYN(Object message) {
        throw AnonymousClass001.A0R("extensions");
    }

    @Override // p000X.InterfaceC55998Ru0
    public void Bi4(Object message) {
        C53935QjF c53935QjF = ((AbstractC51992PRh) message).A01;
        if (c53935QjF.A02) {
            c53935QjF.A02 = false;
        }
        throw AnonymousClass001.A0R("extensions");
    }

    @Override // p000X.InterfaceC55998Ru0
    public void Bjz(Object message, Object other) {
        AbstractC53843Qh9.A01(message, other);
    }

    @Override // p000X.InterfaceC55998Ru0
    public void Bk2(C54020QmH message, C53854QhO reader, Object extensionRegistry) {
        this.A02.A00(extensionRegistry);
        throw AnonymousClass001.A0R("ensureExtensionsAreMutable");
    }

    @Override // p000X.InterfaceC55998Ru0
    public void Bk3(QK2 message, Object data, byte[] position, int limit, int registers) {
        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) data;
        if (abstractC51992PRh.A01 == C53935QjF.A05) {
            abstractC51992PRh.A01 = new C53935QjF();
        }
        throw AnonymousClass001.A0R("ensureExtensionsAreMutable");
    }

    @Override // p000X.InterfaceC55998Ru0
    public AbstractC51992PRh BlH() {
        InterfaceC56192Rxq interfaceC56192Rxq = this.A01;
        boolean z = interfaceC56192Rxq instanceof AbstractC51992PRh;
        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) interfaceC56192Rxq;
        if (z) {
            return (AbstractC51992PRh) abstractC51992PRh.A0A(C0RG.A0N);
        }
        PSV psvA07 = RFG.A07(abstractC51992PRh);
        AbstractC51992PRh abstractC51992PRh2 = psvA07.A00;
        if (abstractC51992PRh2.A0B()) {
            AbstractC50866Og1.A0b(abstractC51992PRh2).Bi4(abstractC51992PRh2);
            abstractC51992PRh2.A00 &= Integer.MAX_VALUE;
        }
        return psvA07.A00;
    }

    @Override // p000X.InterfaceC55998Ru0
    public void DMc(C52745Psf message, Object writer) {
        throw AnonymousClass001.A0R("extensions");
    }
}
