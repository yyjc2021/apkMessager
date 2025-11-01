package p000X;

/* renamed from: X.REn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54631REn implements InterfaceC55997Rtz {
    public C53615QTa A00;
    public InterfaceC56191Rxp A01;
    public QZC A02;

    @Override // p000X.InterfaceC55997Rtz
    public boolean AS4(Object message, Object other) {
        return ((PPK) message).unknownFields.equals(((PPK) other).unknownFields);
    }

    @Override // p000X.InterfaceC55997Rtz
    public int BD8(Object message) {
        C53934QjE c53934QjE = ((PPK) message).unknownFields;
        int i = c53934QjE.A01;
        if (i != -1) {
            return i;
        }
        int iA00 = 0;
        for (int i2 = 0; i2 < c53934QjE.A00; i2++) {
            iA00 += 2 + PPN.A00(c53934QjE.A03[i2] >>> 3) + 1 + AbstractC54023QmQ.A04((RKR) c53934QjE.A04[i2]) + 1;
        }
        c53934QjE.A01 = iA00;
        return iA00;
    }

    @Override // p000X.InterfaceC55997Rtz
    public int BS4(Object message) {
        return ((PPK) message).unknownFields.hashCode();
    }

    @Override // p000X.InterfaceC55997Rtz
    public final boolean BYN(Object message) {
        throw AnonymousClass001.A0R("extensions");
    }

    @Override // p000X.InterfaceC55997Rtz
    public void Bi4(Object message) {
        C53934QjE c53934QjE = ((PPK) message).unknownFields;
        if (c53934QjE.A02) {
            c53934QjE.A02 = false;
        }
        throw AnonymousClass001.A0R("extensions");
    }

    @Override // p000X.InterfaceC55997Rtz
    public void Bjz(Object message, Object other) {
        QVL.A00(message, other);
    }

    @Override // p000X.InterfaceC55997Rtz
    public void Bk0(C54019QmG message, C53853QhN reader, Object extensionRegistry) {
        this.A02.A00(extensionRegistry);
        throw AnonymousClass001.A0R("ensureExtensionsAreMutable");
    }

    @Override // p000X.InterfaceC55997Rtz
    public void Bk1(C53487QJq message, Object data, byte[] position, int limit, int registers) {
        PPK ppk = (PPK) data;
        if (ppk.unknownFields == C53934QjE.A05) {
            ppk.unknownFields = new C53934QjE();
        }
        throw AnonymousClass001.A0R("ensureExtensionsAreMutable");
    }

    @Override // p000X.InterfaceC55997Rtz
    public Object BlJ() {
        InterfaceC56191Rxp interfaceC56191Rxp = this.A01;
        boolean z = interfaceC56191Rxp instanceof PPK;
        PPK ppk = (PPK) interfaceC56191Rxp;
        return z ? ppk.A0G(C0RG.A0N) : ((AbstractC54629REl) ppk.A0G(C0RG.A0Y)).A01();
    }

    @Override // p000X.InterfaceC55997Rtz
    public void DMb(C52744Pse message, Object writer) {
        throw AnonymousClass001.A0R("extensions");
    }
}
