package p000X;

/* renamed from: X.7cQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC158707cQ implements InterfaceC162297iV {
    public InterfaceC162297iV A00;

    @Override // p000X.InterfaceC162297iV
    public final boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (!(interfaceC162297iV instanceof AbstractC158707cQ)) {
            return false;
        }
        AbstractC158707cQ abstractC158707cQ = (AbstractC158707cQ) interfaceC162297iV;
        if (!this.A00.Bao(abstractC158707cQ.A00)) {
            return false;
        }
        C109975Do c109975Do = (C109975Do) this;
        if (!C24750yX.areEqual(abstractC158707cQ.getClass(), C109975Do.class)) {
            return false;
        }
        C109975Do c109975Do2 = (C109975Do) abstractC158707cQ;
        return c109975Do.A04 == c109975Do2.A04 && c109975Do.A02 == c109975Do2.A02 && c109975Do.A03 == c109975Do2.A03 && c109975Do.A01 == c109975Do2.A01 && c109975Do.A00 == c109975Do2.A00;
    }
}
