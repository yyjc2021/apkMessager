package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RDE implements InterfaceC89324Ep, Serializable {
    public static final long serialVersionUID = 1;
    public C38981mM _name;
    public AbstractC38111ku _type;

    @NeverInline
    public static RDE A00(InterfaceC56093Rvi interfaceC56093Rvi) {
        AbstractC38111ku abstractC38111kuBLU = interfaceC56093Rvi.BLU();
        C38981mM c38981mMAq1 = interfaceC56093Rvi.Aq1();
        RDE rde = new RDE();
        rde._name = c38981mMAq1;
        rde._type = abstractC38111kuBLU;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rde;
    }

    @NeverInline
    public static RDE A01(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC38111ku abstractC38111ku) {
        C38981mM c38981mMAq1 = interfaceC56093Rvi.Aq1();
        RDE rde = new RDE();
        rde._name = c38981mMAq1;
        rde._type = abstractC38111ku;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rde;
    }

    @NeverInline
    public static RDE A02(AbstractC38111ku abstractC38111ku) {
        RDE rde = new RDE();
        rde._name = null;
        rde._type = abstractC38111ku;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rde;
    }

    @Override // p000X.InterfaceC89324Ep
    public /* synthetic */ Object AWl(C4MV c4mv) throws PK7 {
        B2d(c4mv);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC89324Ep
    public Object B2d(C4MV c4mv) throws PK7 {
        C38981mM c38981mM = this._name;
        AbstractC38111ku abstractC38111ku = this._type;
        C39001mO[] c39001mOArr = C38991mN.A01;
        PK7 pk7 = new PK7(c4mv == null ? null : c4mv.A00, String.format("Invalid `null` value encountered for property %s", c38981mM != null ? String.format("\"%s\"", c38981mM) : "<UNKNOWN>"));
        pk7._targetType = null;
        pk7._propertyName = c38981mM;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (abstractC38111ku == null) {
            throw pk7;
        }
        pk7._targetType = abstractC38111ku._class;
        throw pk7;
    }
}
