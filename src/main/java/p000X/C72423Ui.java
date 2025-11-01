package p000X;

import java.io.Serializable;

/* renamed from: X.3Ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C72423Ui implements InterfaceC56093Rvi, Serializable {
    public static final long serialVersionUID = 1;
    public final AbstractC65042x3 _member;
    public final C57z _metadata;
    public final C38981mM _name;
    public final AbstractC38111ku _type;
    public final C38981mM _wrapperName = null;

    public C72423Ui(AbstractC38111ku abstractC38111ku, C57z c57z, C38981mM c38981mM, AbstractC65042x3 abstractC65042x3) {
        this._name = c38981mM;
        this._type = abstractC38111ku;
        this._metadata = c57z;
        this._member = abstractC65042x3;
    }

    @Override // p000X.InterfaceC56093Rvi
    public C38801m1 AUW(AbstractC63372to abstractC63372to, Class cls) {
        AbstractC65042x3 abstractC65042x3;
        C38801m1 c38801m1A07;
        C38801m1 c38801m1A00 = abstractC63372to.A00(cls);
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        return (abstractC72713VxA02 == null || (abstractC65042x3 = this._member) == null || (c38801m1A07 = abstractC72713VxA02.A07(abstractC65042x3)) == null) ? c38801m1A00 : c38801m1A00.A00(c38801m1A07);
    }

    @Override // p000X.InterfaceC56093Rvi
    public C38661ln AUX(AbstractC63372to abstractC63372to, Class cls) {
        AbstractC65042x3 abstractC65042x3;
        C38661ln c38661lnA00 = abstractC63372to.A03(this._type._class)._includeAsProperty;
        C38661ln c38661lnA01 = abstractC63372to.A01(cls);
        if (c38661lnA01 != null) {
            c38661lnA00 = c38661lnA01.A00(c38661lnA00);
        }
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        return (abstractC72713VxA02 == null || (abstractC65042x3 = this._member) == null) ? c38661lnA00 : c38661lnA00.A00(abstractC72713VxA02.A09(abstractC65042x3));
    }

    @Override // p000X.InterfaceC56093Rvi
    public C38981mM Aq1() {
        return this._name;
    }

    @Override // p000X.InterfaceC56093Rvi
    public AbstractC65042x3 Ayn() {
        return this._member;
    }

    @Override // p000X.InterfaceC56093Rvi
    public C57z B0A() {
        return this._metadata;
    }

    @Override // p000X.InterfaceC56093Rvi
    public AbstractC38111ku BLU() {
        return this._type;
    }

    @Override // p000X.InterfaceC56093Rvi
    public String getName() {
        return this._name._simpleName;
    }
}
