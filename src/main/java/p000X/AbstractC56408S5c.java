package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.S5c */
/* loaded from: classes11.dex */
public abstract class AbstractC56408S5c extends AbstractC58722TbZ {
    public AbstractC58722TbZ A00;
    public final int A01 = TVb.A01(this);

    private final void A01(int i, boolean z) {
        int i2 = super.A01;
        super.A01 = i;
        if (i2 != i) {
            AbstractC58722TbZ abstractC58722TbZ = this.A03;
            if (abstractC58722TbZ == this) {
                super.A00 = i;
            }
            if (this.A09) {
                AbstractC58722TbZ abstractC58722TbZ2 = this;
                do {
                    i |= abstractC58722TbZ2.A01;
                    abstractC58722TbZ2.A01 = i;
                    if (abstractC58722TbZ2 == abstractC58722TbZ) {
                        break;
                    } else {
                        abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                    }
                } while (abstractC58722TbZ2 != null);
                if (z && abstractC58722TbZ2 == abstractC58722TbZ) {
                    i = TVb.A02(abstractC58722TbZ);
                    abstractC58722TbZ.A01 = i;
                }
                if (abstractC58722TbZ2 != null) {
                    AbstractC58722TbZ abstractC58722TbZ3 = abstractC58722TbZ2.A02;
                    int i3 = i | (abstractC58722TbZ3 != null ? abstractC58722TbZ3.A00 : 0);
                    do {
                        i3 |= abstractC58722TbZ2.A01;
                        abstractC58722TbZ2.A00 = i3;
                        abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                    } while (abstractC58722TbZ2 != null);
                }
            }
        }
    }

    public static void A02(Object obj, Object obj2) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((C58601TYz) obj).A00.DG3(obj2);
    }

    @Override // p000X.AbstractC58722TbZ
    public void A08() {
        super.A08();
        for (AbstractC58722TbZ abstractC58722TbZ = this.A00; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
            abstractC58722TbZ.A0E(this.A05);
            if (!abstractC58722TbZ.A09) {
                abstractC58722TbZ.A08();
            }
        }
    }

    @Override // p000X.AbstractC58722TbZ
    public void A09() {
        for (AbstractC58722TbZ abstractC58722TbZ = this.A00; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
            abstractC58722TbZ.A09();
        }
        super.A09();
    }

    @Override // p000X.AbstractC58722TbZ
    public void A0A() {
        super.A0A();
        for (AbstractC58722TbZ abstractC58722TbZ = this.A00; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
            abstractC58722TbZ.A0A();
        }
    }

    @Override // p000X.AbstractC58722TbZ
    public void A0B() {
        for (AbstractC58722TbZ abstractC58722TbZ = this.A00; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
            abstractC58722TbZ.A0B();
        }
        super.A0B();
    }

    @Override // p000X.AbstractC58722TbZ
    public void A0C() {
        super.A0C();
        for (AbstractC58722TbZ abstractC58722TbZ = this.A00; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
            abstractC58722TbZ.A0C();
        }
    }

    public final void A0F(U6A u6a) {
        String strA0Z;
        AbstractC58722TbZ abstractC58722TbZ = (AbstractC58722TbZ) u6a;
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A03;
        if (abstractC58722TbZ2 != u6a) {
            AbstractC58722TbZ abstractC58722TbZ3 = u6a instanceof AbstractC58722TbZ ? abstractC58722TbZ.A04 : null;
            if (abstractC58722TbZ2 != this.A03 || !C24750yX.areEqual(abstractC58722TbZ3, this)) {
                throw AnonymousClass001.A0P("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (abstractC58722TbZ2.A09) {
            strA0Z = "Cannot delegate to an already attached node";
        } else {
            abstractC58722TbZ2.A0D(this.A03);
            int i = super.A01;
            int iA02 = TVb.A02(abstractC58722TbZ2);
            abstractC58722TbZ2.A01 = iA02;
            int i2 = super.A01;
            int i3 = iA02 & 2;
            if (i3 == 0 || (i2 & 2) == 0 || (this instanceof UCY)) {
                abstractC58722TbZ2.A02 = this.A00;
                this.A00 = abstractC58722TbZ2;
                abstractC58722TbZ2.A04 = this;
                A01(i2 | iA02, false);
                if (this.A09) {
                    if (i3 == 0 || (i & 2) != 0) {
                        A0E(this.A05);
                    } else {
                        TV7 tv7 = TVU.A02(this).A0a;
                        this.A03.A0E(null);
                        tv7.A08();
                    }
                    abstractC58722TbZ2.A08();
                    abstractC58722TbZ2.A0B();
                    TVb.A03(abstractC58722TbZ2);
                    return;
                }
                return;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: ");
            sbA0k.append(this);
            strA0Z = AnonymousClass001.A0Z(abstractC58722TbZ2, "\nDelegate Node: ", sbA0k);
        }
        AbstractC58463THh.A01(strA0Z);
        throw C0RU.createAndThrow();
    }

    public final void A0G(U6A u6a) {
        AbstractC58722TbZ abstractC58722TbZ = null;
        for (AbstractC58722TbZ abstractC58722TbZ2 = this.A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
            if (abstractC58722TbZ2 == u6a) {
                if (abstractC58722TbZ2.A09) {
                    TVb.A05(abstractC58722TbZ2, -1, 2);
                    abstractC58722TbZ2.A0C();
                    abstractC58722TbZ2.A09();
                }
                abstractC58722TbZ2.A0D(abstractC58722TbZ2);
                abstractC58722TbZ2.A00 = 0;
                AbstractC58722TbZ abstractC58722TbZ3 = abstractC58722TbZ2.A02;
                if (abstractC58722TbZ == null) {
                    this.A00 = abstractC58722TbZ3;
                } else {
                    abstractC58722TbZ.A02 = abstractC58722TbZ3;
                }
                abstractC58722TbZ2.A02 = null;
                abstractC58722TbZ2.A04 = null;
                int i = super.A01;
                int iA02 = TVb.A02(this);
                A01(iA02, true);
                if (this.A09 && (i & 2) != 0 && (iA02 & 2) == 0) {
                    TV7 tv7 = TVU.A02(this).A0a;
                    this.A03.A0E(null);
                    tv7.A08();
                    return;
                }
                return;
            }
            abstractC58722TbZ = abstractC58722TbZ2;
        }
        throw C18P.A0d(u6a, "Could not find delegate: ", AnonymousClass001.A0k());
    }
}
