package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.OmT */
/* loaded from: classes10.dex */
public abstract class AbstractC51198OmT extends AbstractC51238Oo2 {
    public AbstractC51181Om7 A00;
    public final AbstractC51181Om7 A01;

    public AbstractC51198OmT(AbstractC51181Om7 defaultInstance) {
        this.A01 = defaultInstance;
        if (defaultInstance.A0C()) {
            throw AnonymousClass001.A0L("Default instance must be immutable.");
        }
        this.A00 = (AbstractC51181Om7) defaultInstance.dynamicMethod(PdU.NEW_MUTABLE_INSTANCE, null, null);
    }

    public static AbstractC51181Om7 A00(AbstractC51198OmT abstractC51198OmT) {
        abstractC51198OmT.A02();
        return abstractC51198OmT.A00;
    }

    @NeverInline
    public final AbstractC51181Om7 A01() {
        AbstractC51181Om7 abstractC51181Om7 = this.A00;
        if (abstractC51181Om7.A0C()) {
            abstractC51181Om7.A0B();
        }
        AbstractC51181Om7 abstractC51181Om72 = this.A00;
        if (abstractC51181Om72.isInitialized()) {
            return abstractC51181Om72;
        }
        throw new C55184Rc4();
    }

    @NeverInline
    public final void A02() {
        if (this.A00.A0C()) {
            return;
        }
        AbstractC51181Om7 abstractC51181Om7 = (AbstractC51181Om7) this.A01.dynamicMethod(PdU.NEW_MUTABLE_INSTANCE, null, null);
        AbstractC50864Ofz.A0l(abstractC51181Om7).Bjz(abstractC51181Om7, this.A00);
        this.A00 = abstractC51181Om7;
    }

    @Override // p000X.AbstractC51238Oo2
    public /* bridge */ /* synthetic */ Object clone() {
        AbstractC51198OmT abstractC51198OmT = (AbstractC51198OmT) this.A01.dynamicMethod(PdU.NEW_BUILDER, null, null);
        AbstractC51181Om7 abstractC51181Om7 = this.A00;
        if (abstractC51181Om7.A0C()) {
            abstractC51181Om7.A0B();
        }
        abstractC51198OmT.A00 = this.A00;
        return abstractC51198OmT;
    }

    @Override // p000X.InterfaceC55762Ro6
    public final boolean isInitialized() {
        throw C0RU.createAndThrow();
    }
}
