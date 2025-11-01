package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.lang.reflect.Method;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PJZ extends AnonymousClass581 {
    public static final long serialVersionUID = 1;
    public transient Method A00;
    public C1084557k _annotated;
    public boolean _skipNulls;

    public PJZ(AbstractC38111ku abstractC38111ku, C1084557k c1084557k, AbstractC65082x7 abstractC65082x7, AbstractC83623uT abstractC83623uT, C4EZ c4ez) {
        super(abstractC38111ku, abstractC65082x7, abstractC83623uT, c4ez);
        this._annotated = c1084557k;
        this.A00 = c1084557k.A00;
        this._skipNulls = C18O.A1W(this._nullProvider, C83723uf.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A07(JsonDeserializer jsonDeserializer) {
        JsonDeserializer jsonDeserializer2 = this._valueDeserializer;
        if (jsonDeserializer2 == jsonDeserializer) {
            return this;
        }
        InterfaceC89324Ep interfaceC89324Ep = this._nullProvider;
        if (jsonDeserializer2 == interfaceC89324Ep) {
            interfaceC89324Ep = jsonDeserializer;
        }
        PJZ pjz = new PJZ(jsonDeserializer, interfaceC89324Ep, this);
        pjz._annotated = this._annotated;
        pjz.A00 = this.A00;
        pjz._skipNulls = C18O.A1W(interfaceC89324Ep, C83723uf.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjz;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A08(C38981mM c38981mM) {
        PJZ pjz = new PJZ(c38981mM, this);
        pjz._annotated = this._annotated;
        pjz.A00 = this.A00;
        pjz._skipNulls = this._skipNulls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjz;
    }

    @Override // p000X.AnonymousClass581
    public AnonymousClass581 A09(InterfaceC89324Ep interfaceC89324Ep) {
        PJZ pjz = new PJZ(this._valueDeserializer, interfaceC89324Ep, this);
        pjz._annotated = this._annotated;
        pjz.A00 = this.A00;
        pjz._skipNulls = C18O.A1W(interfaceC89324Ep, C83723uf.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjz;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // p000X.AnonymousClass581
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0G(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws Exception {
        Object objB2d;
        if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
            AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
            JsonDeserializer jsonDeserializer = this._valueDeserializer;
            if (abstractC83623uT == null) {
                objB2d = jsonDeserializer.A0P(abstractC78133k5, c4mv);
                if (objB2d == null) {
                    if (!this._skipNulls) {
                        objB2d = this._nullProvider.B2d(c4mv);
                    }
                }
            } else {
                objB2d = jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
            }
            try {
                Object objInvoke = this.A00.invoke(obj, objB2d);
                if (objInvoke != null) {
                    return objInvoke;
                }
            } catch (Exception e) {
                A0M(abstractC78133k5, e, objB2d);
                throw C0RU.createAndThrow();
            }
        }
        return obj;
    }

    @Override // p000X.AnonymousClass581
    public Object A0I(Object obj, Object obj2) throws Exception {
        if (obj2 != null || !this._skipNulls) {
            try {
                Object objInvoke = this.A00.invoke(obj, obj2);
                if (objInvoke != null) {
                    return objInvoke;
                }
            } catch (Exception e) {
                A0M(null, e, obj2);
                throw C0RU.createAndThrow();
            }
        }
        return obj;
    }

    @Override // p000X.AnonymousClass581
    public void A0N(C38921mD c38921mD) {
        this._annotated.A0E(c38921mD.A09(EnumC38841m5.A0L));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // p000X.AnonymousClass581
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0O(Object obj, AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws Exception {
        Object objB2d;
        if (!abstractC78133k5.A1b(EnumC39391nP.A09)) {
            AbstractC83623uT abstractC83623uT = this._valueTypeDeserializer;
            JsonDeserializer jsonDeserializer = this._valueDeserializer;
            if (abstractC83623uT == null) {
                objB2d = jsonDeserializer.A0P(abstractC78133k5, c4mv);
                if (objB2d == null) {
                    if (this._skipNulls) {
                        return;
                    } else {
                        objB2d = this._nullProvider.B2d(c4mv);
                    }
                }
            } else {
                objB2d = jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT);
            }
        }
        try {
            this.A00.invoke(obj, objB2d);
        } catch (Exception e) {
            A0M(abstractC78133k5, e, objB2d);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AnonymousClass581
    public final void A0P(Object obj, Object obj2) throws Exception {
        if (obj2 == null && this._skipNulls) {
            return;
        }
        try {
            this.A00.invoke(obj, obj2);
        } catch (Exception e) {
            A0M(null, e, obj2);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.AnonymousClass581, p000X.InterfaceC56093Rvi
    public AbstractC65042x3 Ayn() {
        return this._annotated;
    }

    public Object readResolve() {
        C1084557k c1084557k = this._annotated;
        Method method = c1084557k.A00;
        PJZ pjz = new PJZ(this);
        pjz._annotated = c1084557k;
        pjz.A00 = method;
        pjz._skipNulls = this._skipNulls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pjz;
    }
}
