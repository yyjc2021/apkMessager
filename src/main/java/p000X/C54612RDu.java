package p000X;

/* renamed from: X.RDu */
/* loaded from: classes10.dex */
public final class C54612RDu implements InterfaceC55988Rtp {
    public final QZA A00;
    public final InterfaceC56188Rxm A01;
    public final C53784Qb8 A02;

    public C54612RDu(QZA qza, InterfaceC56188Rxm interfaceC56188Rxm, C53784Qb8 c53784Qb8) {
        this.A02 = c53784Qb8;
        this.A00 = qza;
        this.A01 = interfaceC56188Rxm;
    }

    public static C54612RDu A00(QZA qza, InterfaceC56188Rxm interfaceC56188Rxm, C53784Qb8 c53784Qb8) {
        return new C54612RDu(qza, interfaceC56188Rxm, c53784Qb8);
    }

    @Override // p000X.InterfaceC55988Rtp
    public final int DNT(Object obj) {
        C53784Qb8 c53784Qb8 = this.A02;
        return c53784Qb8.A01(c53784Qb8.A02(obj));
    }

    @Override // p000X.InterfaceC55988Rtp
    public final int DNh(Object obj) {
        return this.A02.A02(obj).hashCode();
    }

    @Override // p000X.InterfaceC55988Rtp
    public final PNC DO7() {
        InterfaceC56188Rxm interfaceC56188Rxm = this.A01;
        return interfaceC56188Rxm instanceof PNC ? ((PNC) interfaceC56188Rxm).A0L() : interfaceC56188Rxm.DNI().A05();
    }

    @Override // p000X.InterfaceC55988Rtp
    public final void DOI(Object obj) {
        this.A02.A06(obj);
        this.A00.A01();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55988Rtp
    public final void DOL(Object obj, Object obj2) {
        AbstractC54097Qow.A0F(this.A02, obj, obj2);
    }

    @Override // p000X.InterfaceC55988Rtp
    public final void DOU(C53687QWv c53687QWv, Object obj, byte[] bArr, int i, int i2) {
        PNC pnc = (PNC) obj;
        if (pnc.zzc == C54067Qna.A00()) {
            pnc.zzc = C54067Qna.A01();
        }
        throw null;
    }

    @Override // p000X.InterfaceC55988Rtp
    public final void DOX(InterfaceC56031Rud interfaceC56031Rud, Object obj) {
        this.A00.A00();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55988Rtp
    public final boolean DOa(Object obj, Object obj2) {
        C53784Qb8 c53784Qb8 = this.A02;
        return c53784Qb8.A02(obj).equals(c53784Qb8.A02(obj2));
    }

    @Override // p000X.InterfaceC55988Rtp
    public final boolean DOe(Object obj) {
        this.A00.A00();
        throw C0RU.createAndThrow();
    }
}
