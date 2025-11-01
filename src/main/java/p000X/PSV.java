package p000X;

/* loaded from: classes10.dex */
public abstract class PSV extends RFH {
    public AbstractC51992PRh A00;
    public final AbstractC51992PRh A01;

    public PSV(AbstractC51992PRh defaultInstance) {
        this.A01 = defaultInstance;
        if (defaultInstance.A0B()) {
            throw AnonymousClass001.A0L("Default instance must be immutable.");
        }
        this.A00 = (AbstractC51992PRh) defaultInstance.A0A(C0RG.A0N);
    }

    public final void A00() {
        if (this.A00.A0B()) {
            return;
        }
        AbstractC51992PRh abstractC51992PRh = (AbstractC51992PRh) this.A01.A0A(C0RG.A0N);
        AbstractC50866Og1.A0b(abstractC51992PRh).Bjz(abstractC51992PRh, this.A00);
        this.A00 = abstractC51992PRh;
    }

    @Override // p000X.RFH
    public /* bridge */ /* synthetic */ Object clone() {
        PSV psvA07 = RFG.A07(this.A01);
        AbstractC51992PRh abstractC51992PRh = this.A00;
        if (abstractC51992PRh.A0B()) {
            AbstractC50866Og1.A0b(abstractC51992PRh).Bi4(abstractC51992PRh);
            abstractC51992PRh.A00 &= Integer.MAX_VALUE;
        }
        psvA07.A00 = this.A00;
        return psvA07;
    }
}
