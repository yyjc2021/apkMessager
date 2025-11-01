package p000X;

/* loaded from: classes10.dex */
public final class QIW {
    public final long A00;
    public final long A01;
    public final Boolean A02;

    public QIW(NMA nma, AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(ECE.A00(92));
        this.A00 = abstractC38141kxA0G != null ? abstractC38141kxA0G.A0C(0L) : 0L;
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G(AbstractC93724aA.A00(326));
        this.A01 = abstractC38141kxA0G2 != null ? abstractC38141kxA0G2.A0C(0L) : 0L;
        AbstractC48391N2e abstractC48391N2eA02 = nma.A02("content_is_liked");
        Object objA00 = abstractC48391N2eA02 != null ? abstractC48391N2eA02.A00() : null;
        this.A02 = objA00 instanceof Boolean ? (Boolean) objA00 : null;
    }
}
