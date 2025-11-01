package p000X;

/* renamed from: X.7Bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC152487Bh implements InterfaceC162287iU {
    public final InterfaceC162287iU A00;

    public AbstractC152487Bh(InterfaceC162287iU interfaceC162287iU) {
        this.A00 = interfaceC162287iU;
    }

    @Override // p000X.InterfaceC162287iU
    public final boolean Ban(InterfaceC162287iU interfaceC162287iU) {
        if (!(interfaceC162287iU instanceof AbstractC152487Bh)) {
            return false;
        }
        AbstractC152487Bh abstractC152487Bh = (AbstractC152487Bh) interfaceC162287iU;
        if (!this.A00.Ban(abstractC152487Bh.A00)) {
            return false;
        }
        if (!(this instanceof C5DU)) {
            return C24750yX.areEqual(abstractC152487Bh.getClass(), C5DO.class);
        }
        C5DU c5du = (C5DU) this;
        if (!C24750yX.areEqual(abstractC152487Bh.getClass(), C5DU.class)) {
            return false;
        }
        C5DU c5du2 = (C5DU) abstractC152487Bh;
        return c5du.A04 == c5du2.A04 && c5du.A03 == c5du2.A03 && c5du.A02 == c5du2.A02 && c5du.A01 == c5du2.A01;
    }
}
