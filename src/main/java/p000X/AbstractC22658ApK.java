package p000X;

/* renamed from: X.ApK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22658ApK implements E7D {
    public final E7D A00;

    public AbstractC22658ApK(E7D e7d) {
        this.A00 = e7d;
    }

    public abstract boolean A00(AbstractC22658ApK abstractC22658ApK);

    @Override // p000X.E7D
    public boolean Bap(E7D e7d) {
        C24750yX.A0G(e7d, 0);
        if (!(e7d instanceof AbstractC22658ApK)) {
            return false;
        }
        AbstractC22658ApK abstractC22658ApK = (AbstractC22658ApK) e7d;
        return this.A00.Bap(abstractC22658ApK.A00) && A00(abstractC22658ApK);
    }
}
